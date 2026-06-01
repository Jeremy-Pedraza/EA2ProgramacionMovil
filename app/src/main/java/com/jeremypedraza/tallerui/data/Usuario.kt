package com.jeremypedraza.tallerui.data

/**
 * Modelo que representa una fila de la tabla `usuarios`.
 * Se utiliza para la autenticación (Login) y el registro de nuevos usuarios.
 */
data class Usuario(
    val id: Long = 0,
    val nombre: String,
    val email: String,
    val password: String
)
