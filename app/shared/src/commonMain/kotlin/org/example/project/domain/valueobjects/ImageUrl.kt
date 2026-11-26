package org.example.project.domain.valueobjects

class ImageUrl(val value: String) {
    init {
        require(value.isNotBlank()) { "La URL de la imagen no puede estar vacía." }
        require(value.startsWith("https://") || value.startsWith("http://")) {
            "La URL de la imagen debe comenzar por http:// o https://."
        }
    }
}