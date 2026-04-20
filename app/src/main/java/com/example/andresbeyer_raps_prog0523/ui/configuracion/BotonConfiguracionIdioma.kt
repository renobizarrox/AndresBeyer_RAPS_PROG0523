package com.example.andresbeyer_raps_prog0523.ui.configuracion

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.andresbeyer_raps_prog0523.R
import com.example.andresbeyer_raps_prog0523.configuracion.GestorIdioma

private fun Context.buscarActividad(): Activity? {
    var ctx: Context? = this
    while (ctx is ContextWrapper) {
        if (ctx is Activity) return ctx
        ctx = ctx.baseContext
    }
    return null
}

//por defecto es lo que esté seteado en el dispositivo/emulador
@Composable
fun BotonConfiguracionIdioma(modifier: Modifier = Modifier) {
    val contexto = LocalContext.current
    var mostrarDialogo by remember { mutableStateOf(false) }

    IconButton(
        onClick = { mostrarDialogo = true },
        modifier = modifier,
    ) {
        Icon(
            imageVector = Icons.Filled.Settings,
            contentDescription = stringResource(R.string.settings_menu_content_description),
            tint = MaterialTheme.colorScheme.primary,
        )
    }

    if (mostrarDialogo) {
        val codigoActual = GestorIdioma.codigoGuardado(contexto)
        val actividad = contexto.buscarActividad()

        AlertDialog(
            onDismissRequest = { mostrarDialogo = false },
            title = { Text(text = stringResource(R.string.settings_language_title)) },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    FilaEleccionIdioma(
                        etiqueta = stringResource(R.string.lang_system),
                        seleccionado = codigoActual == GestorIdioma.CODIGO_SISTEMA,
                        alElegir = {
                            GestorIdioma.aplicarCodigo(contexto, GestorIdioma.CODIGO_SISTEMA)
                            mostrarDialogo = false
                            actividad?.recreate()
                        },
                    )
                    FilaEleccionIdioma(
                        etiqueta = stringResource(R.string.lang_spanish),
                        seleccionado = codigoActual == GestorIdioma.CODIGO_ESPANOL,
                        alElegir = {
                            GestorIdioma.aplicarCodigo(contexto, GestorIdioma.CODIGO_ESPANOL)
                            mostrarDialogo = false
                            actividad?.recreate()
                        },
                    )
                    FilaEleccionIdioma(
                        etiqueta = stringResource(R.string.lang_english),
                        seleccionado = codigoActual == GestorIdioma.CODIGO_INGLES,
                        alElegir = {
                            GestorIdioma.aplicarCodigo(contexto, GestorIdioma.CODIGO_INGLES)
                            mostrarDialogo = false
                            actividad?.recreate()
                        },
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { mostrarDialogo = false }) {
                    Text(text = stringResource(R.string.settings_close))
                }
            },
        )
    }
}

@Composable
private fun FilaEleccionIdioma(
    etiqueta: String,
    seleccionado: Boolean,
    alElegir: () -> Unit,
) {
    TextButton(
        onClick = alElegir,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            if (seleccionado) {
                Icon(
                    imageVector = Icons.Filled.Check,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                )
            } else {
                Spacer(modifier = Modifier.width(24.dp))
            }
            Text(
                text = etiqueta,
                style = MaterialTheme.typography.bodyLarge,
            )
        }
    }
}
