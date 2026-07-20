package com.example.registromedidores.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad que representa una lectura de un medidor.
 * Se almacena en la tabla "mediciones".
 */
@Entity(tableName = "mediciones")
data class Medicion(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val tipoServicio: String,

    val valorMedidor: Double,

    val fecha: String
)