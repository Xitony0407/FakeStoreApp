package com.example.stifakestoreapp.screens

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavController
import com.example.stifakestoreapp.components.ProductCard
import com.example.stifakestoreapp.models.Product
import com.example.stifakestoreapp.services.ProductService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController
) {
    val BASE_URL = "https://fakestoreapi.com/"
    var products by remember { mutableStateOf(listOf<Product>()) }
    var loading by remember { mutableStateOf(true) }

    // Lógica de carga de datos (Se mantiene tu lógica original de Retrofit)
    LaunchedEffect(true) {
        try {
            Log.i("HomeScreen", "Iniciando carga de productos")
            val retrofit = Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
            val service = retrofit.create(ProductService::class.java)
            val result = withContext(Dispatchers.IO) {
                service.getAllProducts()
            }
            products = result
            loading = false
        } catch (e: Exception) {
            Log.e("HomeScreen", "Algo falló: ${e.toString()}")
            loading = false
        }
    }

    // Estructura principal con barra de aplicación y fondo
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Ximena Store", // Nombre de nuestra marca
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.ExtraBold
                        ),
                        color = MaterialTheme.colorScheme.onPrimary // Texto blanco sobre el PrimaryColor
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary // Usar nuestro PrimaryColor
                )
            )
        },
        // Aplicamos nuestro BackgroundColor (LightBackground) al fondo de la pantalla
        modifier = Modifier.background(MaterialTheme.colorScheme.background)
    ) { paddingValues ->

        if (loading) {
            // ESTADO DE CARGA SIMPLE: CircularProgressIndicator
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues), // Respeta el espacio de la TopAppBar
                contentAlignment = Alignment.Center
            ) {
                // Usamos el color primario de nuestra marca para el indicador
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
        } else {
            // LISTADO DE PRODUCTOS
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                items(products) { product ->
                    // Uso del ProductCard con el diseño profesional refactorizado
                    ProductCard(
                        product = product,
                        onClick = {
                            // Navegación a la pantalla de detalle
                            navController.navigate(ProductDetailScreenRoute(product.id))
                        }
                    )
                }
            }
        }
    }
}