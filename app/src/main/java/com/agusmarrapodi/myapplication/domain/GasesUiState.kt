package com.agusmarrapodi.myapplication.domain


/**
 * Representa el estado completo de la UI en una única clase.
 * Esto asegura que la pantalla siempre vea una "foto" consistente de los datos.
 */
data class GasesUiState(
    val presionTexto: String = "",
    val volumenTexto: String = "",
    val mensajeError: String = "",
    val presionResultado: Double = 0.0,
    val volumenResultado: Double = 0.0,
    val temperaturaResultado: Double = 0.0,
    val historial: List<String> = emptyList()
)