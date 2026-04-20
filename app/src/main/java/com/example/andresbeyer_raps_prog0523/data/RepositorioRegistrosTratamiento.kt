package com.example.andresbeyer_raps_prog0523.data

import kotlinx.coroutines.flow.Flow

// acceso a datos
class RepositorioRegistrosTratamiento(
    private val dao: DaoTratamientosMedicamentos,
) {

    fun flujoTodosLosRegistros(): Flow<List<RegistroTratamientoMedicamento>> =
        dao.obtenerTodosLosRegistros()

    suspend fun obtenerRegistroPorId(id: Long): RegistroTratamientoMedicamento? =
        dao.obtenerRegistroPorId(id)

    suspend fun guardarRegistro(registro: RegistroTratamientoMedicamento) {
        dao.insertarRegistro(registro)
    }

    suspend fun eliminarRegistro(registro: RegistroTratamientoMedicamento) {
        dao.eliminarRegistro(registro)
    }
}
