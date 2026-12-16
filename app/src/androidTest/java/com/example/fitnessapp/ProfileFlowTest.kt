package com.example.fitnessapp

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextReplacement
import org.junit.Rule
import org.junit.Test

/**
 * Proves d'interfície que segueixen el check list de l'activitat.
 */
class ProfileFlowTest {

    @get:Rule
    val composeRule = createComposeRule()

    private fun obrirApp() {
        composeRule.setContent { FitnessApp() }
    }

    // Check list 1: veure les dades inicials de Laia Soler
    @Test
    fun alObrirLApp_esMostrenLesDadesInicials() {
        obrirApp()

        composeRule.onNodeWithText("Laia Soler").assertIsDisplayed()
        composeRule.onNodeWithText("laia@exemple.cat").assertIsDisplayed()
        composeRule.onNodeWithText("165 cm").assertIsDisplayed()
        composeRule.onNodeWithText("60 kg").assertIsDisplayed()
        composeRule.onNodeWithText("Salut").assertIsDisplayed()
        composeRule.onNodeWithText("Moderada").assertIsDisplayed()
    }

    // Check list 2 i 3: editar nom, pes i objectiu, guardar i veure els canvis
    @Test
    fun editarIGuardar_actualitzaElPerfil() {
        obrirApp()

        composeRule.onNodeWithText("Editar").performClick()

        composeRule.onNodeWithText("Nom").performTextReplacement("Maria Puig")
        composeRule.onNodeWithText("Pes (kg)").performTextReplacement("72")

        composeRule.onNodeWithText("Objectiu principal").performScrollTo().performClick()
        composeRule.onNodeWithText("Perdre pes").performClick()

        composeRule.onNodeWithText("Guardar canvis").performScrollTo().performClick()

        composeRule.onNodeWithText("Maria Puig").assertIsDisplayed()
        composeRule.onNodeWithText("72 kg").assertIsDisplayed()
        composeRule.onNodeWithText("Perdre pes").assertIsDisplayed()
    }

    // Check list 4: editar, canviar un camp i Cancel·lar manté el valor anterior
    @Test
    fun editarICancellar_mantéElValorAnterior() {
        obrirApp()

        composeRule.onNodeWithText("Editar").performClick()
        composeRule.onNodeWithText("Nom").performTextReplacement("Nom Temporal")
        composeRule.onNodeWithText("Cancel·lar").performScrollTo().performClick()

        composeRule.onNodeWithText("Laia Soler").assertIsDisplayed()
        composeRule.onNodeWithText("Nom Temporal").assertDoesNotExist()
    }
}