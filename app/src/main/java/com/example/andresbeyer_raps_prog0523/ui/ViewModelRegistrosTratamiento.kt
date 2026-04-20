package com.example.andresbeyer_raps_prog0523.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.andresbeyer_raps_prog0523.data.RegistroTratamientoMedicamento
import com.example.andresbeyer_raps_prog0523.data.RepositorioRegistrosTratamiento
import com.example.andresbeyer_raps_prog0523.data.UnidadDosis
import com.example.andresbeyer_raps_prog0523.data.ViaAdministracionMedicamento
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// viewmodel pag 3 punto 6
// el insert se hace en corrutina para no bloquear la interfaz.(Pag 3 punto 10)

class ViewModelRegistrosTratamiento(
    private val repositorio: RepositorioRegistrosTratamiento,
) : ViewModel() {

    // Lista observable de filas guardadas en SQLite (orden más reciente primero).
    val registrosTratamiento: StateFlow<List<RegistroTratamientoMedicamento>> =
        repositorio
            .flujoTodosLosRegistros()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList(),
            )

    // Obtiene un registo por su ID.

    suspend fun obtenerRegistroPorId(id: Long): RegistroTratamientoMedicamento? {
        return repositorio.obtenerRegistroPorId(id)
    }

    //Construye un objeto RegistroTratamientoMedicamento y lo persiste en en background.
    //Si el id es 0, se crea uno nuevo, de lo conteario actualiza el que corresponda a la id.
    //pag 3 punto 3

    fun guardarOActualizarTratamiento(
        id: Long = 0,
        nombreMedicamento: String,
        cantidadUnidades: Int,
        unidadDosis: UnidadDosis,
        descripcionPeriodicidad: String,
        viaAdministracion: ViaAdministracionMedicamento,
        horaToma: String,
    ) {
        viewModelScope.launch {
            repositorio.guardarRegistro(
                RegistroTratamientoMedicamento(
                    id = id,
                    nombreMedicamento = nombreMedicamento.trim(),
                    cantidadUnidades = cantidadUnidades,
                    unidadDosis = unidadDosis,
                    descripcionPeriodicidad = descripcionPeriodicidad.trim(),
                    viaAdministracion = viaAdministracion,
                    horaToma = horaToma.trim(),
                ),
            )
        }
    }


    // Elimina el registro de la db.

    fun eliminarTratamiento(registro: RegistroTratamientoMedicamento) {
        viewModelScope.launch {
            repositorio.eliminarRegistro(registro)
        }
    }
}


// Crea el ViewModel inyectando el repositorio ya el constructor no está vacío.

class FabricaViewModelRegistrosTratamiento(
    private val repositorio: RepositorioRegistrosTratamiento,
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ViewModelRegistrosTratamiento::class.java)) {
            return ViewModelRegistrosTratamiento(repositorio) as T
        }
        throw IllegalArgumentException("ViewModel desconocida: ${modelClass.name}")
    }
}
