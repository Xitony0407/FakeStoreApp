package com.example.stifakestoreapp.ui.theme

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext

fun main(){
    // UI -> Hilo principal
    // API -> Hilo para APIS
    //print("PINTANDO TEXT")
    //ESPACIO DONDE TRABAJAR - SCOPE
    //GlobalScope.launch {
      //  cLaunch()
    //}

    //2. Corrutina -> BLOQUEAR EL HILO -> NO SE DEBE UTILIZAR, ES UNICAMENTE PARA PRUEBAS
    //runBlocking {
        //cLaunch()

    //}


    //print("PINTANDO COLUMN")
    //print("PINTANDO CARD")
    print("Inicio en el hilo: ${Thread.currentThread().name}")
    cWithContext()
    print("El fin en el hilo: ${Thread.currentThread().name}")


    //cAsync()


}
//Corrutinas - Permiten ejecutar codigo asincrono
fun cLaunch(){
    GlobalScope.launch {
        print("Entrando a LAUNCH")
        delay(2000)
        print("Saliendo de LAUNCH")
    }
}

// 3. CORRUTINA -> NO SE UTILIZA PARA ANDROID
fun cAsync(){
    runBlocking {
        val result = async {
            print("Consultando datos de una api")
            delay(5000)
            print("Resultados traidos")
            "Datos"
        }
        print("El resultado es: ${result.await()}")
    }

    // 4. CORRUTINA - WITHCONTEXt -> NECESITA UN HILO DONDE CORRER O EL EDIFIFICO DONDE CORRER
    // PERMITE INTERCAMBIAR ENTRE 2 EDIFICIOS
    // Dispatcher main - PARA SOLO Y SOLO PARA UI
    // Dispatcer IO -> ENTRADAS Y SALIDAS COMO DB, API, ARCHIVOS, RED
    // DISPATCHER DEFAULT -> OPERACIONES MUY PESADAS, QUE REQUIERAN MUCHA CPU
    // DISPATCHER UNCONFINED -> ARRANCA EN EL HILO ACTUAL Y LUEGO SE CAMBIA A CUALQUIER OTRO
    // NO NECESITA AWAIT


}

fun cWithContext(){
    runBlocking {
        val result = withContext(Dispatchers.IO){
            print(" WithContext en el hilo: ${Thread.currentThread().name}")
            print(" Trayendo datos de api")
            delay(5000)
            print(" DATOS TRAIDOS")
            "{ agge: 17 } "
        }
        print(" El resultado es: $result")
    }
}