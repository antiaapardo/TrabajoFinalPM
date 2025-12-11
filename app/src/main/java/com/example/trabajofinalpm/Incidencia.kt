package com.example.trabajofinalpm

import java.io.Serializable
import java.text.SimpleDateFormat
import java.util.*

data class Incidencia(
    val tipo: String,
    val direccion: String,
    val estado: String,
    val descripcion: String = "",
    val fecha: String = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        .format(Date())
): Serializable