package com.example.trabajofinalpm

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import com.google.android.material.floatingactionbutton.FloatingActionButton

class DetallesActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalles)

        setupToolbar("Detalles Completos")

        val incidencia = intent.getSerializableExtra("INCIDENCIA") as? Incidencia

        if (incidencia != null) {
            mostrarDetalles(incidencia)
        } else {
            Toast.makeText(this, "No hay datos de incidencia", Toast.LENGTH_SHORT).show()
            finish()
        }

        val btnVolver = findViewById<Button>(R.id.btnVolverDetalles)
        btnVolver.setOnClickListener {
            finish()
        }

        val fabNueva = findViewById<FloatingActionButton>(R.id.fabNuevaIncidencia)
        fabNueva.setOnClickListener {
            val intent = Intent(this, NuevaIncidencia::class.java)
            startActivity(intent)
        }
    }

    private fun mostrarDetalles(incidencia: Incidencia) {
        val txtTipoDetalle: TextView = findViewById(R.id.txtTipoDetalle)
        val txtDireccionDetalle: TextView = findViewById(R.id.txtDireccionDetalle)
        val txtEstadoDetalle: TextView = findViewById(R.id.txtEstadoDetalle)
        val txtDescripcionDetalle: TextView = findViewById(R.id.txtDescripcionDetalle)
        val txtFechaDetalle: TextView = findViewById(R.id.txtFechaDetalle)

        txtTipoDetalle.text = "Tipo: ${incidencia.tipo}"
        txtDireccionDetalle.text = "Dirección: ${incidencia.direccion}"
        txtEstadoDetalle.text = "Estado: ${incidencia.estado}"
        txtDescripcionDetalle.text = "Descripción: ${incidencia.descripcion}"
        txtFechaDetalle.text = "Fecha: ${incidencia.fecha ?: "No especificada"}"

        // Color según estado
        when (incidencia.estado) {
            "Pendiente" -> txtEstadoDetalle.setTextColor(resources.getColor(android.R.color.holo_red_dark))
            "En proceso" -> txtEstadoDetalle.setTextColor(resources.getColor(android.R.color.holo_orange_dark))
            "Resuelta" -> txtEstadoDetalle.setTextColor(resources.getColor(android.R.color.holo_green_dark))
        }
    }
}