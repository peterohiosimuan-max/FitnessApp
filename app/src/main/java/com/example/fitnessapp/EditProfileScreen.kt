package com.example.fitnessapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

private val goals = listOf("Salut", "Guanyar massa muscular", "Perdre pes", "Mantenir el pes")
private val activities = listOf("Sedentària", "Lleugera", "Moderada", "Alta")

@Composable
fun EditProfileScreen(
    profile: UserProfile,
    onSave: (UserProfile) -> Unit,
    onCancel: () -> Unit
) {
    // Còpies locals: si es prem Cancel·lar, el perfil original no es toca
    var name by remember { mutableStateOf(profile.name) }
    var email by remember { mutableStateOf(profile.email) }
    var height by remember { mutableStateOf(profile.height.toString()) }
    var weight by remember { mutableStateOf(profile.weight.toString()) }
    var goal by remember { mutableStateOf(profile.goal) }
    var activity by remember { mutableStateOf(profile.activity) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Editar perfil", style = MaterialTheme.typography.headlineSmall)

        SectionTitle("Dades personals")
        OutlinedTextField(
            value = name, onValueChange = { name = it },
            label = { Text("Nom") }, singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = email, onValueChange = { email = it },
            label = { Text("Correu") }, singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth()
        )

        SectionTitle("Dades físiques")
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedTextField(
                value = height, onValueChange = { height = it.filter(Char::isDigit) },
                label = { Text("Alçada (cm)") }, singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = weight, onValueChange = { weight = it.filter(Char::isDigit) },
                label = { Text("Pes (kg)") }, singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(1f)
            )
        }

        DropdownSelector("Objectiu principal", goals, goal, { goal = it })
        DropdownSelector("Nivell d'activitat", activities, activity, { activity = it })

        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = onCancel, modifier = Modifier.weight(1f)) {
                Text("Cancel·lar")
            }
            Button(
                onClick = {
                    onSave(
                        UserProfile(
                            name = name,
                            email = email,
                            height = height.toIntOrNull() ?: profile.height,
                            weight = weight.toIntOrNull() ?: profile.weight,
                            goal = goal,
                            activity = activity
                        )
                    )
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Guardar canvis")
            }
        }
    }
}