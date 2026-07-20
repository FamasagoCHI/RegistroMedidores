package com.example.registromedidores.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.registromedidores.R
import com.example.registromedidores.viewmodel.MedicionViewModel
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone
import java.util.Date

/**
 * Pantalla que permite ingresar una nueva lectura de medidor.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroMedicionScreen(
    navController: NavController,
    viewModel: MedicionViewModel
) {
    var valorMedidor by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }
    var mensajeError by remember { mutableStateOf("") }
    var mostrarCalendario by remember { mutableStateOf(false) }

    val errorValorVacio = stringResource(R.string.error_valor_vacio)
    val errorValorNumerico = stringResource(R.string.error_valor_numerico)
    val errorValorPositivo = stringResource(R.string.error_valor_positivo)
    val errorFechaVacia = stringResource(R.string.error_fecha_vacia)
    val errorFechaFutura = stringResource(R.string.error_fecha_futura)
    val errorRegistroDuplicado = stringResource(R.string.error_registro_duplicado)

    val tiposServicio = listOf(
        stringResource(R.string.agua),
        stringResource(R.string.luz),
        stringResource(R.string.gas)
    )

    var tipoSeleccionado by remember {
        mutableStateOf(tiposServicio.first())
    }

    val estadoCalendario = rememberDatePickerState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.titulo_registro),
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = valorMedidor,
            onValueChange = { nuevoValor ->
                valorMedidor = nuevoValor
                mensajeError = ""
            },
            label = {
                Text(text = stringResource(R.string.valor_medidor))
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = fecha,
                onValueChange = {},
                readOnly = true,
                enabled = false,
                label = {
                    Text(text = stringResource(R.string.fecha))
                },
                trailingIcon = {
                    IconButton(
                        onClick = {
                            mostrarCalendario = true
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.CalendarMonth,
                            contentDescription = stringResource(
                                R.string.seleccionar_fecha
                            )
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clickable {
                        mostrarCalendario = true
                    }
            )
        }

        if (mostrarCalendario) {
            DatePickerDialog(
                onDismissRequest = {
                    mostrarCalendario = false
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            val fechaSeleccionada =
                                estadoCalendario.selectedDateMillis

                            if (fechaSeleccionada != null) {

                                val calendarioSeleccionado =
                                    Calendar.getInstance(
                                        TimeZone.getTimeZone("UTC")
                                    ).apply {
                                        timeInMillis = fechaSeleccionada
                                        set(Calendar.HOUR_OF_DAY, 0)
                                        set(Calendar.MINUTE, 0)
                                        set(Calendar.SECOND, 0)
                                        set(Calendar.MILLISECOND, 0)
                                    }

                                val calendarioActual =
                                    Calendar.getInstance(
                                        TimeZone.getTimeZone("UTC")
                                    ).apply {
                                        set(Calendar.HOUR_OF_DAY, 0)
                                        set(Calendar.MINUTE, 0)
                                        set(Calendar.SECOND, 0)
                                        set(Calendar.MILLISECOND, 0)
                                    }

                                if (calendarioSeleccionado.after(calendarioActual)) {
                                    mensajeError = errorFechaFutura
                                } else {
                                    val formato = SimpleDateFormat(
                                        "dd-MM-yyyy",
                                        Locale.getDefault()
                                    ).apply {
                                        timeZone = TimeZone.getTimeZone("UTC")
                                    }

                                    fecha = formato.format(
                                        Date(fechaSeleccionada)
                                    )

                                    mensajeError = ""
                                }
                            }

                            mostrarCalendario = false
                        }
                    ) {
                        Text(
                            text = stringResource(R.string.aceptar)
                        )
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            mostrarCalendario = false
                        }
                    ) {
                        Text(
                            text = stringResource(R.string.cancelar)
                        )
                    }
                }
            ) {
                DatePicker(
                    state = estadoCalendario
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = stringResource(R.string.tipo_medidor),
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.align(Alignment.Start)
        )

        Spacer(modifier = Modifier.height(8.dp))

        tiposServicio.forEach { tipo ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                RadioButton(
                    selected = tipoSeleccionado == tipo,
                    onClick = {
                        tipoSeleccionado = tipo
                    }
                )

                Text(text = tipo)
            }
        }

        if (mensajeError.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))

            Text(text = mensajeError)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                val valorNumerico = valorMedidor
                    .replace(",", ".")
                    .toDoubleOrNull()

                when {
                    valorMedidor.isBlank() -> {
                        mensajeError = errorValorVacio
                    }

                    valorNumerico == null -> {
                        mensajeError = errorValorNumerico
                    }

                    valorNumerico <= 0 -> {
                        mensajeError = errorValorPositivo
                    }

                    fecha.isBlank() -> {
                        mensajeError = errorFechaVacia
                    }

                    viewModel.existeMedicion(
                        tipoServicio = tipoSeleccionado,
                        fecha = fecha
                    ) -> {
                        mensajeError = errorRegistroDuplicado
                    }

                    else -> {
                        viewModel.guardarMedicion(
                            tipoServicio = tipoSeleccionado,
                            valorMedidor = valorNumerico,
                            fecha = fecha
                        )

                        navController.popBackStack()
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(R.string.guardar)
            )
        }
    }
}