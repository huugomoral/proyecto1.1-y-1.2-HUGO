package com.example.gestionfutbol.datos

import com.example.gestionfutbol.modelo.Jugador

interface InterfazDao {

    fun obtenerJugadores(): MutableList<Jugador>

}