package com.example.andresbeyer_raps_prog0523

import android.app.Application
import com.example.andresbeyer_raps_prog0523.configuracion.GestorIdioma
import com.example.andresbeyer_raps_prog0523.data.BaseDatosMedicamentos
import com.example.andresbeyer_raps_prog0523.data.RepositorioRegistrosTratamiento

/**
 * Punto de entrada de la aplicación a nivel de proceso.
 * Aquí se crea la instancia de la base de datos ROOM como se pide en el document RAPS_PROG0523.docx
 * y del repositoio que usan la interfaz y el ViewModel para leer y guardar tatamientos.
 */
class AplicacionMedicamentos : Application() {

    override fun onCreate() {
        super.onCreate()
        //se aplica el idioma(Pag 3 punto 5)
        GestorIdioma.aplicarPreferenciaGuardada(this)
    }

    // Objeto Base de datos SQLite (ROOM Pag 3 punto 9); se utiliza lazy para no abrirla hasta que se necesite.
    val baseDeDatos by lazy { BaseDatosMedicamentos.obtenerInstancia(this) }

    // Capa que oculta los detalles del DAO y expone operaciones al ViewModel.
    val repositorioRegistrosTratamiento by lazy {
        RepositorioRegistrosTratamiento(baseDeDatos.daoTratamientosMedicamentos())
    }
}
