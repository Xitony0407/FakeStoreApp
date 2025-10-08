package com.example.stifakestoreapp.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.stifakestoreapp.models.Product
import com.example.stifakestoreapp.models.Rating
import com.example.stifakestoreapp.ui.theme.STIFakeStoreAppTheme
// Asumiendo que has definido SecondaryColor en Color.kt
// import com.example.stifakestoreapp.ui.theme.SecondaryColor // Descomentar al crear Color.kt

@Composable
fun ProductCard(
    product : Product,
    onClick : () -> Unit
){
    // Usamos Card para la elevación, bordes redondeados y sombra sutil.
    Card(
        modifier = Modifier
            .padding(horizontal = 8.dp, vertical = 4.dp)
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(2.dp), // Sombra sutil
        shape = RoundedCornerShape(12.dp), // Bordes redondeados
        colors = CardDefaults.cardColors(
            // Usará el color de fondo de la tarjeta del tema (ej. Blanco/Fondo Claro)
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row (
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Imagen: Más prominente y cuadrada, pero con esquinas redondeadas
            AsyncImage(
                model = product.image,
                contentDescription = product.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(90.dp)
                    .clip(RoundedCornerShape(8.dp)) // Esquinas redondeadas para la imagen
            )

            Spacer(modifier = Modifier.width(10.dp))

            Column (
                modifier = Modifier
                    .weight(1f) // Ocupa el espacio restante
                    .align(Alignment.Top) // Alineación superior para el texto
            ){
                // Título: Usamos el estilo 'titleMedium' para un encabezado limpio
                Text(
                    text = product.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                // Descripción: Texto secundario y discreto
                Text(
                    text = product.description,
                    style = MaterialTheme.typography.bodySmall, // Fuente pequeña para descripción
                    color = MaterialTheme.colorScheme.onSurfaceVariant, // Color de texto secundario
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Precio: Destacado con color secundario
                Text(
                    text = "$${product.price}",
                    style = MaterialTheme.typography.labelLarge.copy( // labelLarge para precio
                        fontWeight = FontWeight.Bold // Negrita
                    ),
                    // Usamos el color 'Secondary' (si lo defines en el tema)
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }
    }
}

// El Preview se mantiene igual.
@Preview
@Composable
fun ProductCardPreview(){
    STIFakeStoreAppTheme {
        ProductCard(
            product = Product(
                id = 1,
                title = "iPhone 16 Pro Max de 1TB: Nuevo Diseño Futurista con Acabado Titanio Oscuro",
                price = 16000.0,
                description = "Un iPhone chido con un diseño revolucionario y el mejor sistema de cámaras que Apple haya creado.",
                category = "Electronica",
                image = "",
                rating = Rating(
                    rate = 5.0,
                    count = 12
                )
            ),
            onClick = { }
        )
    }
}