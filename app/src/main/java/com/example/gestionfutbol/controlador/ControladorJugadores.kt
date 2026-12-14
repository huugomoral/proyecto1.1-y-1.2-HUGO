package com.example.gestionfutbol.controlador

import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gestionfutbol.adaptadores.AdaptadorJugadores
import com.example.gestionfutbol.datos.DaoJugadores
import com.example.gestionfutbol.dialogos.DialogoEliminar
import com.example.gestionfutbol.dialogos.DialogoJugador
import com.example.gestionfutbol.fragmentos.JugadoresFragment
import com.example.gestionfutbol.modelo.Jugador

class ControladorJugadores(val fragmento: JugadoresFragment) {

    private val jugadores = DaoJugadores.miDao.obtenerJugadores()

    private lateinit var adaptador: AdaptadorJugadores

    private val layoutManager =
        fragmento.binding.rvJugadores.layoutManager as LinearLayoutManager

    init {
        iniciarEventos()
        actualizarTotal()
    }

    private fun iniciarEventos() {

        fragmento.binding.btnAgregar.setOnClickListener {
            agregarJugador()
        }
    }

    fun asignarAdaptador() {

        adaptador = AdaptadorJugadores(
            jugadores,
            { posicion -> eliminarJugador(posicion) },
            { posicion -> editarJugador(posicion) }
        )

        fragmento.binding.rvJugadores.adapter = adaptador
    }

    private fun actualizarTotal() {

        fragmento.binding.tvTotalJugadores.text =
            "Total de jugadores: ${jugadores.size}"
    }

    private fun agregarJugador() {

        val dialogo = DialogoJugador(null) { jugador ->
            confirmarAlta(jugador)
        }

        dialogo.show(fragmento.parentFragmentManager, "Agregar")
    }

    private fun confirmarAlta(jugador: Jugador) {

        jugadores.add(jugadores.size, jugador)

        adaptador.notifyItemInserted(jugadores.lastIndex)

        layoutManager.scrollToPositionWithOffset(jugadores.lastIndex, 20)

        actualizarTotal()
    }

    private fun editarJugador(posicion: Int) {

        val dialogo = DialogoJugador(jugadores[posicion]) { jugador ->

            confirmarEdicion(jugador, posicion)
        }

        dialogo.show(fragmento.parentFragmentManager, "Editar")
    }

    private fun confirmarEdicion(jugador: Jugador, posicion: Int) {

        jugadores.removeAt(posicion)

        adaptador.notifyItemRemoved(posicion)

        jugadores.add(posicion, jugador)

        adaptador.notifyItemInserted(posicion)

        layoutManager.scrollToPositionWithOffset(posicion, 20)
    }

    private fun eliminarJugador(posicion: Int) {

        val dialogo = DialogoEliminar(
            jugadores[posicion].nombre,
            posicion
        ) { pos ->

            confirmarEliminacion(pos)
        }

        dialogo.show(fragmento.parentFragmentManager, "Eliminar")
    }

    private fun confirmarEliminacion(posicion: Int) {

        jugadores.removeAt(posicion)

        adaptador.notifyItemRemoved(posicion)

        actualizarTotal()
    }
}