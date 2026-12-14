package com.example.gestionfutbol.adaptadores

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gestionfutbol.databinding.ItemJugadorBinding
import com.example.gestionfutbol.modelo.Jugador

class AdaptadorJugadores(
    val listaJugadores: MutableList<Jugador>,
    val eliminar: (Int) -> Unit,
    val editar: (Int) -> Unit
) : RecyclerView.Adapter<ViewHolderJugador>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolderJugador {

        val layoutInflater = LayoutInflater.from(parent.context)

        val binding = ItemJugadorBinding.inflate(
            layoutInflater, parent, false
        )

        return ViewHolderJugador(
            binding,
            eliminar,
            editar
        )
    }

    override fun onBindViewHolder(
        holder: ViewHolderJugador,
        position: Int
    ) {
        holder.mostrarJugador(listaJugadores.get(position))
    }

    override fun getItemCount(): Int = listaJugadores.size
}