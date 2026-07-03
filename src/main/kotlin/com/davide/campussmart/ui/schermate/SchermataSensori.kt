package com.davide.campussmart.ui.schermate

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Co2
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.davide.campussmart.sensori.LetturaSensore

/**
 * Scheda "Sensori": due card grandi con icona, valore corrente e una
 * barra di avanzamento animata che mostra dove si trova il valore
 * rispetto all'intervallo minimo-massimo del sensore.
 */
@Composable
fun SchermataSensori(
    temperatura: LetturaSensore,
    co2: LetturaSensore
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        SchedaSensore(lettura = temperatura, icona = Icons.Filled.Thermostat)
        SchedaSensore(lettura = co2, icona = Icons.Filled.Co2)

        Text(
            text = "I valori vengono aggiornati automaticamente ogni 5 secondi.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun SchedaSensore(
    lettura: LetturaSensore,
    icona: ImageVector
) {
    // Posizione del valore nell'intervallo [minimo, massimo], da 0 a 1
    val frazione = ((lettura.valore - lettura.minimo) / (lettura.massimo - lettura.minimo))
        .toFloat()
        .coerceIn(0f, 1f)

    // Animazione fluida della barra ad ogni nuova lettura
    val progressoAnimato by animateFloatAsState(
        targetValue = frazione,
        label = "progressoSensore"
    )

    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Icon(
                        imageVector = icona,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier
                            .padding(12.dp)
                            .size(28.dp)
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(
                        text = lettura.tipo,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "Intervallo: ${lettura.minimo} - ${lettura.massimo} ${lettura.unita}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "${lettura.valore} ${lettura.unita}",
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(12.dp))

            LinearProgressIndicator(
                progress = { progressoAnimato },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
