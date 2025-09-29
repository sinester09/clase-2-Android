package org.cibertec.edu.clase2

import java.text.SimpleDateFormat
import java.util.*

data class HistorialItem(
    val textoIngresado: String,
    val tipoOperacion: TipoOperacion,
    val resultado: String,
    val timestamp: Long = System.currentTimeMillis()
) {
    fun getFechaFormateada(): String {
        val formato = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        return formato.format(Date(timestamp))
    }
}

enum class TipoOperacion {
    FACTORIAL,
    PALINDROMO
}