package com.davide.campussmart

import androidx.compose.runtime.remember
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.davide.campussmart.data.CampusDatabase
import com.davide.campussmart.data.CampusRepository
import com.davide.campussmart.ui.CampusViewModel
import com.davide.campussmart.ui.schermate.SchermataPrincipale
import com.davide.campussmart.ui.theme.CampusSmartTheme

/**
 * Punto di ingresso dell'app desktop.
 * Sostituisce MainActivity e AndroidManifest: qui si crea la finestra,
 * si costruiscono database, repository e ViewModel, e si avvia Compose.
 * (Ironia della sorte: e' molto simile al vecchio main di CampusSmartGUI,
 * ma dentro c'e' un'app completamente diversa.)
 */
fun main() = application {

    val viewModel = remember {
        val database = CampusDatabase.crea()
        val repository = CampusRepository(
            aulaDao = database.aulaDao(),
            prenotazioneDao = database.prenotazioneDao()
        )
        CampusViewModel(repository)
    }

    Window(
        onCloseRequest = {
            viewModel.chiudi()
            exitApplication()
        },
        title = "CampusSmart",
        icon = painterResource("icona.png"),
        state = rememberWindowState(width = 1100.dp, height = 720.dp)
    ) {
        CampusSmartTheme {
            SchermataPrincipale(viewModel)
        }
    }
}
