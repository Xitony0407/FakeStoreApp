package com.example.stifakestoreapp.ui.theme

import kotlinx.coroutines.*

/**
 * Función suspend que simula una operación que tarda en completarse
 * (por ejemplo, descargar datos de Internet).
 */
suspend fun descargarDatos(): String {
    delay(2000) // simula espera de 2 segundos (no bloquea el hilo)
    return "Datos descargados correctamente"
}

fun main() = runBlocking {
    println("Inicio del programa")

    // Iniciamos una corrutina en un hilo de IO (segundo plano)
    val job = launch(Dispatchers.IO) {
        println("Descargando datos en segundo plano...")

        val resultado = descargarDatos() // llamada a función suspend
        println(resultado)
    }

    // Esperamos a que la corrutina termine
    job.join()

    println("Fin del programa")
}
