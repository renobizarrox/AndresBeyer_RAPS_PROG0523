package com.example.andresbeyer_raps_prog0523.data

import androidx.room.Entity
import androidx.room.PrimaryKey

//clase de tratamiento de medicamento
// OOP/POO Pag 3 punto 1
@Entity(tableName = "tratamientos_medicamentos")
data class RegistroTratamientoMedicamento(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val nombreMedicamento: String,
    val cantidadUnidades: Int,
    val unidadDosis: UnidadDosis,
    val descripcionPeriodicidad: String,
    val viaAdministracion: ViaAdministracionMedicamento,
    val horaToma: String = "",
)
