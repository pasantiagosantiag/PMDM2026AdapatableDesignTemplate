package org.example.project.domain.repositories


import kotlinx.coroutines.flow.Flow
import org.example.project.domain.Producto


interface  ProductoRepository {
     fun getAll(): Flow<List<Producto>>
}