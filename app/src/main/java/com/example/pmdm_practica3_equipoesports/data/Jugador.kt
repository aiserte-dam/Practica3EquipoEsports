package com.example.pmdm_practica3_equipoesports.data

import androidx.annotation.DrawableRes
import androidx.compose.runtime.mutableStateListOf
import com.example.pmdm_practica3_equipoesports.R

/**
 * Modelo de datos de un jugador.
 * imagen es opcional: los jugadores de la plantilla inicial tienen foto;
 * los que se añaden desde el formulario no (se muestra un avatar con la inicial).
 */
data class Jugador(
    val id: Int,
    val nombre: String,
    val nickname: String,
    val rol: String,
    val edad: Int,
    val nivel: Int,
    @DrawableRes val imagen: Int? = null
)

object JugadoresEjemplo {
    // mutableStateListOf: lista observable -> la UI se actualiza al añadir/borrar/editar
    val jugadores = mutableStateListOf(
        Jugador(1, "Alexia Putellas", "La Reina", "Centrocampista", edad = 21, nivel = 87, imagen = R.drawable.foto1),
        Jugador(2, "Aitana Bonmatí", "Aiti", "Centrocampista", edad = 24, nivel = 91, imagen = R.drawable.foto2),
        Jugador(3, "Salma Paralluelo", "La Bala", "Delantera", edad = 20, nivel = 84, imagen = R.drawable.foto3),
        Jugador(4, "Irene Paredes", "El Muro", "Defensa", edad = 23, nivel = 89, imagen = R.drawable.foto4),
        Jugador(5, "Cata Coll", "Cata", "Portera", edad = 22, nivel = 85)   // sin foto -> avatar
    )
}
