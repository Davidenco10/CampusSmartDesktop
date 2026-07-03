package com.davide.campussmart.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entita' Room che rappresenta un'aula.
 * Sostituisce la vecchia classe Aula.java: ora ogni aula e' una riga
 * della tabella "aule" nel database locale, quindi sopravvive alla
 * chiusura dell'app.
 */
@Entity(tableName = "aule")
data class Aula(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val nome: String,
    val capienza: Int,
    val occupata: Boolean = false
)
