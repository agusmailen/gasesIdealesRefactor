package com.agusmarrapodi.myapplication.ui.viewModel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.agusmarrapodi.myapplication.data.repository.CalculosRepository
import com.agusmarrapodi.myapplication.domain.GasesUiState
import com.agusmarrapodi.myapplication.utils.formato


class GasesViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = CalculosRepository(application)

    // Única fuente de verdad para la UI
    var uiState by mutableStateOf(GasesUiState())
        private set

    init {
        cargarHistorial()
    }

    fun onPresionChange(nuevoValor: String) {
        uiState = uiState.copy(presionTexto = nuevoValor)
    }

    fun onVolumenChange(nuevoValor: String) {
        uiState = uiState.copy(volumenTexto = nuevoValor)
    }

    fun calcularTemperatura(onSuccess: () -> Unit) {
        val p = uiState.presionTexto.replace(',', '.').toDoubleOrNull()
        val v = uiState.volumenTexto.replace(',', '.').toDoubleOrNull()

        when {
            p == null || v == null -> {
                uiState = uiState.copy(mensajeError = "Ingresá datos válidos")
            }
            p <= 0 || v <= 0 -> {
                uiState = uiState.copy(mensajeError = "La presion y el volumen deben ser mayores que cero")
            }
            else -> {
                val n = 1.0
                val r = 0.082
                val t = (p * v) / (n * r)

                // Actualizamos todo el estado de una sola vez
                uiState = uiState.copy(
                    mensajeError = "",
                    presionResultado = p,
                    volumenResultado = v,
                    temperaturaResultado = t
                )

                guardarCalculoActual(p, v, t)
                cargarHistorial()
                onSuccess()
            }
        }
    }

    private fun guardarCalculoActual(p: Double, v: Double, t: Double) {
        val registro = "P=${p.formato(2)} | V=${v.formato(2)} | T=${t.formato(2)} K"
        repository.agregarRegistro(registro)
    }

    fun cargarHistorial() {
        val nuevoHistorial = repository.obtenerHistorial()
        uiState = uiState.copy(historial = nuevoHistorial)
    }
}
