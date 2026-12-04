package com.example.pmdm_practica3_equipoesports.ui

/**
 * Valida los datos del formulario (se usa al AÑADIR y al EDITAR).
 * Devuelve el mensaje de error, o null si todo es correcto.
 */
fun validarJugador(
    nombre: String,
    nickname: String,
    rol: String,
    edad: String,
    nivel: String
): String? {
    if (nombre.isBlank() || nickname.isBlank() || rol.isBlank() ||
        edad.isBlank() || nivel.isBlank()
    ) {
        return "Rellena todos los campos"
    }

    // toIntOrNull(): convierte a Int o devuelve null si no es un entero válido ("abc", "21.5"...)
    val edadNumero = edad.trim().toIntOrNull()
    if (edadNumero == null || edadNumero !in 1..99) {
        return "La edad debe ser un número entero entre 1 y 99"
    }

    val nivelNumero = nivel.trim().toIntOrNull()
    if (nivelNumero == null || nivelNumero !in 0..100) {
        return "El nivel debe ser un número entero entre 0 y 100"
    }

    return null   // sin errores
}
