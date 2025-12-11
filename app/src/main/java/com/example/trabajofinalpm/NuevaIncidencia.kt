package com.example.trabajofinalpm

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import com.google.android.material.snackbar.Snackbar
import java.text.SimpleDateFormat
import java.util.*

class NuevaIncidencia : BaseActivity() {

    private lateinit var editTextDireccion: EditText
    private lateinit var editTextDescripcion: EditText
    private lateinit var spinner: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.nueva_incidencia)

        setupToolbar("Nueva Incidencia")

        editTextDireccion = findViewById(R.id.editTextDireccion)
        editTextDescripcion = findViewById(R.id.editTextDescripcion)
        spinner = findViewById(R.id.spinner)

        val tipos = listOf("Vial", "Luminoso", "Basuras", "Aguas", "Otros")
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            tipos
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter


        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        btnGuardar.setOnClickListener {
            guardarIncidencia()
        }


        Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show()
    }

    private fun guardarIncidencia() {
        val direccion = editTextDireccion.text.toString().trim()
        val descripcion = editTextDescripcion.text.toString().trim()
        val tipo = spinner.selectedItem.toString()

        if (direccion.isEmpty() || descripcion.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        val nuevaIncidencia = Incidencia(
            tipo = tipo,
            direccion = direccion,
            estado = "Pendiente",
            descripcion = descripcion
        )


        val posicionActual = IncidenciaManager.listaIncidencias.size

        IncidenciaManager.agregarIncidencia(nuevaIncidencia)

        Snackbar.make(
            findViewById(R.id.btnGuardar),
            "✅ Incidencia registrada correctamente",
            Snackbar.LENGTH_LONG
        ).setAction("DESHACER") {
            if (posicionActual < IncidenciaManager.listaIncidencias.size) {
                val incidenciaEnPosicion = IncidenciaManager.listaIncidencias[posicionActual]

                IncidenciaManager.eliminarIncidencia(posicionActual)
                Toast.makeText(this, "❌ Incidencia eliminada", Toast.LENGTH_SHORT).show()

                editTextDireccion.setText(direccion)
                editTextDescripcion.setText(descripcion)

                val adapter = spinner.adapter as ArrayAdapter<String>
                val pos = adapter.getPosition(tipo)
                if (pos >= 0) spinner.setSelection(pos)
            }
        }.show()

        editTextDireccion.text.clear()
        editTextDescripcion.text.clear()
        spinner.setSelection(0)


    }
}