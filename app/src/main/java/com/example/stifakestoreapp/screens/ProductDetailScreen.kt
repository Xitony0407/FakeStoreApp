package com.example.stifakestoreapp.screens

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.stifakestoreapp.models.Product
import com.example.stifakestoreapp.services.ProductService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Se añade NavController para la función de volver (navegación)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
    id: Int,
    navController: NavController
) {
    val BASE_URL = "https://fakestoreapi.com/"
    var product by remember { mutableStateOf<Product?>(null) }
    var loading by remember { mutableStateOf(true) }

    LaunchedEffect(id) { // Lanzamos el efecto cuando el ID cambie
        loading = true // Inicia la carga
        try {
            val retrofit = Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
            val service = retrofit.create(ProductService::class.java)
            val result = withContext(Dispatchers.IO) {
                service.getProductById(id)
            }
            product = result
            loading = false // Carga finalizada
        } catch (e: Exception) {
            Log.e("ProductDetail", e.toString())
            loading = false // Carga finalizada con error
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = product?.title ?: "Detalle del Producto", // Título dinámico
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onPrimary,
                        maxLines = 1
                    )
                },
                navigationIcon = {
                    // Icono de flecha de regreso (consistente)
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary // Nuestro PrimaryColor
                )
            )
        },
        modifier = Modifier.background(MaterialTheme.colorScheme.background)
    ) { paddingValues ->

        // --- ESTADO DE CARGA ---
        if (loading || product == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                // Indicador de carga simple con nuestro color primario
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
        }
        // --- CONTENIDO DEL DETALLE ---
        else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(MaterialTheme.colorScheme.surface) // Fondo de la lista
            ) {
                item {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        // 1. IMAGEN GRANDE Y DESTACADA
                        AsyncImage(
                            model = product!!.image,
                            contentDescription = product!!.title,
                            contentScale = ContentScale.Fit, // Fit para no cortar la imagen
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(300.dp)
                                .padding(vertical = 16.dp)
                                .clip(RoundedCornerShape(16.dp)) // Esquinas redondeadas grandes
                                .background(MaterialTheme.colorScheme.background)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // 2. TÍTULO (Usamos el estilo de título principal)
                        Text(
                            text = product!!.title,
                            style = MaterialTheme.typography.displaySmall, // Título grande y negrita
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // 3. PRECIO Y RATING (Fila de acentos)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // PRECIO (Destacado con color de acento)
                            Text(
                                text = "$${product!!.price}",
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontWeight = FontWeight.ExtraBold
                                ),
                                color = MaterialTheme.colorScheme.secondary // Nuestro color Ámbar
                            )

                            // RATING (Iconografía consistente)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.Star, // Usando un ícono Filled
                                    contentDescription = "Rating",
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "${product!!.rating.rate} (${product!!.rating.count})",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Divider(modifier = Modifier.padding(vertical = 16.dp))

                        // 4. DESCRIPCIÓN
                        Text(
                            text = "Descripción",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = product!!.description,
                            style = MaterialTheme.typography.bodyLarge, // Texto legible
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(32.dp))

                        // 5. BOTÓN DE ACCIÓN (CTA)
                        Button(
                            onClick = { /* Lógica para añadir al carrito */ },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary // Nuestro PrimaryColor
                            )
                        ) {
                            Text(
                                text = "Añadir al Carrito",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }
        }
    }
}