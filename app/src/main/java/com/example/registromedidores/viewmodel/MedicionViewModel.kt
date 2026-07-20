package com.example.registromedidores.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.registromedidores.data.entity.Medicion
import com.example.registromedidores.data.repository.MedicionRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * ViewModel encargado de gestionar los datos y la lógica de las mediciones.
 */
class MedicionViewModel(
    private val repository: MedicionRepository
) : ViewModel() {

    val mediciones: StateFlow<List<Medicion>> =
        repository.listaMediciones.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )
    /**
     * Comprueba si ya existe una medición del mismo servicio
     * registrada para la misma fecha.
     */
    fun existeMedicion(
        tipoServicio: String,
        fecha: String
    ): Boolean {
        return mediciones.value.any { medicion ->
            medicion.tipoServicio.equals(
                tipoServicio,
                ignoreCase = true
            ) && medicion.fecha == fecha
        }
    }
    fun guardarMedicion(
        tipoServicio: String,
        valorMedidor: Double,
        fecha: String
    ) {
        val nuevaMedicion = Medicion(
            tipoServicio = tipoServicio,
            valorMedidor = valorMedidor,
            fecha = fecha
        )

        viewModelScope.launch {
            repository.insertar(nuevaMedicion)
        }
    }

    fun eliminarMedicion(medicion: Medicion) {
        viewModelScope.launch {
            repository.eliminar(medicion)
        }
    }
}

/**
 * Factoría utilizada para crear el ViewModel con su repositorio.
 */
class MedicionViewModelFactory(
    private val repository: MedicionRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MedicionViewModel::class.java)) {
            return MedicionViewModel(repository) as T
        }

        throw IllegalArgumentException("ViewModel desconocido")
    }
}