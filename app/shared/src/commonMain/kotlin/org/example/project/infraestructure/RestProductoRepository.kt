package ies.sequeros.liga.infraestructure.imagenes

import io.ktor.client.HttpClient
import io.ktor.client.call.body

import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.project.domain.Producto
import org.example.project.domain.repositories.ProductoRepository
import org.example.project.infraestructure.ProductoDto
import org.example.project.infraestructure.toDomain


class RestProductoRepository: ProductoRepository {
    protected val items: MutableStateFlow<List<Producto>> = MutableStateFlow(listOf())
    private val repositoryScope = CoroutineScope(Dispatchers.Default + SupervisorJob())
    override  fun getAll(): Flow<List<Producto>> {
        if (items.value.isEmpty()) {
            //se ejecuta en una corrutina
            repositoryScope.launch {
                val client = HttpClient() {
                    install(ContentNegotiation) {
                        json()
                    }
                }
                try {
                    //colocar la ip del servidor en caso de android 192.168.1.193
                    val host="192.168.1.237" //localhost
                    val productoListDto: List<ProductoDto> = client.get("http://"+host+":8080/productos").body()

                    // Actualizamos el StateFlow. Esto notificará automáticamente a la UI
                    items.update { productoListDto.map { it.toDomain() } }

                } catch (e: Exception) {
                    println("Ocurrió un error en la petición: ${e.message}")
                } finally {
                    // Nos aseguramos de cerrar el cliente HTTP
                    client.close()
                }
            }
        }

        return items
    }

}