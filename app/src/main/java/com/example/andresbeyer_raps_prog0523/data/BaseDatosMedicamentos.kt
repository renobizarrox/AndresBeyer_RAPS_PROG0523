package com.example.andresbeyer_raps_prog0523.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

// base de datos ROOM (SQLite) de la app.
// garantiza un único archivo de db por aplicación (patrón singleton).

@Database(
    entities = [RegistroTratamientoMedicamento::class],
    version = 2,
    exportSchema = false,
)
@TypeConverters(ConvertidoresViaMedicamento::class)
abstract class BaseDatosMedicamentos : RoomDatabase() {

    abstract fun daoTratamientosMedicamentos(): DaoTratamientosMedicamentos

    companion object {
        @Volatile
        private var instancia: BaseDatosMedicamentos? = null

        fun obtenerInstancia(contexto: Context): BaseDatosMedicamentos =
            instancia ?: synchronized(this) {
                instancia ?: Room.databaseBuilder(
                    contexto.applicationContext,
                    BaseDatosMedicamentos::class.java,
                    "medicamentos_tratamientos.db",
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { instancia = it }
            }
    }
}
