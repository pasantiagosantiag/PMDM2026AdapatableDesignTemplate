package org.example.project.application


import kotlinx.coroutines.flow.Flow

import org.example.project.domain.Producto
import org.example.project.domain.repositories.ProductoRepository

class GetAllProductosUseCase (private val repository: ProductoRepository) {
      fun invoke(): Flow<List<Producto>> {
        return repository.getAll()
    }
}