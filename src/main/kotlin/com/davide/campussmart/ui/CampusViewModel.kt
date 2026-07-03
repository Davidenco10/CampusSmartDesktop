package com.davide.campussmart.ui

import com.davide.campussmart.data.Aula
import com.davide.campussmart.data.CampusRepository
import com.davide.campussmart.data.Prenotazione
import com.davide.campussmart.sensori.LetturaSensore
import com.davide.campussmart.sensori.SimulatoreSensore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * ViewModel dell'app, versione desktop.
 * La logica e' identica alla versione Android; l'unica differenza e' che
 * su desktop non esiste androidx.lifecycle, quindi al posto di
 * viewModelScope si usa un CoroutineScope proprio: l'app desktop vive
 * quanto il processo, per cui il ciclo di vita coincide.
 */
class CampusViewModel(
    private val repository: CampusRepository
) {

    // Scope delle coroutine: sostituisce viewModelScope
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    // ---------- Dati persistenti (dal database Room) ----------

    /** Elenco reattivo delle aule. */
    val aule: StateFlow<List<Aula>> = repository.aule
        .stateIn(
            scope = scope,
            started = SharingStarted.Eagerly,
            initialValue = emptyList()
        )

    /** Elenco reattivo delle prenotazioni. */
    val prenotazioni: StateFlow<List<Prenotazione>> = repository.prenotazioni
        .stateIn(
            scope = scope,
            started = SharingStarted.Eagerly,
            initialValue = emptyList()
        )

    // ---------- Sensori simulati ----------

    private val simulatoreTemperatura =
        SimulatoreSensore(tipo = "Temperatura", unita = "\u00B0C", minimo = 18.0, massimo = 30.0)

    private val simulatoreCo2 =
        SimulatoreSensore(tipo = "CO2", unita = "ppm", minimo = 350.0, massimo = 1200.0)

    private val _temperatura = MutableStateFlow(simulatoreTemperatura.generaLettura())
    val temperatura: StateFlow<LetturaSensore> = _temperatura.asStateFlow()

    private val _co2 = MutableStateFlow(simulatoreCo2.generaLettura())
    val co2: StateFlow<LetturaSensore> = _co2.asStateFlow()

    // ---------- Messaggi per l'utente (mostrati con una Snackbar) ----------

    private val _messaggio = MutableStateFlow<String?>(null)
    val messaggio: StateFlow<String?> = _messaggio.asStateFlow()

    init {
        // Popola il database al primo avvio (le 8 aule di prova)
        scope.launch {
            repository.popolaSeVuoto()
        }

        // Coroutine dei sensori: nuova lettura ogni 5 secondi
        scope.launch {
            while (true) {
                delay(5_000)
                _temperatura.value = simulatoreTemperatura.generaLettura()
                _co2.value = simulatoreCo2.generaLettura()
            }
        }
    }

    /** Prenota un'aula, con la stessa validazione della versione Android. */
    fun prenotaAula(nomeAula: String, oraInizio: String, oraFine: String, richiedente: String) {
        scope.launch {
            if (nomeAula.isBlank() || oraInizio.isBlank() || oraFine.isBlank() || richiedente.isBlank()) {
                _messaggio.value = "Errore: inserire tutti i campi per prenotare."
                return@launch
            }

            val aulaTrovata = repository.cercaAula(nomeAula)

            when {
                aulaTrovata == null ->
                    _messaggio.value = "Errore: aula non trovata."

                aulaTrovata.occupata ->
                    _messaggio.value = "Errore: l'aula risulta gia' occupata."

                else -> {
                    repository.prenota(aulaTrovata, oraInizio, oraFine, richiedente)
                    _messaggio.value = "Prenotazione inserita correttamente."
                }
            }
        }
    }

    /** Libera un'aula: rimuove le sue prenotazioni e la segna come libera. */
    fun liberaAula(aula: Aula) {
        scope.launch {
            repository.libera(aula)
            _messaggio.value = "Aula liberata correttamente."
        }
    }

    /** Chiamato dall'interfaccia dopo aver mostrato la Snackbar. */
    fun consumaMessaggio() {
        _messaggio.value = null
    }

    /** Ferma tutte le coroutine (chiamato alla chiusura dell'app). */
    fun chiudi() {
        scope.cancel()
    }
}
