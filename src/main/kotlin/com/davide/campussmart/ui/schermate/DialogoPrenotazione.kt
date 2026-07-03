package com.davide.campussmart.ui.schermate

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp

/**
 * Finestra di dialogo per creare una nuova prenotazione.
 * Sostituisce i quattro JTextField e il bottone "Prenota Aula" della GUI Swing.
 * La validazione dei campi resta nel ViewModel, come da architettura MVVM.
 */
@Composable
fun DialogoPrenotazione(
    nomeAulaIniziale: String,
    onConferma: (String, String, String, String) -> Unit,
    onAnnulla: () -> Unit
) {
    var nomeAula by rememberSaveable { mutableStateOf(nomeAulaIniziale) }
    var oraInizio by rememberSaveable { mutableStateOf("") }
    var oraFine by rememberSaveable { mutableStateOf("") }
    var richiedente by rememberSaveable { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onAnnulla,
        title = { Text("Nuova prenotazione") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = nomeAula,
                    onValueChange = { nomeAula = it },
                    label = { Text("Aula") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = oraInizio,
                    onValueChange = { oraInizio = it },
                    label = { Text("Ora inizio (es. 09:00)") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = oraFine,
                    onValueChange = { oraFine = it },
                    label = { Text("Ora fine (es. 11:00)") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = richiedente,
                    onValueChange = { richiedente = it },
                    label = { Text("Richiedente") },
                    singleLine = true
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onConferma(nomeAula, oraInizio, oraFine, richiedente) }
            ) {
                Text("Prenota")
            }
        },
        dismissButton = {
            TextButton(onClick = onAnnulla) {
                Text("Annulla")
            }
        }
    )
}
