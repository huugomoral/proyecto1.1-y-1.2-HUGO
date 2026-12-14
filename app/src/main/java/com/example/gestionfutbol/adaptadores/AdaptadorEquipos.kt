package com.example.gestionfutbol.adaptadores

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gestionfutbol.R
import com.example.gestionfutbol.databinding.ItemEquipoBinding
import com.example.gestionfutbol.modelo.Equipo

class AdaptadorEquipos(val listaEquipos: MutableList<Equipo>) :
    RecyclerView.Adapter<AdaptadorEquipos.ViewHolderEquipo>() {

    class ViewHolderEquipo(view: View) : RecyclerView.ViewHolder(view) {

        val binding = ItemEquipoBinding.bind(view)

        fun mostrarEquipo(equipo: Equipo) {
            binding.tvNombreEquipo.text = equipo.nombre
            binding.ivEscudo.setImageResource(equipo.escudo)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolderEquipo {

        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_equipo, parent, false)

        return ViewHolderEquipo(vista)
    }

    override fun onBindViewHolder(holder: ViewHolderEquipo, position: Int) {
        holder.mostrarEquipo(listaEquipos[position])
    }

    override fun getItemCount(): Int {
        return listaEquipos.size
    }
}