package com.jeremypedraza.tallerui.data

import android.content.ContentValues
import android.content.Context
import android.database.Cursor

/**
 * DAO (Data Access Object) de la tabla `usuarios`.
 * Encapsula las operaciones de autenticación y registro contra la base de datos
 * SQLite, manteniendo las Activities libres de SQL.
 */
class UsuarioDao(context: Context) {

    private val dbHelper = DatabaseHelper(context.applicationContext)

    /**
     * Verifica las credenciales contra la tabla `usuarios`.
     * @return el [Usuario] autenticado o `null` si no coinciden.
     */
    fun autenticar(email: String, password: String): Usuario? {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            DatabaseHelper.TABLE_USUARIOS,
            null,
            "${DatabaseHelper.COL_USUARIO_EMAIL} = ? AND ${DatabaseHelper.COL_USUARIO_PASSWORD} = ?",
            arrayOf(email, password),
            null, null, null
        )
        var usuario: Usuario? = null
        if (cursor.moveToFirst()) {
            usuario = cursor.toUsuario()
        }
        cursor.close()
        return usuario
    }

    /** Indica si ya existe un usuario registrado con ese correo. */
    fun existeEmail(email: String): Boolean {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            DatabaseHelper.TABLE_USUARIOS,
            arrayOf(DatabaseHelper.COL_USUARIO_ID),
            "${DatabaseHelper.COL_USUARIO_EMAIL} = ?",
            arrayOf(email),
            null, null, null
        )
        val existe = cursor.count > 0
        cursor.close()
        return existe
    }

    /**
     * Inserta un usuario nuevo en la tabla `usuarios`.
     * @return el id generado, o -1 si la inserción falla (p. ej. email duplicado).
     */
    fun registrar(nombre: String, email: String, password: String): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.COL_USUARIO_NOMBRE, nombre)
            put(DatabaseHelper.COL_USUARIO_EMAIL, email)
            put(DatabaseHelper.COL_USUARIO_PASSWORD, password)
        }
        return db.insert(DatabaseHelper.TABLE_USUARIOS, null, values)
    }

    private fun Cursor.toUsuario(): Usuario = Usuario(
        id = getLong(getColumnIndexOrThrow(DatabaseHelper.COL_USUARIO_ID)),
        nombre = getString(getColumnIndexOrThrow(DatabaseHelper.COL_USUARIO_NOMBRE)),
        email = getString(getColumnIndexOrThrow(DatabaseHelper.COL_USUARIO_EMAIL)),
        password = getString(getColumnIndexOrThrow(DatabaseHelper.COL_USUARIO_PASSWORD))
    )
}
