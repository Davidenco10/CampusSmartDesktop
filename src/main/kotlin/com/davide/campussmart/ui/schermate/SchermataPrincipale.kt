package com.davide.campussmart.ui.schermate

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.davide.campussmart.ui.CampusViewModel

/**
 * Schermata principale, versione desktop.
 * Su uno schermo grande le tre sezioni (Aule, Prenotazioni, Sensori)
 * vengono mostrate affiancate in tre colonne, esattamente come il
 * GridLayout(1, 3) della vecchia interfaccia Swing, ma in Material 3.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SchermataPrincipale(viewModel: CampusViewModel) {

    // Stato osservato dal ViewModel
    val aule by viewModel.aule.collectAsState()
    val prenotazioni by viewModel.prenotazioni.collectAsState()
    val temperatura by viewModel.temperatura.collectAsState()
    val co2 by viewModel.co2.collectAsState()
    val messaggio by viewModel.messaggio.collectAsState()

    // Stato locale dell'interfaccia
    var mostraDialogo by remember { mutableStateOf(false) }
    var aulaPreselezionata by remember { mutableStateOf("") }

    val snackbarHostState = remember { SnackbarHostState() }

    // Mostra i messaggi del ViewModel come Snackbar
    LaunchedEffect(messaggio) {
        messaggio?.let { testo ->
            snackbarHostState.showSnackbar(testo)
            viewModel.consumaMessaggio()
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("CampusSmart - Gestione edificio universitario") }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                text = { Text("Prenota") },
                icon = { Icon(Icons.Filled.Add, contentDescription = null) },
                onClick = {
                    aulaPreselezionata = ""
                    mostraDialogo = true
                }
            )
        }
    ) { spaziInterni ->
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(spaziInterni)
        ) {
            PannelloConTitolo(
                titolo = "Aule",
                modifier = Modifier.weight(1.2f)
            ) {
                SchermataAule(
                    aule = aule,
                    onPrenota = { nomeAula ->
                        aulaPreselezionata = nomeAula
                        mostraDialogo = true
                    },
                    onLibera = { aula -> viewModel.liberaAula(aula) }
                )
            }

            VerticalDivider()

            PannelloConTitolo(
                titolo = "Prenotazioni",
                modifier = Modifier.weight(1.2f)
            ) {
                SchermataPrenotazioni(prenotazioni = prenotazioni)
            }

            VerticalDivider()

            PannelloConTitolo(
                titolo = "Sensori",
                modifier = Modifier.weight(1f)
            ) {
                SchermataSensori(
                    temperatura = temperatura,
                    co2 = co2
                )
            }
        }
    }

    if (mostraDialogo) {
        DialogoPrenotazione(
            nomeAulaIniziale = aulaPreselezionata,
            onConferma = { nome, inizio, fine, richiedente ->
                viewModel.prenotaAula(nome, inizio, fine, richiedente)
                mostraDialogo = false
            },
            onAnnulla = { mostraDialogo = false }
        )
    }
}

/** Colonna con titolo in alto, usata per i tre pannelli affiancati. */
@Composable
private fun PannelloConTitolo(
    titolo: String,
    modifier: Modifier = Modifier,
    contenuto: @Composable () -> Unit
) {
    Column(modifier = modifier.fillMaxHeight()) {
        Text(
            text = titolo,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(start = 16.dp, top = 16.dp, end = 16.dp)
        )
        contenuto()
    }
}
