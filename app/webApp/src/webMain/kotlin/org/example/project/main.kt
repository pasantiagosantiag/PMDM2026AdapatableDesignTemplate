package org.example.project

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import ies.sequeros.liga.infraestructure.imagenes.RestProductoRepository

@OptIn(ExperimentalComposeUiApi::class)
fun main() {

    ComposeViewport {
        App()
    }
}