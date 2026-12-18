package com.example.fitnessapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.net.URL

data class Exercise(
    val id: Int,
    val name: String,
    val muscle: String,
    val imageUrl: String?
)

private const val PAGE_SIZE = 10
private const val BASE_URL = "https://raw.githubusercontent.com/yuhonas/free-exercise-db/main/"

/** Descarrega el catàleg real d'exercicis (Free Exercise DB, domini públic). */
private suspend fun downloadExercises(): List<Exercise> = withContext(Dispatchers.IO) {
    val arr = JSONArray(URL(BASE_URL + "dist/exercises.json").readText())
    List(arr.length()) { i ->
        val o = arr.getJSONObject(i)
        val imgs = o.optJSONArray("images")
        val firstImg = if (imgs != null && imgs.length() > 0) imgs.getString(0) else null
        val muscles = o.optJSONArray("primaryMuscles")
        val muscle = if (muscles != null && muscles.length() > 0) {
            muscles.getString(0).replaceFirstChar { it.uppercase() }
        } else "-"

        val url = when {
            // Cada 7è exercici té una URL trencada a propòsit, per provar la imatge per defecte
            (i + 1) % 7 == 0 -> "https://exercici.invalid/no-existeix.jpg"
            firstImg != null -> BASE_URL + "exercises/" + firstImg
            else -> null // sense imatge -> també es mostra la imatge per defecte
        }
        Exercise(id = i, name = o.getString("name"), muscle = muscle, imageUrl = url)
    }
}

@Composable
fun ExerciseListScreen() {
    var all by remember { mutableStateOf<List<Exercise>?>(null) }
    var error by remember { mutableStateOf(false) }
    var attempt by remember { mutableIntStateOf(0) }

    LaunchedEffect(attempt) {
        error = false
        try {
            all = downloadExercises()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            error = true
        }
    }

    val loaded = all
    if (loaded == null) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (error) {
                Text("No s'han pogut carregar els exercicis.\nComprova la connexió a Internet.")
                Spacer(Modifier.height(12.dp))
                Button(onClick = { attempt++ }) { Text("Tornar a provar") }
            } else {
                CircularProgressIndicator()
            }
        }
    } else {
        PaginatedExerciseList(loaded)
    }
}

@Composable
private fun PaginatedExerciseList(all: List<Exercise>) {
    val listState = rememberLazyListState()
    val shown: SnapshotStateList<Exercise> = remember { mutableStateListOf() }
    var endReached by remember { mutableStateOf(false) }

    // Infinite scroll: quan l'usuari s'acosta al final, es carrega la pàgina següent
    LaunchedEffect(listState) {
        snapshotFlow {
            val info = listState.layoutInfo
            (info.visibleItemsInfo.lastOrNull()?.index ?: -1) to info.totalItemsCount
        }.collect { (ultim, total) ->
            if (!endReached && ultim >= total - 3) {
                delay(800) // petita espera perquè es vegi la càrrega progressiva
                shown.addAll(all.drop(shown.size).take(PAGE_SIZE))
                if (shown.size >= all.size) endReached = true
            }
        }
    }

    LazyColumn(
        state = listState,
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Exercicis", style = MaterialTheme.typography.headlineSmall)
        }
        items(shown, key = { it.id }) { exercise ->
            ExerciseRow(exercise)
        }
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                if (endReached) Text("Has arribat al final 💪") else CircularProgressIndicator()
            }
        }
    }
}

@Composable
fun ExerciseRow(exercise: Exercise) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = exercise.imageUrl,
                contentDescription = exercise.name,
                placeholder = ColorPainter(Color.LightGray),
                error = painterResource(R.drawable.ic_exercise_default),     // si la càrrega falla
                fallback = painterResource(R.drawable.ic_exercise_default),  // si no hi ha URL
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(12.dp))
            )
            Spacer(Modifier.width(16.dp))
            Column {
                Text(exercise.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(exercise.muscle, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}