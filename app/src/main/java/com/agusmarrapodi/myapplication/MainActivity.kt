package com.agusmarrapodi.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.agusmarrapodi.myapplication.ui.screens.FormScreen
import com.agusmarrapodi.myapplication.ui.screens.PantallaResultado
import com.agusmarrapodi.myapplication.ui.viewModel.GasesViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val navController = rememberNavController()
            // Al instanciar el ViewModel aquí, se comparte entre todas las pantallas del NavHost
            val gasesViewModel: GasesViewModel = viewModel()

            MaterialTheme {
                NavHost(
                    navController = navController,
                    startDestination = "formulario"
                ) {
                    composable("formulario") {
                        FormScreen(
                            state = gasesViewModel.uiState,
                            onPresionChange = { gasesViewModel.onPresionChange(it) },
                            onVolumenChange = { gasesViewModel.onVolumenChange(it) },
                            onClick = {
                                gasesViewModel.calcularTemperatura {
                                    navController.navigate("resultado")
                                }
                            }
                        )
                    }
                    composable("resultado") {
                        PantallaResultado(
                            state = gasesViewModel.uiState,
                            onClick = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
