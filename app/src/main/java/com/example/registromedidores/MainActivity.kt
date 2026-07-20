package com.example.registromedidores

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.registromedidores.data.database.AppDatabase
import com.example.registromedidores.data.repository.MedicionRepository
import com.example.registromedidores.navigation.AppNavigation
import com.example.registromedidores.viewmodel.MedicionViewModel
import com.example.registromedidores.viewmodel.MedicionViewModelFactory

/**
 * Actividad principal de la aplicación.
 * Inicializa la base de datos, el repositorio, el ViewModel y la navegación.
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        val database = AppDatabase.getDatabase(applicationContext)
        val repository = MedicionRepository(database.medicionDao())
        val factory = MedicionViewModelFactory(repository)

        setContent {
            MaterialTheme {
                val medicionViewModel: MedicionViewModel = viewModel(
                    factory = factory
                )

                AppNavigation(
                    viewModel = medicionViewModel
                )
            }
        }
    }
}