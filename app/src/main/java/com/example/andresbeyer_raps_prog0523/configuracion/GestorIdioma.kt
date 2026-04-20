package com.example.andresbeyer_raps_prog0523.configuracion

import android.app.Application
import android.content.Context
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat

// gestiona los idiomas disponibles
object GestorIdioma {

    private const val ARCHIVO_PREFS = "configuracion_app"
    private const val CLAVE_IDIOMA = "codigo_idioma"

    const val CODIGO_SISTEMA = "sistema"
    const val CODIGO_ESPANOL = "es"
    const val CODIGO_INGLES = "en"

    fun codigoGuardado(contexto: Context): String =
        contexto.getSharedPreferences(ARCHIVO_PREFS, Context.MODE_PRIVATE)
            .getString(CLAVE_IDIOMA, CODIGO_SISTEMA) ?: CODIGO_SISTEMA

    // aplica el idioma almacenado
    fun aplicarPreferenciaGuardada(aplicacion: Application) {
        aplicarCodigo(aplicacion, codigoGuardado(aplicacion))
    }

    fun aplicarCodigo(contexto: Context, codigo: String) {
        contexto.getSharedPreferences(ARCHIVO_PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(CLAVE_IDIOMA, codigo)
            .apply()
        val listaLocales = when (codigo) {
            CODIGO_ESPANOL -> LocaleListCompat.forLanguageTags("es")
            CODIGO_INGLES -> LocaleListCompat.forLanguageTags("en")
            else -> LocaleListCompat.getEmptyLocaleList()
        }
        AppCompatDelegate.setApplicationLocales(listaLocales)
    }
}
