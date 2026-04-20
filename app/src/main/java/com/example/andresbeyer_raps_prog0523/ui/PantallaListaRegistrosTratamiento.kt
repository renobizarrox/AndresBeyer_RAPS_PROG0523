package com.example.andresbeyer_raps_prog0523.ui

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.andresbeyer_raps_prog0523.ui.configuracion.BotonConfiguracionIdioma
import java.util.Locale
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.andresbeyer_raps_prog0523.R
import com.example.andresbeyer_raps_prog0523.data.RegistroTratamientoMedicamento
import com.example.andresbeyer_raps_prog0523.data.UnidadDosis
import com.example.andresbeyer_raps_prog0523.data.ViaAdministracionMedicamento
import com.example.andresbeyer_raps_prog0523.ui.theme.FondoTarjetaMedicamento


// Lista: icono a la izquierda, nombre arriba, cantidad y frecuencia
// listado de medicamentos pag 3 punto 2a
// lazycolumn Pag 3 punto 7

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaListaRegistrosTratamiento(
    viewModel: ViewModelRegistrosTratamiento,
    alPulsarAgregarTratamiento: () -> Unit,
    alPulsarEditarTratamiento: (Long) -> Unit,
) {
    val listaRegistros by viewModel.registrosTratamiento.collectAsStateWithLifecycle()
    val descripcionFabAgregar = stringResource(R.string.action_add_treatment)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.screen_list_title),
                        style = MaterialTheme.typography.titleLarge,
                    )
                },
                actions = { BotonConfiguracionIdioma() },
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = alPulsarAgregarTratamiento,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
            ) {
                Text(
                    text = "+",
                    fontSize = 26.sp,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.semantics {
                        contentDescription = descripcionFabAgregar
                    },
                )
            }
        },
    ) { rellenoSuperior ->
        if (listaRegistros.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(rellenoSuperior)
                    .padding(32.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = stringResource(R.string.empty_list_message),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(rellenoSuperior),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                items(
                    items = listaRegistros,
                    key = { registro -> registro.id },
                ) { registro ->
                    TarjetaMedicamentoLista(
                        registro = registro,
                        alPulsarEditar = { alPulsarEditarTratamiento(registro.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun TarjetaMedicamentoLista(
    registro: RegistroTratamientoMedicamento,
    alPulsarEditar: () -> Unit
) {
    val formaTarjeta = RoundedCornerShape(16.dp)
    val etiquetaUnidad = stringResource(registro.unidadDosis.idTextoLista())
    val textoCantidad = stringResource(
        R.string.list_card_cantidad,
        registro.cantidadUnidades,
        etiquetaUnidad,
    )
    val textoFrecuencia = stringResource(
        R.string.list_card_frecuencia,
        registro.descripcionPeriodicidad,
    )
    val colorTitulo = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.92f)
    val colorDetalle = MaterialTheme.colorScheme.onSurfaceVariant

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 3.dp,
                shape = formaTarjeta,
                spotColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f),
            )
            .clickable(onClick = alPulsarEditar),
        shape = formaTarjeta,
        colors = CardDefaults.cardColors(containerColor = FondoTarjetaMedicamento),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Image(
                painter = painterResource(id = registro.viaAdministracion.iconoDrawableSegunVia()),
                contentDescription = stringResource(registro.viaAdministracion.etiquetaTipoEnStrings()),
                modifier = Modifier.size(52.dp),
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = registro.nombreMedicamento.uppercase(Locale.getDefault()),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = colorTitulo,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = textoCantidad,
                    style = MaterialTheme.typography.bodyMedium,
                    color = colorDetalle,
                )
                Text(
                    text = textoFrecuencia,
                    style = MaterialTheme.typography.bodyMedium,
                    color = colorDetalle,
                )
                if (registro.horaToma.isNotBlank()) {
                    Text(
                        text = stringResource(R.string.list_card_horario, registro.horaToma),
                        style = MaterialTheme.typography.bodyMedium,
                        color = colorDetalle,
                    )
                }
                Text(
                    text = stringResource(registro.viaAdministracion.etiquetaTipoEnStrings()),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(top = 2.dp),
                )
            }
        }
    }
}

@DrawableRes
private fun ViaAdministracionMedicamento.iconoDrawableSegunVia(): Int = when (this) {
    ViaAdministracionMedicamento.ORAL -> R.drawable.ic_med_oral
    ViaAdministracionMedicamento.TOPICO -> R.drawable.ic_med_topical
    ViaAdministracionMedicamento.INHALADO -> R.drawable.ic_med_inhaled
}

private fun ViaAdministracionMedicamento.etiquetaTipoEnStrings(): Int = when (this) {
    ViaAdministracionMedicamento.ORAL -> R.string.type_oral
    ViaAdministracionMedicamento.TOPICO -> R.string.type_topical
    ViaAdministracionMedicamento.INHALADO -> R.string.type_inhaled
}

private fun UnidadDosis.idTextoLista(): Int = when (this) {
    UnidadDosis.MG -> R.string.segment_unit_mg
    UnidadDosis.PASTILLAS -> R.string.segment_unit_pastillas
    UnidadDosis.ML -> R.string.segment_unit_ml
}
