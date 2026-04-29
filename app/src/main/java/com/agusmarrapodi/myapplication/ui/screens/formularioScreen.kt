package com.agusmarrapodi.myapplication.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.agusmarrapodi.myapplication.domain.GasesUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormScreen(
    state: GasesUiState,
    onPresionChange: (String) -> Unit,
    onVolumenChange: (String) -> Unit,
    onClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Ley de los gases ideales",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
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
            Text(
                text = "Ingreso de parámetros",
                style = MaterialTheme.typography.headlineMedium
            )

            Text(
                text = "Usaremos PV = nRT",
                style = MaterialTheme.typography.bodyLarge
            )

            Text(
                text = "Supuestos: n=1 mol, R=0.082 L*atm*mol",
                style = MaterialTheme.typography.bodyMedium
            )

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = state.presionTexto,
                        onValueChange = onPresionChange,
                        label = { Text("Presión (atm)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = state.volumenTexto,
                        onValueChange = onVolumenChange,
                        label = { Text("Volumen (Litros)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Button(
                        onClick,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Calcular")
                    }
                }
            }

            if (state.mensajeError.isNotBlank()) {
                Text(
                    text = state.mensajeError,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}
