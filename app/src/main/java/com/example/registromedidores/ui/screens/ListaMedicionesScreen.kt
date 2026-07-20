package com.example.registromedidores.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.registromedidores.data.entity.Medicion
import com.example.registromedidores.navigation.Routes
import com.example.registromedidores.viewmodel.MedicionViewModel
import androidx.compose.ui.res.stringResource
import com.example.registromedidores.R
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

/**
 * Pantalla principal que muestra todas las mediciones registradas.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaMedicionesScreen(
    navController: NavController,
    viewModel: MedicionViewModel
) {
    val mediciones by viewModel.mediciones.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.titulo_lista),
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate(Routes.REGISTRO)
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = stringResource(R.string.agregar)
                )
            }
        }
    ) { innerPadding ->

        if (mediciones.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.sin_registros),
                    fontSize = 18.sp
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items = mediciones,
                    key = { medicion -> medicion.id }
                ) { medicion ->
                    MedicionItem(
                        medicion = medicion,
                        onEliminar = {
                            viewModel.eliminarMedicion(medicion)
                        }
                    )
                }
            }
        }
    }
}

/**
 * Componente reutilizable que representa una medición dentro de la lista.
 */
@Composable
fun MedicionItem(
    medicion: Medicion,
    onEliminar: () -> Unit
) {
    val icono = obtenerIconoMedidor(medicion.tipoServicio)
    var mostrarConfirmacion by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icono,
                contentDescription = medicion.tipoServicio
            )

            Spacer(modifier = Modifier.padding(horizontal = 8.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = medicion.tipoServicio,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = stringResource(
                        R.string.etiqueta_valor,
                        medicion.valorMedidor.toString()
                    )
                )

                Text(
                    text = stringResource(
                        R.string.etiqueta_fecha,
                        medicion.fecha
                    )
                )
            }

            IconButton(
                onClick = {
                    mostrarConfirmacion = true
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = stringResource(R.string.eliminar)
                )
            }
        }
    }

    if (mostrarConfirmacion) {
        AlertDialog(
            onDismissRequest = {
                mostrarConfirmacion = false
            },
            title = {
                Text(
                    text = stringResource(R.string.confirmar_eliminacion)
                )
            },
            text = {
                Text(
                    text = stringResource(R.string.mensaje_eliminacion)
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onEliminar()
                        mostrarConfirmacion = false
                    }
                ) {
                    Text(
                        text = stringResource(R.string.eliminar)
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        mostrarConfirmacion = false
                    }
                ) {
                    Text(
                        text = stringResource(R.string.cancelar)
                    )
                }
            }
        )
    }
}

/**
 * Retorna el icono correspondiente al tipo de servicio.
 */
fun obtenerIconoMedidor(tipoServicio: String): ImageVector {
    return when (tipoServicio) {
        "Agua" -> Icons.Default.WaterDrop
        "Luz" -> Icons.Default.Lightbulb
        "Gas" -> Icons.Default.LocalFireDepartment
        else -> Icons.Default.WaterDrop
    }
}