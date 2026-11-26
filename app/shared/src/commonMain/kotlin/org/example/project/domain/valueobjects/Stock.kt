package org.example.project.domain.valueobjects

class Stock(val quantity: Int) {
    init {
        require(quantity >= 0) { "El stock no puede ser negativo." }
    }

    fun isEmpty(): Boolean = quantity == 0
}