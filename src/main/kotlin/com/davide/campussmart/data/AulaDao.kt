package com.davide.campussmart.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

/**
 * DAO delle aule: definisce le operazioni sul database.
 * I metodi che restituiscono Flow emettono automaticamente una nuova lista
 * ogni volta che la tabella cambia: e' questo che rende l'interfaccia reattiva.
 */
@Dao
interface AulaDao {

    /** Osserva tutte le aule, ordinate per nome. */
    @Query("SELECT * FROM aule ORDER BY nome")
    fun osservaAule(): Flow<List<Aula>>

    /** Conta le aule presenti (usato per il popolamento iniziale). */
    @Query("SELECT COUNT(*) FROM aule")
    suspend fun conta(): Int

    /** Inserisce una lista di aule (popolamento iniziale). */
    @Insert
    suspend fun inserisci(aule: List<Aula>)

    /** Aggiorna lo stato di un'aula (es. occupata/libera). */
    @Update
    suspend fun aggiorna(aula: Aula)

    /** Ricerca esatta per nome, senza distinzione maiuscole/minuscole. */
    @Query("SELECT * FROM aule WHERE nome = :nome COLLATE NOCASE LIMIT 1")
    suspend fun cercaPerNome(nome: String): Aula?

    /** Ricerca parziale (contiene), come faceva la vecchia cercaAula in Swing. */
    @Query("SELECT * FROM aule WHERE nome LIKE '%' || :nome || '%' COLLATE NOCASE LIMIT 1")
    suspend fun cercaPerNomeParziale(nome: String): Aula?
}
