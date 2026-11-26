package org.example.project.domain.valueobjects

import kotlin.uuid.Uuid

 class ProductoId private constructor(val value: String) {
    init {
        require(value.isNotBlank()) { "El ID del producto no puede estar vacío." }
        runCatching { Uuid.parse(value)}
            .getOrElse { throw IllegalArgumentException("El ID del producto debe ser un UUID válido: $value") }
    }

    companion object {
        fun from(value: String): ProductoId = ProductoId(value)
        fun generate(): ProductoId = ProductoId(Uuid.random().toString())
    }
}