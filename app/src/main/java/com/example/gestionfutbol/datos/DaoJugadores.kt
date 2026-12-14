package com.example.gestionfutbol.datos

import com.example.gestionfutbol.modelo.Jugador

class DaoJugadores private constructor() : InterfazDao {

    companion object {

        val miDao: DaoJugadores by lazy {
            DaoJugadores()
        }
    }

    override fun obtenerJugadores(): MutableList<Jugador> {
        return Repositorio.listaJugadores
    }
}