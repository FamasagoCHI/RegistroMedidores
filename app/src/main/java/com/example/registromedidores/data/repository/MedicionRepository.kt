package com.example.registromedidores.data.repository

import com.example.registromedidores.data.dao.MedicionDao
import com.example.registromedidores.data.entity.Medicion

/**
 * Repositorio encargado de centralizar el acceso a los datos.
 */
class MedicionRepository(
    private val dao: MedicionDao
) {

    val listaMediciones = dao.obtenerMediciones()

    suspend fun insertar(medicion: Medicion) {
        dao.insertarMedicion(medicion)
    }

    suspend fun eliminar(medicion: Medicion) {
        dao.eliminarMedicion(medicion)
    }
}