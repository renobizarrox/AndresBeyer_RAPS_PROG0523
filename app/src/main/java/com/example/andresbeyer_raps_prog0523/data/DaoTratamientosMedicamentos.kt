package com.example.andresbeyer_raps_prog0523.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

// consultas usadas en la aplicación
@Dao
interface DaoTratamientosMedicamentos {

    @Query("SELECT * FROM tratamientos_medicamentos ORDER BY id DESC")
    fun obtenerTodosLosRegistros(): Flow<List<RegistroTratamientoMedicamento>>

    @Query("SELECT * FROM tratamientos_medicamentos WHERE id = :id")
    suspend fun obtenerRegistroPorId(id: Long): RegistroTratamientoMedicamento?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarRegistro(registro: RegistroTratamientoMedicamento): Long

    @Delete
    suspend fun eliminarRegistro(registro: RegistroTratamientoMedicamento)
}
