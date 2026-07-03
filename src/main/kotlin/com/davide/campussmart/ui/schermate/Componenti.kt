package com.davide.campussmart.ui.schermate

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/**
 * Testo centrato mostrato quando una lista e' vuota.
 */
@Composable
fun StatoVuoto(testo: String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = testo,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

/**
 * Badge colorato che indica lo stato dell'aula:
 * verde (secondaryContainer) se libera, rosso (errorContainer) se occupata.
 */
@Composable
fun EtichettaStato(occupata: Boolean) {
    val testo = if (occupata) "Occupata" else "Libera"
    val coloreSfondo =
        if (occupata) MaterialTheme.colorScheme.errorContainer
        else MaterialTheme.colorScheme.secondaryContainer
    val coloreTesto =
        if (occupata) MaterialTheme.colorScheme.onErrorContainer
        else MaterialTheme.colorScheme.onSecondaryContainer

    Surface(
        color = coloreSfondo,
        contentColor = coloreTesto,
        shape = RoundedCornerShape(50)
    ) {
        Text(
            text = testo,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}
