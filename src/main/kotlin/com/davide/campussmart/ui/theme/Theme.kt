package com.davide.campussmart.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val SchemaChiaro = lightColorScheme(
    primary = BluPrimarioChiaro,
    onPrimary = SuBluPrimarioChiaro,
    primaryContainer = ContenitoreBluChiaro,
    onPrimaryContainer = SuContenitoreBluChiaro,
    secondary = VerdeSecondarioChiaro,
    onSecondary = SuVerdeSecondarioChiaro,
    secondaryContainer = ContenitoreVerdeChiaro,
    onSecondaryContainer = SuContenitoreVerdeChiaro,
    tertiary = AmbraTerziarioChiaro,
    onTertiary = SuAmbraTerziarioChiaro,
    tertiaryContainer = ContenitoreAmbraChiaro,
    onTertiaryContainer = SuContenitoreAmbraChiaro
)

private val SchemaScuro = darkColorScheme(
    primary = BluPrimarioScuro,
    onPrimary = SuBluPrimarioScuro,
    primaryContainer = ContenitoreBluScuro,
    onPrimaryContainer = SuContenitoreBluScuro,
    secondary = VerdeSecondarioScuro,
    onSecondary = SuVerdeSecondarioScuro,
    secondaryContainer = ContenitoreVerdeScuro,
    onSecondaryContainer = SuContenitoreVerdeScuro,
    tertiary = AmbraTerziarioScuro,
    onTertiary = SuAmbraTerziarioScuro,
    tertiaryContainer = ContenitoreAmbraScuro,
    onTertiaryContainer = SuContenitoreAmbraScuro
)

/**
 * Tema dell'app, versione desktop.
 * La modalita' scura segue automaticamente le impostazioni di Windows.
 * (I colori dinamici Material You esistono solo su Android 12+,
 * quindi qui si usano sempre le palette personalizzate.)
 */
@Composable
fun CampusSmartTheme(
    temaScuro: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (temaScuro) SchemaScuro else SchemaChiaro,
        typography = Typography,
        content = content
    )
}
