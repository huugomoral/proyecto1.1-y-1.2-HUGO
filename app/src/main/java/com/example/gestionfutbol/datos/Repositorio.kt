package com.example.gestionfutbol.datos

import com.example.gestionfutbol.modelo.Equipo
import com.example.gestionfutbol.modelo.Jugador
import com.example.gestionfutbol.R

object Repositorio {

    val listaEquipos = mutableListOf(
        Equipo("Real Madrid", R.drawable.realmadrid),
        Equipo("Barcelona", R.drawable.barcelona),
        Equipo("Atletico de Madrid", R.drawable.atletico),
        Equipo("Betis", R.drawable.betis),
        Equipo("Sevilla", R.drawable.sevilla),
        Equipo("Valencia", R.drawable.valencia)
    )

    val listaJugadores = mutableListOf(
        Jugador("Mbappe", 9, "Delantero", "Real Madrid"),
        Jugador("Vinicius", 7, "Delantero", "Real Madrid"),
        Jugador("Pedri", 8, "Centrocampista", "Barcelona"),
        Jugador("Lamine Yamal", 10, "Delantero", "Barcelona"),
        Jugador("Oblak", 13, "Portero", "Atlético de Madrid"),
        Jugador("Isco", 22, "Centrocampista", "Betis")
    )
}