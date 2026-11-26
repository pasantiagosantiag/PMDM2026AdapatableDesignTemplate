package org.example.project

import io.ktor.http.HttpHeaders
import io.ktor.http.HttpMethod
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.http.content.staticResources
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.plugins.cors.routing.CORS
import io.ktor.server.plugins.origin
import io.ktor.server.request.host
import io.ktor.server.request.port
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json


fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}


@Serializable
data class Producto(
    val id: String,
    val name: String,
    val price: Double,
    val description: String,
    @SerialName("image_url")
    val imageURL: String,
    val stock: Int = 0,

    val available: Boolean = true
)

fun Application.module() {
    val productosEnMemoria: List<Producto> = listOf(
        Producto(
            id = "11111111-1111-4111-8111-111111111101",
            name = "Teclado mecánico inalámbrico",
            price = 79.99,
            description = "Teclado compacto 75% con switches táctiles y conexión Bluetooth/USB-C.",
            imageURL = "tecladomecanico.jpeg",
            stock = 25,
            available = true
        ),
        Producto(
            id = "11111111-1111-4111-8111-111111111102",
            name = "Ratón ergonómico vertical",
            price = 44.50,
            description = "Ratón inalámbrico diseñado para reducir la tensión en la muñeca.",
            imageURL = "ratoninalambrico.jpeg",
            stock = 40,
            available = true
        ),
        Producto(
            id = "11111111-1111-4111-8111-111111111103",
            name = "Monitor IPS 27 pulgadas Full HD",
            price = 189.00,
            description = "Panel IPS de 100 Hz con marcos ultrafinos y filtro de luz azul.",
            imageURL = "monitor.jpg",
            stock = 12,
            available = true
        ),
        Producto(
            id = "11111111-1111-4111-8111-111111111104",
            name = "Auriculares con cancelación de ruido",
            price = 129.95,
            description = "Auriculares circumaurales con ANC activo y hasta 35 horas de batería.",
            imageURL = "auriculares.jpg",
            stock = 18,
            available = true
        ),
        Producto(
            id = "11111111-1111-4111-8111-111111111105",
            name = "Hub USB-C 7 en 1",
            price = 34.90,
            description = "Adaptador con HDMI 4K, 3 puertos USB 3.0, lector SD y carga PD 100W.",
            imageURL = "hubusb.jpeg",
            stock = 55,
            available = true
        ),
        Producto(
            id = "11111111-1111-4111-8111-111111111106",
            name = "SSD NVMe 1 TB",
            price = 74.99,
            description = "Unidad de estado sólido PCIe Gen4 con velocidades de lectura de hasta 5000 MB/s.",
            imageURL = "ssdnvme.jpeg",
            stock = 30,
            available = true
        ),
        Producto(
            id = "11111111-1111-4111-8111-111111111107",
            name = "Webcam Full HD 1080p",
            price = 49.99,
            description = "Cámara web con micrófono estéreo integrado y cubierta de privacidad.",
            imageURL = "webcam.jpg",
            stock = 0,
            available = false
        ),
        Producto(
            id = "11111111-1111-4111-8111-111111111108",
            name = "Alfombrilla XXL antideslizante",
            price = 19.95,
            description = "Superficie de tela de baja fricción con bordes cosidos para escritorio.",
            imageURL = "alfombra.jpg",
            stock = 60,
            available = true
        ),
        Producto(
            id = "11111111-1111-4111-8111-111111111109",
            name = "Soporte articulado para monitor",
            price = 39.00,
            description = "Brazo VESA ajustable en altura, inclinación y rotación de 360 grados.",
            imageURL = "soporte.jpg",
            stock = 15,
            available = true
        ),
        Producto(
            id = "11111111-1111-4111-8111-111111111110",
            name = "Cargador GaN 65W",
            price = 32.50,
            description = "Cargador compacto de carga rápida con dos puertos USB-C y uno USB-A.",
            imageURL = "cargador.jpeg",
            stock = 22,
            available = true
        )
    )
    install(ContentNegotiation) {
        json(Json {
            prettyPrint = true
            isLenient = true
        })
    }
    install(CORS) {
        // Permite cualquier origen en desarrollo (para producción usar allowHost("dominiopermitido.com"))
        anyHost()

        // Métodos HTTP permitidos
        //allowMethod(HttpMethod.Options)
        allowMethod(HttpMethod.Get)
        //allowMethod(HttpMethod.Post)
        //allowMethod(HttpMethod.Put)
        //allowMethod(HttpMethod.Delete)
        //allowMethod(HttpMethod.Patch)

        // Cabeceras necesarias para peticiones API y carga de imágenes con Coil
        allowHeader(HttpHeaders.Authorization)
        allowHeader(HttpHeaders.ContentType)
        allowHeader(HttpHeaders.Accept)
        allowHeader(HttpHeaders.CacheControl)
        allowHeader(HttpHeaders.IfNoneMatch)
        allowHeader(HttpHeaders.IfModifiedSince)

        allowCredentials = true
    }
    routing {
        staticResources("/static", "static")
        get("/") {
            call.respond("Práctica Tienda")
        }
        get("productos") {

            val scheme = call.request.origin.scheme
            val host = call.request.host()
            val port = call.request.port()

            // url base
            val baseUrl = "$scheme://$host:$port/static/"

            val adaptados = productosEnMemoria.map {
                val tempo = it.imageURL
                it.copy(imageURL = baseUrl + tempo)
            }


            call.respond(adaptados)
        }
    }
}
