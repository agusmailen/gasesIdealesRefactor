package com.agusmarrapodi.myapplication.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.agusmarrapodi.myapplication.domain.GasesUiState
import com.agusmarrapodi.myapplication.utils.formato

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaResultado(
    state: GasesUiState,
    onClick: () -> Unit
) {
    Scaffold(
        topBar = {
            AppBarResultado()
        }
    ) { paddingInterno ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterno)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CardCalculoActual(
                presion = state.presionResultado,
                volumen = state.volumenResultado,
                temperatura = state.temperaturaResultado
            )

            CardHistorial(historial = state.historial)

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Volver")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppBarResultado() {
    TopAppBar(
        title = {
            Text(
                text = "Resultado",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.SemiBold
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    )
}

@Composable
private fun CardCalculoActual(
    presion: Double,
    volumen: Double,
    temperatura: Double
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Cálculo actual",
                style = MaterialTheme.typography.titleLarge
            )

            Text("Presión: ${presion.formato(2)}")
            Text("Volumen: ${volumen.formato(2)}")
            Text("Temperatura: ${temperatura.formato(2)} K")
        }
    }
}

@Composable
private fun CardHistorial(historial: List<String>) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Últimos 5 cálculos",
                style = MaterialTheme.typography.titleLarge
            )

            if (historial.isEmpty()) {
                Text("No hay cálculos guardados")
            } else {
                historial.forEachIndexed { index, item ->
                    Text("${index + 1}. $item")
                }
            }
        }
    }
}
