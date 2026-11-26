package org.example.project.domain.valueobjects

 class ProductoDescription(val value: String) {
    init {
        require(value.isNotBlank()) { "La descripción del producto no puede estar vacía." }
        require(value.length <= 1000) { "La descripción no puede superar los 1000 caracteres." }
    }
}