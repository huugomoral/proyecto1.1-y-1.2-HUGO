package com.example.gestionfutbol.fragmentos

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gestionfutbol.controlador.ControladorJugadores
import com.example.gestionfutbol.databinding.FragmentJugadoresBinding

class JugadoresFragment : Fragment() {

    lateinit var controlador: ControladorJugadores
    lateinit var binding: FragmentJugadoresBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = FragmentJugadoresBinding.inflate(
            inflater, container, false
        )

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        iniciar()
    }

    private fun iniciar() {

        iniciarRecyclerView()

        controlador = ControladorJugadores(this)

        controlador.asignarAdaptador()
    }

    private fun iniciarRecyclerView() {

        binding.rvJugadores.layoutManager =
            LinearLayoutManager(requireContext())
    }
}