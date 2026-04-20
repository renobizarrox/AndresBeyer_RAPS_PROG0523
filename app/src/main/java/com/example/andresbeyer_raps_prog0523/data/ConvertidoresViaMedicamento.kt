package com.example.andresbeyer_raps_prog0523.data

import androidx.room.TypeConverter

// Convierte enums usados en la entidad Room a texto en SQLite y al revés al leer.

class ConvertidoresViaMedicamento {

    @TypeConverter
    fun viaATexto(valor: ViaAdministracionMedicamento): String = valor.name

    @TypeConverter
    fun textoAVia(texto: String): ViaAdministracionMedicamento =
        ViaAdministracionMedicamento.valueOf(texto)

    @TypeConverter
    fun unidadATexto(valor: UnidadDosis): String = valor.name

    @TypeConverter
    fun textoAUnidad(texto: String): UnidadDosis = UnidadDosis.valueOf(texto)
}
