package com.jeremypedraza.tallerui.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

/**
 * Gestor de la base de datos SQLite de la aplicación.
 *
 * Hereda de [SQLiteOpenHelper] (librería android.database.sqlite), que es la
 * librería nativa de Android para administrar bases de datos SQLite. Se encarga
 * de crear el archivo de base de datos, definir las tablas y manejar las
 * actualizaciones de versión.
 *
 * Tablas:
 *  - usuarios  : credenciales para el inicio de sesión (Login).
 *  - contactos : entidad sobre la que se aplica el CRUD completo.
 */
class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DB_NAME, null, DB_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(SQL_CREATE_USUARIOS)
        db.execSQL(SQL_CREATE_CONTACTOS)
        seedUsuarioDemo(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_CONTACTOS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USUARIOS")
        onCreate(db)
    }

    /** Inserta un usuario por defecto para poder iniciar sesión la primera vez. */
    private fun seedUsuarioDemo(db: SQLiteDatabase) {
        val values = ContentValues().apply {
            put(COL_USUARIO_NOMBRE, "Administrador")
            put(COL_USUARIO_EMAIL, "admin@iudigital.edu.co")
            put(COL_USUARIO_PASSWORD, "123456")
        }
        db.insert(TABLE_USUARIOS, null, values)
    }

    companion object {
        const val DB_NAME = "appu2.db"
        const val DB_VERSION = 1

        // Tabla usuarios
        const val TABLE_USUARIOS = "usuarios"
        const val COL_USUARIO_ID = "id"
        const val COL_USUARIO_NOMBRE = "nombre"
        const val COL_USUARIO_EMAIL = "email"
        const val COL_USUARIO_PASSWORD = "password"

        // Tabla contactos
        const val TABLE_CONTACTOS = "contactos"
        const val COL_CONTACTO_ID = "id"
        const val COL_CONTACTO_NOMBRE = "nombre"
        const val COL_CONTACTO_TELEFONO = "telefono"
        const val COL_CONTACTO_EMAIL = "email"

        private const val SQL_CREATE_USUARIOS =
            "CREATE TABLE $TABLE_USUARIOS (" +
                "$COL_USUARIO_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COL_USUARIO_NOMBRE TEXT NOT NULL, " +
                "$COL_USUARIO_EMAIL TEXT NOT NULL UNIQUE, " +
                "$COL_USUARIO_PASSWORD TEXT NOT NULL)"

        private const val SQL_CREATE_CONTACTOS =
            "CREATE TABLE $TABLE_CONTACTOS (" +
                "$COL_CONTACTO_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COL_CONTACTO_NOMBRE TEXT NOT NULL, " +
                "$COL_CONTACTO_TELEFONO TEXT NOT NULL, " +
                "$COL_CONTACTO_EMAIL TEXT NOT NULL)"
    }
}
