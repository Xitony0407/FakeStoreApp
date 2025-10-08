package com.example.stifakestoreapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.stifakestoreapp.screens.HomeScreen
import com.example.stifakestoreapp.screens.HomeScreenRoute
import com.example.stifakestoreapp.screens.ProductDetailScreen
import com.example.stifakestoreapp.screens.ProductDetailScreenRoute
import com.example.stifakestoreapp.ui.theme.STIFakeStoreAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            STIFakeStoreAppTheme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = HomeScreenRoute
                    ) {
                        // 1. HOME SCREEN
                        composable<HomeScreenRoute> {
                            HomeScreen(
                                navController = navController
                            )
                        }

                        // 2. DETAIL SCREEN
                        composable<ProductDetailScreenRoute> { backStack ->
                            val args = backStack.toRoute<ProductDetailScreenRoute>()

                            // AQUI SE CORRIGE: Se pasa el navController a la pantalla de detalle
                            ProductDetailScreen(
                                id = args.id,
                                navController = navController
                            )
                        }
                    }
                }
            }
        }
    }
}