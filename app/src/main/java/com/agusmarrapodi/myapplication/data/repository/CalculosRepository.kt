package com.agusmarrapodi.myapplication.data.repository

import android.content.Context
import com.agusmarrapodi.myapplication.data.local.CalculosPreferenceDataSource

/*
* El repositorio ahora no sabe NADA de SharedPreferences.
* Su única responsabilidad es la lógica de negocio de los datos:
* formatear, filtrar y separar los registros.
* Si el día de mañana cambiamos a una Base de Datos, solo tocamos el DataSource.
*/

class CalculosRepository(context: Context) {

    private val dataSource = CalculosPreferenceDataSource(context)

    companion object {
        private const val SEPARADOR = "|*|*|"
    }

    fun agregarRegistro(registro: String) {
        val historialActual = obtenerHistorial().toMutableList()
        historialActual.add(0, registro)

        // Lógica de negocio: solo nos interesan los últimos 5
        val ultimosCinco = historialActual.take(5)

        dataSource.guardarHistorialCrudo(ultimosCinco.joinToString(SEPARADOR))
    }

    fun obtenerHistorial(): List<String> {
        val datosCrudos = dataSource.obtenerHistorialCrudo()

        if (datosCrudos.isBlank()) return emptyList()

        // Lógica de negocio: transformar el string largo en una lista legible
        return datosCrudos.split(SEPARADOR)
    }
}
