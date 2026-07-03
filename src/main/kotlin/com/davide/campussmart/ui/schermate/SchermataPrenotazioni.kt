package com.davide.campussmart.ui.schermate

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.davide.campussmart.data.Prenotazione

/**
 * Scheda "Prenotazioni": elenco di tutte le prenotazioni salvate nel database.
 */
@Composable
fun SchermataPrenotazioni(prenotazioni: List<Prenotazione>) {
    if (prenotazioni.isEmpty()) {
        StatoVuoto("Nessuna prenotazione presente.\nUsa il pulsante Prenota per crearne una.")
        return
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(prenotazioni, key = { it.id }) { prenotazione ->
            SchedaPrenotazione(prenotazione)
        }
    }
}

@Composable
private fun SchedaPrenotazione(prenotazione: Prenotazione) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.EventAvailable,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.size(32.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = prenotazione.aulaNome,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Dalle ${prenotazione.oraInizio} alle ${prenotazione.oraFine}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Richiedente: ${prenotazione.richiedente}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
