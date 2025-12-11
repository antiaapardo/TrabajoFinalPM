package com.example.trabajofinalpm

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.snackbar.Snackbar

class MisIncidencias : BaseActivity() {

    private lateinit var recycler: RecyclerView
    lateinit var adapter: IncidenciaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.mis_incidencias)

        setupToolbar("Mis Incidencias")

        recycler = findViewById(R.id.recyclerView)
        recycler.layoutManager = LinearLayoutManager(this)

        adapter = IncidenciaAdapter(IncidenciaManager.listaIncidencias) { incidencia, position ->
            mostrarDialogoDetalles(incidencia, position)
        }
        recycler.adapter = adapter

        val fabNueva = findViewById<FloatingActionButton>(R.id.fabNuevaIncidencia)
        fabNueva.setOnClickListener {
            val intent = Intent(this, NuevaIncidencia::class.java)
            startActivity(intent)
        }

        // Mostrar Snackbar de bienvenida
        Snackbar.make(
            findViewById(R.id.rootLayout),
            "Total: ${IncidenciaManager.listaIncidencias.size} incidencias",
            Snackbar.LENGTH_SHORT
        ).show()
    }

    override fun onResume() {
        super.onResume()
        adapter.notifyDataSetChanged()
    }

    private fun mostrarDialogoDetalles(incidencia: Incidencia, position: Int) {
        val dialog = DetalleIncidenciaDialog.newInstance(incidencia, position)
        dialog.show(supportFragmentManager, "detalle_incidencia")
    }

    fun actualizarLista() {
        adapter.notifyDataSetChanged()
        Toast.makeText(this, "Lista actualizada ✓", Toast.LENGTH_SHORT).show()
    }
}