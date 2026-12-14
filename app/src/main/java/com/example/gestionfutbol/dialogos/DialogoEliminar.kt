package com.example.gestionfutbol.dialogos

import android.app.Dialog
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment

class DialogoEliminar(
    val nombre: String,
    val posicion: Int,
    val eliminar: (Int) -> Unit
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {

        val builder = AlertDialog.Builder(requireContext())

        builder.setTitle("Eliminar jugador")

        builder.setMessage("¿Deseas eliminar a $nombre?")

        builder.setPositiveButton("Eliminar") { _, _ ->
            eliminar(posicion)
        }

        builder.setNegativeButton("Cancelar") { _, _ ->

        }

        return builder.create()
    }
}