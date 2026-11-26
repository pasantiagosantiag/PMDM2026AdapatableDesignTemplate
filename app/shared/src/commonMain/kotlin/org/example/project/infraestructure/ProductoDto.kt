package org.example.project.infraestructure

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.example.project.domain.Producto
import org.example.project.domain.valueobjects.ImageUrl
import org.example.project.domain.valueobjects.Price
import org.example.project.domain.valueobjects.ProductoDescription
import org.example.project.domain.valueobjects.ProductoId
import org.example.project.domain.valueobjects.ProductoName
import org.example.project.domain.valueobjects.Stock

@Serializable
data class ProductoDto(
    val id: String,
    val name: String,
    val price: Double,
    val description: String,
    @SerialName("image_url")
    val imageURL: String,
    val stock: Int = 0,
    val available: Boolean = true
)

fun Producto.toDto(): ProductoDto = ProductoDto(
    id = id.value,
    name = name.value,
    price = price.amount,
    description = description.value,
    imageURL = imageURL.value,
    stock = stock.quantity,
    available = available
)

fun ProductoDto.toDomain(): Producto = Producto(
    id = ProductoId.from(id),
    name = ProductoName(name),
    price = Price(price),
    description = ProductoDescription(description),
    imageURL = ImageUrl(imageURL),
    stock = Stock(stock),
    available = available
)