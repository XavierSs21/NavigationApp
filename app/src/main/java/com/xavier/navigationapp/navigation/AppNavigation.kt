package com.xavier.navigationapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.xavier.navigationapp.views.PantallaA
import com.xavier.navigationapp.views.PantallaB
import com.xavier.navigationapp.views.PantallaC

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "pantalla_a",
        modifier = modifier
    ) {
        composable("pantalla_a") { PantallaA(navController) }
        composable("pantalla_b/{nombre}") { backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("nombre") ?: ""
            PantallaB(nombre, navController)
        }
        composable("pantalla_c") { PantallaC(navController) }
    }
}