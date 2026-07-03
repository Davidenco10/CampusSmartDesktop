package com.davide.campussmart.sensori

import kotlin.math.roundToInt
import kotlin.random.Random

/**
 * Rappresenta una singola lettura di un sensore in un dato istante.
 * E' una data class immutabile: perfetta da esporre tramite StateFlow,
 * perche' Compose puo' confrontare vecchio e nuovo valore e ridisegnare
 * solo quando cambia davvero qualcosa.
 */
data class LetturaSensore(
    val tipo: String,
    val valore: Double,
    val unita: String,
    val minimo: Double,
    val massimo: Double
)

/**
 * Simulatore di sensore: sostituisce la vecchia classe Sensore.java.
 * Genera valori casuali nell'intervallo [minimo, massimo] usando
 * Random.nextDouble, gia' arrotondati a due cifre decimali.
 */
class SimulatoreSensore(
    private val tipo: String,
    private val unita: String,
    private val minimo: Double,
    private val massimo: Double
) {

    /** Genera una nuova lettura casuale. */
    fun generaLettura(): LetturaSensore {
        val valoreCasuale = Random.nextDouble(minimo, massimo)
        val valoreArrotondato = (valoreCasuale * 100.0).roundToInt() / 100.0
        return LetturaSensore(
            tipo = tipo,
            valore = valoreArrotondato,
            unita = unita,
            minimo = minimo,
            massimo = massimo
        )
    }
}
