package com.example.gestionfutbol.adaptadores

import androidx.recyclerview.widget.RecyclerView
import com.example.gestionfutbol.databinding.ItemJugadorBinding
import com.example.gestionfutbol.modelo.Jugador

class ViewHolderJugador(
    val binding: ItemJugadorBinding,
    val eliminar: (Int) -> Unit,
    val editar: (Int) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    fun mostrarJugador(jugador: Jugador) {

        binding.tvNombre.text = jugador.nombre
        binding.tvEquipo.text = jugador.equipo
        binding.tvDorsal.text = "Dorsal: ${jugador.dorsal}"
        binding.tvPosicion.text = jugador.posicion

        iniciarEventos()
    }

    private fun iniciarEventos() {

        binding.btnEditar.setOnClickListener {
            val posicion = bindingAdapterPosition

            if (posicion != RecyclerView.NO_POSITION) {
                editar(posicion)
            }
        }

        binding.btnEliminar.setOnClickListener {
            val posicion = bindingAdapterPosition

            if (posicion != RecyclerView.NO_POSITION) {
                eliminar(posicion)
            }
        }
    }
}