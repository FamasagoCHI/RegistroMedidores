package com.example.registromedidores.data.dao

import androidx.room.*
import com.example.registromedidores.data.entity.Medicion
import kotlinx.coroutines.flow.Flow

/**
 * DAO para realizar operaciones sobre la tabla de mediciones.
 */
@Dao
interface MedicionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarMedicion(medicion: Medicion)

    @Query("SELECT * FROM mediciones ORDER BY fecha DESC")
    fun obtenerMediciones(): Flow<List<Medicion>>

    @Delete
    suspend fun eliminarMedicion(medicion: Medicion)
}