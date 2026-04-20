package com.example.andresbeyer_raps_prog0523.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val EsquemaMedicamentosClaro = lightColorScheme(
    primary = AzulPrimario,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD3E0F5),
    onPrimaryContainer = AzulPrimario,
    secondary = AzulPrimarioClaro,
    onSecondary = Color.White,
    background = FondoPantalla,
    onBackground = Color(0xFF1A1C1E),
    surface = SuperficieTarjeta,
    onSurface = Color(0xFF1A1C1E),
    surfaceVariant = CampoRelleno,
    onSurfaceVariant = TextoSuave,
    outline = Color(0xFFC4CAD4),
)

private val EsquemaMedicamentosOscuro = darkColorScheme(
    primary = Color(0xFF9BB8E8),
    onPrimary = Color(0xFF0D1B2E),
    primaryContainer = AzulPrimario,
    onPrimaryContainer = Color(0xFFD3E0F5),
    secondary = Color(0xFF7A9BC9),
    onSecondary = Color(0xFF0D1B2E),
    background = Color(0xFF121418),
    onBackground = Color(0xFFE2E4E9),
    surface = Color(0xFF1C1F26),
    onSurface = Color(0xFFE2E4E9),
    surfaceVariant = Color(0xFF2A3039),
    onSurfaceVariant = Color(0xFFB8BEC8),
    outline = Color(0xFF5C6570),
)

@Composable
fun AndresBeyer_RAPS_PROG0523Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> EsquemaMedicamentosOscuro
        else -> EsquemaMedicamentosClaro
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
    )
}
