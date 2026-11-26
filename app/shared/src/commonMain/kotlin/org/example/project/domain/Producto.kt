package org.example.project.domain

import org.example.project.domain.valueobjects.ImageUrl
import org.example.project.domain.valueobjects.Price
import org.example.project.domain.valueobjects.ProductoDescription
import org.example.project.domain.valueobjects.ProductoId
import org.example.project.domain.valueobjects.ProductoName
import org.example.project.domain.valueobjects.Stock

class Producto(
    val id: ProductoId,
    var name: ProductoName,
    var price: Price,
    var description: ProductoDescription,
    var imageURL: ImageUrl,
    var stock: Stock,
    var available: Boolean
) {
    init {
        if (stock.isEmpty() && available) {
            available = false
        }
    }

    fun updateStock(newStock: Stock) {
        stock = newStock
        if (stock.isEmpty()) {
            available = false
        }
    }

    fun markAsAvailable() {
        require(!stock.isEmpty()) { "No se puede marcar como disponible un producto sin stock." }
        available = true
    }

    fun markAsUnavailable() {
        available = false
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Producto) return false
        return id == other.id
    }

    override fun hashCode(): Int = id.hashCode()
}