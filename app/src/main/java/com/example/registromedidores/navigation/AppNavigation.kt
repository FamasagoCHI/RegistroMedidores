package com.example.registromedidores.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.registromedidores.ui.screens.ListaMedicionesScreen
import com.example.registromedidores.ui.screens.RegistroMedicionScreen
import com.example.registromedidores.viewmodel.MedicionViewModel

/**
 * Gestiona la navegación entre las pantallas.
 */
@Composable
fun AppNavigation(
    viewModel: MedicionViewModel
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LISTA
    ) {

        composable(Routes.LISTA) {

            ListaMedicionesScreen(
                navController,
                viewModel
            )

        }

        composable(Routes.REGISTRO) {

            RegistroMedicionScreen(
                navController,
                viewModel
            )

        }

    }

}