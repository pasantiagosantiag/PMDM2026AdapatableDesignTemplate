package org.example.project.domain.valueobjects

class ProductoName(val value: String) {
    init {
        require(value.isNotBlank()) { "El nombre del producto no puede estar vacío." }
        require(value.length <= 120) { "El nombre del producto no puede superar los 120 caracteres." }
    }
}