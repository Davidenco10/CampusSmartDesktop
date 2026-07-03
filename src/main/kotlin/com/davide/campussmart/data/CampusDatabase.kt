package com.davide.campussmart.data

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import kotlinx.coroutines.Dispatchers
import java.io.File

/**
 * Database Room dell'app, versione desktop (JVM).
 * A differenza di Android non serve alcun Context: il file SQLite viene
 * salvato nella cartella dell'utente Windows, quindi i dati restano
 * persistenti tra un avvio e l'altro del programma.
 *
 * Percorso del database: C:\Users\<utente>\.campussmart\campus_smart.db
 */
@Database(
    entities = [Aula::class, Prenotazione::class],
    version = 1,
    exportSchema = false
)
abstract class CampusDatabase : RoomDatabase() {

    abstract fun aulaDao(): AulaDao
    abstract fun prenotazioneDao(): PrenotazioneDao

    companion object {

        /** Costruisce il database nella cartella home dell'utente. */
        fun crea(): CampusDatabase {
            val cartella = File(System.getProperty("user.home"), ".campussmart")
            cartella.mkdirs()
            val fileDatabase = File(cartella, "campus_smart.db")

            return Room.databaseBuilder<CampusDatabase>(
                name = fileDatabase.absolutePath
            )
                // Motore SQLite incluso nell'app (nessuna installazione esterna)
                .setDriver(BundledSQLiteDriver())
                // Le query girano su thread di I/O, mai sul thread grafico
                .setQueryCoroutineContext(Dispatchers.IO)
                .build()
        }
    }
}
