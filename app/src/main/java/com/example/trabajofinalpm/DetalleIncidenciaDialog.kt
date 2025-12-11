package com.example.trabajofinalpm

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import java.text.SimpleDateFormat
import java.util.*

class DetalleIncidenciaDialog : DialogFragment() {

    private lateinit var incidencia: Incidencia
    private var position: Int = -1

    companion object {
        fun newInstance(incidencia: Incidencia, position: Int): DetalleIncidenciaDialog {
            val dialog = DetalleIncidenciaDialog()
            val args = Bundle()
            args.putSerializable("incidencia", incidencia)
            args.putInt("position", position)
            dialog.arguments = args
            return dialog
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            incidencia = it.getSerializable("incidencia") as Incidencia
            position = it.getInt("position")
        }
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val view = requireActivity().layoutInflater.inflate(R.layout.dialog_detalle_incidencia, null)

        val txtTipo: TextView = view.findViewById(R.id.txtDialogTipo)
        val txtDireccion: TextView = view.findViewById(R.id.txtDialogDireccion)
        val txtEstado: TextView = view.findViewById(R.id.txtDialogEstado)
        val txtDescripcion: TextView = view.findViewById(R.id.txtDialogDescripcion)
        val btnResolver: Button = view.findViewById(R.id.btnMarcarResuelta)
        val btnCerrar: Button = view.findViewById(R.id.btnCerrarDialog)

        txtTipo.text = "Tipo: ${incidencia.tipo}"
        txtDireccion.text = "Dirección: ${incidencia.direccion}"
        txtEstado.text = "Estado: ${incidencia.estado}"
        txtDescripcion.text = "Descripción: ${incidencia.descripcion}"

        btnResolver.setOnClickListener {
            marcarComoResueltaSeguro()
        }

        btnCerrar.setOnClickListener {
            dismiss()
        }

        return AlertDialog.Builder(requireActivity())
            .setView(view)
            .setTitle("Detalles")
            .create()
    }

    private fun marcarComoResueltaSeguro() {
        if (position < 0 || position >= IncidenciaManager.listaIncidencias.size) {
            Toast.makeText(activity, "Error: posición inválida", Toast.LENGTH_SHORT).show()
            dismiss()
            return
        }

        val incidenciaActualizada = Incidencia(
            tipo = incidencia.tipo,
            direccion = incidencia.direccion,
            estado = "Resuelta",
            descripcion = incidencia.descripcion,
            fecha = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                .format(Date())
        )

        IncidenciaManager.listaIncidencias[position] = incidenciaActualizada

        val actividad = activity
        if (actividad is MisIncidencias) {
            actividad.runOnUiThread {
                actividad.adapter.notifyItemChanged(position)
                Toast.makeText(actividad, "✅ Incidencia resuelta", Toast.LENGTH_SHORT).show()
            }
        }

        dismiss()
    }
}