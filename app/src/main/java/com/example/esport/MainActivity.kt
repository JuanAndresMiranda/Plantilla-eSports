package com.example.esport

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

@Serializable
data object RutaPlantilla : NavKey

@Serializable
data object RutaAlta : NavKey

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { App() }
    }
}

@Composable
fun App(vm: EquipoViewModel = viewModel()) {
    val backStack = rememberNavBackStack(RutaPlantilla)

    NavDisplay(
        backStack = backStack,
        modifier = Modifier.fillMaxSize().background(Fondo),
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<RutaPlantilla> {
                PantallaPlantilla(
                    jugadores = vm.jugadores,
                    onAnadir = { if (backStack.last() != RutaAlta) backStack.add(RutaAlta) },
                    onEditar = vm::editar,
                    onEliminar = vm::eliminar
                )
            }
            entry<RutaAlta> {
                PantallaAlta(
                    onGuardar = { n, nick, r ->
                        // Solo guarda si seguimos en el alta (evita duplicados con doble pulsación)
                        if (backStack.last() == RutaAlta) {
                            vm.anadir(n, nick, r)
                            backStack.removeLastOrNull()
                        }
                    },
                    onCancelar = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}
