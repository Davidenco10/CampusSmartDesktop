package com.davide.campussmart.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * DAO delle prenotazioni.
 */
@Dao
interface PrenotazioneDao {

    /** Osserva tutte le prenotazioni, dalla piu' recente. */
    @Query("SELECT * FROM prenotazioni ORDER BY id DESC")
    fun osservaPrenotazioni(): Flow<List<Prenotazione>>

    /** Inserisce una nuova prenotazione. */
    @Insert
    suspend fun inserisci(prenotazione: Prenotazione)

    /** Elimina tutte le prenotazioni di una specifica aula (quando viene liberata). */
    @Query("DELETE FROM prenotazioni WHERE aulaId = :aulaId")
    suspend fun eliminaPerAula(aulaId: Long)
}
