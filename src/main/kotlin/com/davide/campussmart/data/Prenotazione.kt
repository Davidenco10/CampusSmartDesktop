package com.davide.campussmart.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Entita' Room che rappresenta una prenotazione.
 * La chiave esterna su Aula garantisce integrita' referenziale:
 * se un'aula venisse eliminata, le sue prenotazioni cadrebbero a cascata.
 * Il nome dell'aula e' denormalizzato (aulaNome) per mostrarlo nella lista
 * senza dover fare una JOIN.
 */
@Entity(
    tableName = "prenotazioni",
    foreignKeys = [
        ForeignKey(
            entity = Aula::class,
            parentColumns = ["id"],
            childColumns = ["aulaId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("aulaId")]
)
data class Prenotazione(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val aulaId: Long,
    val aulaNome: String,
    val oraInizio: String,
    val oraFine: String,
    val richiedente: String
)
