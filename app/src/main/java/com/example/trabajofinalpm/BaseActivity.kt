package com.example.trabajofinalpm

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

abstract class BaseActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    protected fun setupToolbar(title: String = "") {
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        if (toolbar != null) {
            setSupportActionBar(toolbar)
            supportActionBar?.setDisplayHomeAsUpEnabled(true)
            if (title.isNotEmpty()) {
                supportActionBar?.title = title
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_principal, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_nueva -> {
                val intent = Intent(this, NuevaIncidencia::class.java)
                startActivity(intent)
                true
            }
            R.id.menu_lista -> {
                val intent = Intent(this, MisIncidencias::class.java)
                startActivity(intent)
                true
            }
            R.id.menu_estadisticas -> {

                Toast.makeText(this, "Estadísticas - En desarrollo", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.menu_configuracion -> {

                Toast.makeText(this, "Configuración - En desarrollo", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.menu_acerca_de -> {
                mostrarDialogoAcercaDe()
                true
            }
            android.R.id.home -> {

                onBackPressed()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun mostrarDialogoAcercaDe() {
        AlertDialog.Builder(this)
            .setTitle("Acerca de")
            .setMessage("Aplicación de Gestión de Incidencias\n\n" +
                    "Versión 1.0\n" +
                    "Desarrollado para PMDM\n" +
                    "Proyecto Final - 1ª Evaluación")
            .setPositiveButton("Aceptar", null)
            .show()
    }
}