package com.example.fitnessapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

/** Dades de l'usuari (en memòria, sense Firebase) */
data class UserProfile(
    val name: String = "Peter Ohis",
    val email: String = "peterthagoat@ng.cat",
    val height: Int = 165,
    val weight: Int = 60,
    val goal: String = "Salut",
    val activity: String = "Moderada"
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Si el teu projecte té un tema propi (p.ex. FitnessAppTheme), posa'l aquí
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
    // Estat únic del perfil: viu aquí i es passa a les pantalles
    var profile by remember { mutableStateOf(UserProfile()) }
    var editing by remember { mutableStateOf(false) }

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
        ProfileScreen(
            profile = profile,
            onEdit = { editing = true }
        )
    }
}
