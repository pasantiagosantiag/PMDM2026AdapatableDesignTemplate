package org.example.project

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import ies.sequeros.liga.infraestructure.imagenes.RestProductoRepository

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "PMDM2026AdapatableDesign",
    ) {

        App()
    }
}