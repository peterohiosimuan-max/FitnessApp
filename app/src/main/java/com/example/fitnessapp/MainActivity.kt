package com.example.fitnessapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

/** Dades de l'usuari (en memòria, sense Firebase) */
data class UserProfile(
    val name: String = "Laia Soler",
    val email: String = "laia@exemple.cat",
    val height: Int = 165,
    val weight: Int = 60,
    val goal: String = "Salut",
    val activity: String = "Moderada"
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    FitnessApp()
                }
            }
        }
    }
}

@Composable
fun FitnessApp() {
    var profile by remember { mutableStateOf(UserProfile()) }
    var editing by remember { mutableStateOf(false) }
    var tab by remember { mutableIntStateOf(0) } // 0 = Perfil, 1 = Exercicis

    if (editing) {
        EditProfileScreen(
            profile = profile,
            onSave = { updated ->
                profile = updated
                editing = false
            },
            onCancel = { editing = false }
        )
    } else {
        Scaffold(
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = tab == 0,
                        onClick = { tab = 0 },
                        icon = { Text("👤") },
                        label = { Text("Perfil") }
                    )
                    NavigationBarItem(
                        selected = tab == 1,
                        onClick = { tab = 1 },
                        icon = { Text("🏋️") },
                        label = { Text("Exercicis") }
                    )
                }
            }
        ) { padding ->
            Box(Modifier.padding(padding)) {
                if (tab == 0) {
                    ProfileScreen(profile = profile, onEdit = { editing = true })
                } else {
                    ExerciseListScreen()
                }
            }
        }
    }
}