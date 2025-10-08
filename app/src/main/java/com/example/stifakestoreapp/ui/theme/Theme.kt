package com.example.stifakestoreapp.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// --- REEMPLAZO DE COLORES POR LA PALETA "EVOLVE STORE" ---

// Definición para el tema oscuro (Mantenemos la estructura por si se usa, pero priorizaremos el tema claro)
private val DarkColorScheme = darkColorScheme(
    primary = PrimaryLight, // Tono más claro para el oscuro
    secondary = SecondaryColor,
    tertiary = PrimaryColor,
    background = TextDark, // Usar un color muy oscuro para el fondo
    surface = TextDark,
    onPrimary = TextLight,
    onSecondary = TextDark,
    onBackground = TextLight,
    onSurface = TextLight
)

// Definición para el tema claro: ¡El corazón de nuestro diseño!
private val LightColorScheme = lightColorScheme(
    primary = LightPrimary, // #009688
    secondary = LightSecondary, // #FFC107
    background = LightBackground, // #FAFAFA
    surface = LightSurface, // #FFFFFF (Fondo de tarjetas)

    // Colores 'On' (lo que se dibuja sobre la superficie)
    onPrimary = LightOnPrimary, // Blanco sobre PrimaryColor
    onSecondary = LightOnSecondary, // Texto oscuro sobre SecondaryColor
    onBackground = LightOnSurface, // Texto oscuro sobre Background
    onSurface = LightOnSurface, // Texto oscuro sobre Surface

    // Este es clave para el texto secundario en la ProductCard
    onSurfaceVariant = LightOnSurfaceVariant
)


@Composable
fun STIFakeStoreAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Desactivamos dynamicColor por defecto, priorizando nuestra paleta coherente
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    // Usamos LightColorScheme como base, ignorando dynamicColor para mantener la coherencia
    // y alto enfoque de diseño requerido.
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    // Efecto secundario: Ajustar la barra de estado para que coincida con el tema (opcional, pero profesional)
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography, // ¡Aquí se inyecta nuestra jerarquía tipográfica!
        content = content
    )
}