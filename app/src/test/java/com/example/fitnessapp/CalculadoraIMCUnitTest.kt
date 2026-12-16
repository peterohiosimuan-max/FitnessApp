package com.example.fitnessapp

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculadoraIMCUnitTest {

    @Test
    fun calcularIMC_pes70Alcada170_retorna2422() {
        // Arrange
        val pes = 70.0
        val alcada = 170
        // Act
        val resultat = calcularIMC(pes, alcada)
        // Assert
        assertEquals(24.22, resultat, 0.01)
    }

    @Test
    fun calcularIMC_pes85Alcada180_retorna2623() {
        assertEquals(26.23, calcularIMC(85.0, 180), 0.01)
    }

    @Test
    fun calcularIMC_perfilDeLaia_retorna2204() {
        // 60 / (1.65 * 1.65) = 22.04
        assertEquals(22.04, calcularIMC(60.0, 165), 0.01)
    }

    @Test
    fun calcularIMC_pesZero_retornaZero() {
        assertEquals(0.0, calcularIMC(0.0, 170), 0.0)
    }

    @Test
    fun calcularIMC_alcadaZero_retornaZero() {
        assertEquals(0.0, calcularIMC(70.0, 0), 0.0)
    }

    @Test
    fun calcularIMC_pesNegatiu_retornaZero() {
        assertEquals(0.0, calcularIMC(-70.0, 170), 0.0)
    }

    @Test
    fun calcularIMC_alcadaNegativa_retornaZero() {
        assertEquals(0.0, calcularIMC(70.0, -170), 0.0)
    }

    @Test
    fun userProfile_copy_nomesCanviaElCampModificat() {
        val original = UserProfile()
        val canviat = original.copy(weight = 70)
        assertEquals(70, canviat.weight)
        assertEquals(original.name, canviat.name)
        assertEquals(60, original.weight) // l'original no es modifica
    }
}