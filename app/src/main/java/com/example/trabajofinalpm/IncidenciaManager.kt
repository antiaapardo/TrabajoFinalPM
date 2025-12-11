package com.example.trabajofinalpm

import java.text.SimpleDateFormat
import java.util.*

object IncidenciaManager {
    val listaIncidencias = mutableListOf<Incidencia>(
        Incidencia(
            tipo = "Vial",
            direccion = "Calle Mayor 12",
            estado = "Pendiente",
            descripcion = "Bache profundo en la calle"
        ),
        Incidencia(
            tipo = "Luminoso",
            direccion = "Av. Libertad 5",
            estado = "En proceso",
            descripcion = "Farola sin funcionar desde hace 3 días"
        ),
        Incidencia(
            tipo = "Basuras",
            direccion = "Plaza Central 8",
            estado = "Resuelta",
            descripcion = "Contenedor de basura desbordado",
            fecha = "15/12/2024 10:30"
        )
    )

    fun agregarIncidencia(incidencia: Incidencia) {
        listaIncidencias.add(incidencia)
    }

    fun eliminarIncidencia(posicion: Int) {
        if (posicion in listaIncidencias.indices) {
            listaIncidencias.removeAt(posicion)
        }
    }

    fun actualizarIncidencia(posicion: Int, incidencia: Incidencia) {
        if (posicion in listaIncidencias.indices) {
            listaIncidencias[posicion] = incidencia
        }
    }
}