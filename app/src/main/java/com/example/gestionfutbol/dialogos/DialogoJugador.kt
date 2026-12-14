package com.example.gestionfutbol.dialogos

import android.app.Dialog
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import com.example.gestionfutbol.databinding.DialogoJugadorBinding
import com.example.gestionfutbol.modelo.Jugador

class DialogoJugador(
    val jugador: Jugador?,
    val guardar: (Jugador) -> Unit
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {

        val builder = AlertDialog.Builder(requireContext())

        val binding = DialogoJugadorBinding.inflate(layoutInflater)

        builder.setView(binding.root)

        if (jugador == null) {

            builder.setTitle("Añadir jugador")

        } else {

            builder.setTitle("Editar jugador")

            binding.etNombre.setText(jugador.nombre)
            binding.etEquipo.setText(jugador.equipo)
            binding.etDorsal.setText(jugador.dorsal.toString())
            binding.etPosicion.setText(jugador.posicion)
        }

        builder.setPositiveButton("Guardar") { _, _ ->

            val nombre = binding.etNombre.text.toString()
            val equipo = binding.etEquipo.text.toString()
            val dorsal = binding.etDorsal.text.toString()
            val posicion = binding.etPosicion.text.toString()

            if (nombre.isEmpty() || equipo.isEmpty() ||
                dorsal.isEmpty() || posicion.isEmpty()) {

                Toast.makeText(
                    requireContext(),
                    "Debes rellenar todos los campos",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val nuevoJugador = Jugador(
                    nombre,
                    dorsal.toInt(),
                    posicion,
                    equipo
                )

                guardar(nuevoJugador)
            }
        }

        builder.setNegativeButton("Cancelar") { _, _ ->

        }

        return builder.create()
    }
}