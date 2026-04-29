package com.agusmarrapodi.myapplication.utils

import java.util.Locale

/*Moví esto a una util para tener las extenciones centralizadas
 en un mismo archivo
*/

fun Double.formato(decimales: Int): String {
    return "%.${decimales}f".format(Locale.US, this)
}
