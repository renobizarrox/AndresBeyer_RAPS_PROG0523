package com.example.andresbeyer_raps_prog0523.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.andresbeyer_raps_prog0523.R
import com.example.andresbeyer_raps_prog0523.data.RegistroTratamientoMedicamento
import com.example.andresbeyer_raps_prog0523.data.UnidadDosis
import com.example.andresbeyer_raps_prog0523.data.ViaAdministracionMedicamento
import com.example.andresbeyer_raps_prog0523.ui.componentes.GrupoSegmentado
import com.example.andresbeyer_raps_prog0523.ui.configuracion.BotonConfiguracionIdioma
import kotlinx.coroutines.launch

/**
 * Fomulario para crear o editar un tratamiento.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaFormularioTratamiento(
    viewModel: ViewModelRegistrosTratamiento,
    idRegistro: Long = 0L,
    alVolverAtras: () -> Unit,
) {
    var textoNombreMedicamento by remember { mutableStateOf("") }
    var textoCantidadDosis by remember { mutableStateOf("") }
    var textoHoraToma by remember { mutableStateOf("") }

    val etiquetasFrecuencia = listOf(
        stringResource(R.string.sched_8h_short),
        stringResource(R.string.sched_12h_short),
        stringResource(R.string.sched_24h_short),
    )
    var indiceFrecuencia by remember { mutableStateOf(0) }
    var viaSeleccionada by remember { mutableStateOf(ViaAdministracionMedicamento.TOPICO) }
    var unidadDosisSeleccionada by remember { mutableStateOf(UnidadDosis.MG) }
    
    var registroOriginal by remember { mutableStateOf<RegistroTratamientoMedicamento?>(null) }
    var mostrarConfirmacionEliminar by remember { mutableStateOf(false) }

    // Cargar datos si estamos editando
    LaunchedEffect(idRegistro) {
        if (idRegistro > 0) {
            val registro = viewModel.obtenerRegistroPorId(idRegistro)
            if (registro != null) {
                registroOriginal = registro
                textoNombreMedicamento = registro.nombreMedicamento
                textoCantidadDosis = registro.cantidadUnidades.toString()
                textoHoraToma = registro.horaToma
                viaSeleccionada = registro.viaAdministracion
                unidadDosisSeleccionada = registro.unidadDosis
                val index = etiquetasFrecuencia.indexOf(registro.descripcionPeriodicidad)
                if (index >= 0) indiceFrecuencia = index
            }
        }
    }

    val textoFrecuenciaSeleccionada = etiquetasFrecuencia[
        indiceFrecuencia.coerceIn(etiquetasFrecuencia.indices),
    ]

    val estadoSnackbar = remember { SnackbarHostState() }
    val alcanceCorrutinas = rememberCoroutineScope()
    val estadoScroll = rememberScrollState()
    val mensajeValidacionFallida = stringResource(R.string.error_validation)

    val fomaCampo = RoundedCornerShape(16.dp)
    val coloresCampo = OutlinedTextFieldDefaults.colors(
        focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
        focusedBorderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
    )

    val ordenVias = listOf(
        ViaAdministracionMedicamento.TOPICO,
        ViaAdministracionMedicamento.ORAL,
        ViaAdministracionMedicamento.INHALADO,
    )
    val ordenUnidades = listOf(UnidadDosis.MG, UnidadDosis.PASTILLAS, UnidadDosis.ML)

    val textoPorVia = ordenVias.associateWith { via -> stringResource(via.idTextoSegmento()) }
    val textoPorUnidad = ordenUnidades.associateWith { u -> stringResource(u.idTextoSegmento()) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = stringResource(if (idRegistro > 0) R.string.screen_edit_title else R.string.screen_form_title),
                        style = MaterialTheme.typography.titleLarge,
                    )
                },
                navigationIcon = {
                    IconButton(onClick = alVolverAtras) {
                        Text(
                            text = stringResource(R.string.action_back),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                },
                actions = { BotonConfiguracionIdioma() },
            )
        },
        snackbarHost = { SnackbarHost(estadoSnackbar) },
    ) { rellenoSuperior ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(rellenoSuperior)
                .padding(horizontal = 20.dp)
                .verticalScroll(estadoScroll),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            Spacer(modifier = Modifier.height(8.dp))
            
            OutlinedTextField(
                value = textoNombreMedicamento,
                onValueChange = { textoNombreMedicamento = it },
                label = { Text(stringResource(R.string.label_medication_name)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = fomaCampo,
                colors = coloresCampo,
            )
            GrupoSegmentado(
                opciones = ordenVias,
                seleccion = viaSeleccionada,
                etiqueta = { via -> textoPorVia[via].orEmpty() },
                alElegir = { viaSeleccionada = it },
            )

            OutlinedTextField(
                value = textoCantidadDosis,
                onValueChange = { t -> textoCantidadDosis = t.filter { ch -> ch.isDigit() } },
                label = { Text(stringResource(R.string.label_dosis)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = fomaCampo,
                colors = coloresCampo,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            )
            GrupoSegmentado(
                opciones = ordenUnidades,
                seleccion = unidadDosisSeleccionada,
                etiqueta = { u -> textoPorUnidad[u].orEmpty() },
                alElegir = { unidadDosisSeleccionada = it },
            )

            OutlinedTextField(
                value = textoHoraToma,
                onValueChange = { textoHoraToma = it },
                label = { Text(stringResource(R.string.label_horario)) },
                placeholder = { Text(stringResource(R.string.hint_hora_toma)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = fomaCampo,
                colors = coloresCampo,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            )
            GrupoSegmentado(
                opciones = etiquetasFrecuencia,
                seleccion = textoFrecuenciaSeleccionada,
                etiqueta = { it },
                alElegir = { elegido ->
                    indiceFrecuencia = etiquetasFrecuencia.indexOf(elegido).takeIf { it >= 0 } ?: 0
                },
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp, bottom = 28.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (idRegistro > 0) {
                    OutlinedButton(
                        onClick = { mostrarConfirmacionEliminar = true },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = MaterialTheme.colorScheme.error
                        )
                    ) {
                        Text(stringResource(R.string.action_delete))
                    }
                }

                Button(
                    onClick = {
                        val cantidad = textoCantidadDosis.toIntOrNull()
                        val incompleto = textoNombreMedicamento.isBlank() || cantidad == null || cantidad <= 0
                        if (incompleto) {
                            alcanceCorrutinas.launch { estadoSnackbar.showSnackbar(mensajeValidacionFallida) }
                        } else {
                            viewModel.guardarOActualizarTratamiento(
                                id = idRegistro,
                                nombreMedicamento = textoNombreMedicamento,
                                cantidadUnidades = cantidad,
                                unidadDosis = unidadDosisSeleccionada,
                                descripcionPeriodicidad = textoFrecuenciaSeleccionada,
                                viaAdministracion = viaSeleccionada,
                                horaToma = textoHoraToma,
                            )
                            alVolverAtras()
                        }
                    },
                    modifier = Modifier.weight(if (idRegistro > 0) 1.5f else 1f),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary,
                    ),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
                ) {
                    Text(
                        text = stringResource(R.string.action_save),
                        style = MaterialTheme.typography.labelLarge,
                    )
                }
            }
        }
    }
    // se muestra confimación en caso de que se persione el botón eliminar sin querer
    if (mostrarConfirmacionEliminar) {
        AlertDialog(
            onDismissRequest = { mostrarConfirmacionEliminar = false },
            title = { Text(stringResource(R.string.delete_confirm_title)) },
            text = { Text(stringResource(R.string.delete_confirm_message)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        registroOriginal?.let { viewModel.eliminarTratamiento(it) }
                        mostrarConfirmacionEliminar = false
                        alVolverAtras()
                    }
                ) {
                    Text(stringResource(R.string.delete_confirm_ok), color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarConfirmacionEliminar = false }) {
                    Text(stringResource(R.string.delete_confirm_cancel))
                }
            }
        )
    }
}

private fun ViaAdministracionMedicamento.idTextoSegmento(): Int = when (this) {
    ViaAdministracionMedicamento.TOPICO -> R.string.segment_via_topico
    ViaAdministracionMedicamento.ORAL -> R.string.segment_via_oral
    ViaAdministracionMedicamento.INHALADO -> R.string.segment_via_inhalado
}

private fun UnidadDosis.idTextoSegmento(): Int = when (this) {
    UnidadDosis.MG -> R.string.segment_unit_mg
    UnidadDosis.PASTILLAS -> R.string.segment_unit_pastillas
    UnidadDosis.ML -> R.string.segment_unit_ml
}
