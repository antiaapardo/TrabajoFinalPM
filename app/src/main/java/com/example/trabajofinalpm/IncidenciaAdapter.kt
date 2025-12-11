package com.example.trabajofinalpm

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class IncidenciaAdapter(
    private val lista: MutableList<Incidencia>,
    private val onItemClick: (Incidencia, Int) -> Unit
) : RecyclerView.Adapter<IncidenciaAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgTipo: ImageView = itemView.findViewById(R.id.imgTipo)
        val txtDireccion: TextView = itemView.findViewById(R.id.txtDireccion)
        val txtEstado: TextView = itemView.findViewById(R.id.txtEstado)
        val txtTipo: TextView = itemView.findViewById(R.id.txtTipo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item, parent, false)
        return ViewHolder(vista)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val incidencia = lista[position]

        holder.txtDireccion.text = incidencia.direccion
        holder.txtEstado.text = incidencia.estado
        holder.txtTipo.text = incidencia.tipo

        // Cambia color según estado
        when (incidencia.estado) {
            "Pendiente" -> holder.txtEstado.setTextColor(Color.RED)
            "En proceso" -> holder.txtEstado.setTextColor(Color.parseColor("#FFA500"))
            "Resuelta" -> holder.txtEstado.setTextColor(Color.GREEN)
        }

        // Cambia icono según tipo
        when (incidencia.tipo) {
            "Vial" -> holder.imgTipo.setImageResource(R.drawable.vial)
            "Luminoso" -> holder.imgTipo.setImageResource(R.drawable.luz)
            "Basuras" -> holder.imgTipo.setImageResource(R.drawable.basura)
            "Aguas" -> holder.imgTipo.setImageResource(R.drawable.alcantarilla)
            "Otros" -> holder.imgTipo.setImageResource(android.R.drawable.ic_menu_help)
            else -> holder.imgTipo.setImageResource(android.R.drawable.ic_menu_help)
        }

        holder.itemView.setOnClickListener {
            onItemClick(incidencia, position)
        }

        // Efecto de clic
        holder.itemView.setOnLongClickListener {
            true
        }
    }

    override fun getItemCount(): Int = lista.size
}