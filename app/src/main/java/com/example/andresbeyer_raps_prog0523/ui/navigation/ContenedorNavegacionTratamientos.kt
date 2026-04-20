package com.example.andresbeyer_raps_prog0523.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.andresbeyer_raps_prog0523.ui.PantallaFormularioTratamiento
import com.example.andresbeyer_raps_prog0523.ui.PantallaListaRegistrosTratamiento
import com.example.andresbeyer_raps_prog0523.ui.ViewModelRegistrosTratamiento

//rutas de la aplicacióm

object RutasPantallasTratamiento {
    const val LISTA_REGISTROS = "lista_registros_tratamiento"
    const val FORMULARIO = "formulario_tratamiento"
    const val ARG_ID_REGISTRO = "id_registro"
}

//define pantallas y links ente ellas
// Pag 3 punto 8
@Composable
fun ContenedorNavegacionTratamientos(
    viewModel: ViewModelRegistrosTratamiento,
    controladorNavegacion: NavHostController = rememberNavController(),
) {
    NavHost(
        navController = controladorNavegacion,
        startDestination = RutasPantallasTratamiento.LISTA_REGISTROS,
    ) {
        composable(RutasPantallasTratamiento.LISTA_REGISTROS) {
            PantallaListaRegistrosTratamiento(
                viewModel = viewModel,
                alPulsarAgregarTratamiento = {
                    controladorNavegacion.navigate("${RutasPantallasTratamiento.FORMULARIO}/0")
                },
                alPulsarEditarTratamiento = { id ->
                    controladorNavegacion.navigate("${RutasPantallasTratamiento.FORMULARIO}/$id")
                }
            )
        }
        composable(
            route = "${RutasPantallasTratamiento.FORMULARIO}/{${RutasPantallasTratamiento.ARG_ID_REGISTRO}}",
            arguments = listOf(
                navArgument(RutasPantallasTratamiento.ARG_ID_REGISTRO) { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val idRegistro = backStackEntry.arguments?.getLong(RutasPantallasTratamiento.ARG_ID_REGISTRO) ?: 0L
            PantallaFormularioTratamiento(
                viewModel = viewModel,
                idRegistro = idRegistro,
                alVolverAtras = { controladorNavegacion.popBackStack() },
            )
        }
    }
}
