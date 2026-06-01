package com.jeremypedraza.tallerui.data

/**
 * Modelo que representa una fila de la tabla `contactos`.
 * Es la entidad sobre la que se realiza el CRUD completo de la aplicación.
 */
data class Contacto(
    val id: Long = 0,
    val nombre: String,
    val telefono: String,
    val email: String
)
