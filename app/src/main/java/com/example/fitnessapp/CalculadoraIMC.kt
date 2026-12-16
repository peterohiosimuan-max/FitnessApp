package com.example.fitnessapp

import kotlin.math.round

/**
 * Pes en kg, alçada en cm. Retorna l'IMC arrodonit a 2 decimals,
 * o 0.0 si les dades no són vàlides.
 */
fun calcularIMC(pes: Double, alçada: Int): Double {
    if (alçada <= 0 || pes < 0) return 0.0
    val alturaMetros = alçada.toDouble() / 100
    val imc = pes / (alturaMetros * alturaMetros)
    return round(imc * 100) / 100
}
