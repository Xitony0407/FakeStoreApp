package com.example.stifakestoreapp.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Usamos la fuente por defecto del sistema (generalmente Roboto) por sencillez.
// Si deseas una fuente personalizada, tendrías que definirla aquí.
val AppFontFamily = FontFamily.Default

// Definición de estilos de texto para la "Evolve Store"
val Typography = Typography(

    // 1. TÍTULO PRINCIPAL DE PANTALLA (Display)
    displaySmall = TextStyle(
        fontFamily = AppFontFamily,
        fontWeight = FontWeight.Bold, // Más énfasis para títulos principales
        fontSize = 28.sp,
        lineHeight = 36.sp,
        letterSpacing = 0.sp
    ),

    // 2. TÍTULOS DE PRODUCTO (Headline/Title)
    titleMedium = TextStyle(
        fontFamily = AppFontFamily,
        fontWeight = FontWeight.SemiBold, // Seminegrita para títulos de producto en la tarjeta
        fontSize = 18.sp, // Tamaño limpio
        lineHeight = 24.sp,
        letterSpacing = 0.15.sp
    ),

    // 3. CUERPO DE TEXTO (Body)
    bodyLarge = TextStyle(
        fontFamily = AppFontFamily,
        fontWeight = FontWeight.Normal, // Peso normal para legibilidad
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),

    // 4. TEXTO SECUNDARIO/DESCRIPCIÓN PEQUEÑA (Body Small)
    bodySmall = TextStyle(
        fontFamily = AppFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp, // Más pequeño para la descripción en la tarjeta
        lineHeight = 16.sp,
        letterSpacing = 0.4.sp
    ),

    // 5. ETIQUETAS Y PRECIOS (Label Large)
    labelLarge = TextStyle(
        fontFamily = AppFontFamily,
        fontWeight = FontWeight.Bold, // ¡Muy importante para destacar el precio!
        fontSize = 16.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp
    )
)