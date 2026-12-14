package com.example.gestionfutbol.fragmentos

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gestionfutbol.adaptadores.AdaptadorEquipos
import com.example.gestionfutbol.datos.Repositorio
import com.example.gestionfutbol.databinding.FragmentEquiposBinding

class EquiposFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val binding = FragmentEquiposBinding.inflate(inflater, container, false)

        binding.rvEquipos.layoutManager =
            LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)

        binding.rvEquipos.adapter =
            AdaptadorEquipos(Repositorio.listaEquipos)

        return binding.root
    }
}