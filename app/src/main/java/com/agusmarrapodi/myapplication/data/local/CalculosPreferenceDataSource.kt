package com.agusmarrapodi.myapplication.data.local

import android.content.Context

class CalculosPreferenceDataSource(context: Context) {

    private val pref = context.getSharedPreferences("historial_gases", Context.MODE_PRIVATE)

    companion object {
        private const val CLAVE_HISTORIAL = "clave_historial"
    }

    fun guardarHistorialCrudo(historial: String) {
        pref.edit()
            .putString(CLAVE_HISTORIAL, historial)
            .apply()
    }

    fun obtenerHistorialCrudo(): String {
        return pref.getString(CLAVE_HISTORIAL, "") ?: ""
    }
}
