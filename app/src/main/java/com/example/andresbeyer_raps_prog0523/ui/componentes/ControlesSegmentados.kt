package com.example.andresbeyer_raps_prog0523.ui.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

// componente utilizado para seleccion de un elemento en una lista, utilizado en "Topico/oral/inhalado", "mg, pastillas, ml" y "c/8hrs, c/12hs,c/24hrs"
@Composable
fun <T> GrupoSegmentado(
    opciones: List<T>,
    seleccion: T,
    etiqueta: (T) -> String,
    alElegir: (T) -> Unit,
    modifier: Modifier = Modifier,
) {
    val formaGrupo = RoundedCornerShape(14.dp)
    val formaPildora = RoundedCornerShape(10.dp)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(formaGrupo)
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        opciones.forEach { opcion ->
            val seleccionada = opcion == seleccion
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(formaPildora)
                    .background(
                        if (seleccionada) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant
                        },
                    )
                    .clickable { alElegir(opcion) }
                    .padding(vertical = 10.dp, horizontal = 4.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = etiqueta(opcion),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = if (seleccionada) FontWeight.SemiBold else FontWeight.Medium,
                    color = if (seleccionada) {
                        MaterialTheme.colorScheme.onPrimary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                )
            }
        }
    }
}
