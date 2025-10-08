package com.example.stifakestoreapp.ui.theme

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

// LAMBDAS
// CALLBACK -> Funcion que manda a llamar a OTRA FUNCION

fun main(){
    val a = 2
    val b = 3

    val result = operarNumeros(a,b,)
    { param1, param2 ->
        //suma(param1, param2)
        param1 + param2
    }
    print(result)
}


fun operarNumeros(
    a: Int,
    b: Int,
    operacion: (Int, Int) -> Int
): Int{
    return operacion(a, b)
}


fun suma(a: Int, b: Int): Int{
    return a + b
}

fun resta(a: Int, b: Int): Int{
    return a - b
}

fun multiplicar(a:Int, b:Int): Int{
    return a * b
}

fun dividir(a:Int, b:Int): Int{
    return a / b
}


@Composable
fun MyColumn(){
    // Home SCREEN
    Column {
        MyCostumCard(
            onClick = {
                //NAVEGACION
            }
        )
    }
}

@Composable
fun MyCostumCard(onClick: ()->Unit){
    Box(
        modifier = Modifier
            .clickable {
                //Navegar
                onClick()
            }
    )
}