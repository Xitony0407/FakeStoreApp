package com.example.stifakestoreapp.ui.theme

import androidx.compose.ui.graphics.Color

// --- PALETA BASE (Evolve Store) ---

// Color Primario (Usado para botones, barras de navegación, acciones principales)
val PrimaryColor = Color(0xFF009688) // Teal/Cian Oscuro
val PrimaryLight = Color(0xFF4DB6AC) // Tono más claro del primario

// Color Secundario (Usado para acentos, precios, ratings)
val SecondaryColor = Color(0xFFFFC107) // Ámbar/Amarillo Cálido

// Color de Fondo (Fondo de pantalla general)
val BackgroundLight = Color(0xFFFAFAFA) // Gris Muy Claro
val SurfaceColor = Color(0xFFFFFFFF) // Fondo de tarjetas/componentes

// Colores de Texto y Superficies
val TextDark = Color(0xFF212121) // Texto principal
val TextMedium = Color(0xFF757575) // Texto secundario
val TextLight = Color(0xFFFFFFFF) // Texto sobre el color primario (OnPrimary)


// --- COLORES DEL TEMA CLARO DE COMPOSE (LIGHT THEME) ---

val LightPrimary = PrimaryColor
val LightOnPrimary = TextLight
val LightSecondary = SecondaryColor
val LightOnSecondary = TextDark
val LightTertiary = PrimaryLight
val LightBackground = BackgroundLight
val LightSurface = SurfaceColor
val LightOnSurface = TextDark
val LightOnSurfaceVariant = TextMedium // Para texto menos importante
val LightError = Color(0xFFB00020) // Color de error estándar

// Puedes definir una paleta oscura aquí si el proyecto lo requiere,
// manteniendo la coherencia de los tonos:
// val DarkPrimary = Color(0xFF004D40) // Dark Teal
// ...