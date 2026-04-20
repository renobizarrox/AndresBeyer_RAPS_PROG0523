package com.example.andresbeyer_raps_prog0523

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.andresbeyer_raps_prog0523.ui.FabricaViewModelRegistrosTratamiento
import com.example.andresbeyer_raps_prog0523.ui.ViewModelRegistrosTratamiento
import com.example.andresbeyer_raps_prog0523.ui.navigation.ContenedorNavegacionTratamientos
import com.example.andresbeyer_raps_prog0523.ui.theme.AndresBeyer_RAPS_PROG0523Theme


//crear ViewModel.
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repositorio =
            (application as AplicacionMedicamentos).repositorioRegistrosTratamiento
        val fabricaViewModel = FabricaViewModelRegistrosTratamiento(repositorio)

        setContent {
            AndresBeyer_RAPS_PROG0523Theme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val viewModelTratamientos =
                        viewModel<ViewModelRegistrosTratamiento>(factory = fabricaViewModel)
                    ContenedorNavegacionTratamientos(viewModel = viewModelTratamientos)
                }
            }
        }
    }
}
