package com.davide.campussmart.data

import kotlinx.coroutines.flow.Flow

/**
 * Repository: unico punto di accesso ai dati per il ViewModel.
 * E' il livello "Model" dell'architettura MVVM e nasconde al resto
 * dell'app il fatto che sotto ci sia Room.
 */
class CampusRepository(
    private val aulaDao: AulaDao,
    private val prenotazioneDao: PrenotazioneDao
) {

    /** Flusso reattivo di tutte le aule. */
    val aule: Flow<List<Aula>> = aulaDao.osservaAule()

    /** Flusso reattivo di tutte le prenotazioni. */
    val prenotazioni: Flow<List<Prenotazione>> = prenotazioneDao.osservaPrenotazioni()

    /**
     * Popola il database con le 8 aule di prova, ma solo al primo avvio
     * (equivalente del vecchio metodo inizializzaDati, pero' persistente).
     */
    suspend fun popolaSeVuoto() {
        if (aulaDao.conta() == 0) {
            aulaDao.inserisci(
                listOf(
                    Aula(nome = "Aula 101", capienza = 80),
                    Aula(nome = "Aula 102", capienza = 60),
                    Aula(nome = "Aula 201", capienza = 100),
                    Aula(nome = "Aula 202", capienza = 120),
                    Aula(nome = "Aula 301", capienza = 70),
                    Aula(nome = "Aula 302", capienza = 90),
                    Aula(nome = "Aula 401", capienza = 50),
                    Aula(nome = "Aula 402", capienza = 40)
                )
            )
        }
    }

    /**
     * Cerca un'aula per nome: prima con corrispondenza esatta,
     * poi con corrispondenza parziale (come nella versione Swing).
     */
    suspend fun cercaAula(nome: String): Aula? {
        val nomePulito = nome.trim()
        return aulaDao.cercaPerNome(nomePulito)
            ?: aulaDao.cercaPerNomeParziale(nomePulito)
    }

    /** Registra una prenotazione e marca l'aula come occupata. */
    suspend fun prenota(aula: Aula, oraInizio: String, oraFine: String, richiedente: String) {
        prenotazioneDao.inserisci(
            Prenotazione(
                aulaId = aula.id,
                aulaNome = aula.nome,
                oraInizio = oraInizio.trim(),
                oraFine = oraFine.trim(),
                richiedente = richiedente.trim()
            )
        )
        aulaDao.aggiorna(aula.copy(occupata = true))
    }

    /** Libera un'aula: elimina le sue prenotazioni e la marca come libera. */
    suspend fun libera(aula: Aula) {
        prenotazioneDao.eliminaPerAula(aula.id)
        aulaDao.aggiorna(aula.copy(occupata = false))
    }
}
