package com.example.registromedidores.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.registromedidores.data.dao.MedicionDao
import com.example.registromedidores.data.entity.Medicion

/**
 * Base de datos principal de la aplicación.
 */
@Database(
    entities = [Medicion::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun medicionDao(): MedicionDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "registro_medidores_db"
                ).build()

                INSTANCE = instance

                instance
            }
        }
    }
}