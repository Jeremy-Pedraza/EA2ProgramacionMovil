package com.jeremypedraza.tallerui.data

import android.content.ContentValues
import android.content.Context
import android.database.Cursor

/**
 * DAO (Data Access Object) de la tabla `contactos`.
 * Implementa el CRUD completo (Create, Read, Update, Delete) sobre SQLite:
 *  - [insertar]      → CREATE
 *  - [obtenerTodos]  → READ (lista)
 *  - [obtenerPorId]  → READ (individual)
 *  - [actualizar]    → UPDATE
 *  - [eliminar]      → DELETE
 */
class ContactoDao(context: Context) {

    private val dbHelper = DatabaseHelper(context.applicationContext)

    /** CREATE: inserta un contacto y devuelve el id generado (-1 si falla). */
    fun insertar(contacto: Contacto): Long {
        val db = dbHelper.writableDatabase
        return db.insert(DatabaseHelper.TABLE_CONTACTOS, null, contacto.toContentValues())
    }

    /** READ: devuelve todos los contactos ordenados por nombre. */
    fun obtenerTodos(): List<Contacto> {
        val lista = mutableListOf<Contacto>()
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            DatabaseHelper.TABLE_CONTACTOS,
            null, null, null, null, null,
            "${DatabaseHelper.COL_CONTACTO_NOMBRE} ASC"
        )
        while (cursor.moveToNext()) {
            lista.add(cursor.toContacto())
        }
        cursor.close()
        return lista
    }

    /** READ: devuelve un contacto por su id, o `null` si no existe. */
    fun obtenerPorId(id: Long): Contacto? {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            DatabaseHelper.TABLE_CONTACTOS,
            null,
            "${DatabaseHelper.COL_CONTACTO_ID} = ?",
            arrayOf(id.toString()),
            null, null, null
        )
        var contacto: Contacto? = null
        if (cursor.moveToFirst()) {
            contacto = cursor.toContacto()
        }
        cursor.close()
        return contacto
    }

    /** UPDATE: actualiza el contacto y devuelve el número de filas afectadas. */
    fun actualizar(contacto: Contacto): Int {
        val db = dbHelper.writableDatabase
        return db.update(
            DatabaseHelper.TABLE_CONTACTOS,
            contacto.toContentValues(),
            "${DatabaseHelper.COL_CONTACTO_ID} = ?",
            arrayOf(contacto.id.toString())
        )
    }

    /** DELETE: elimina el contacto y devuelve el número de filas eliminadas. */
    fun eliminar(id: Long): Int {
        val db = dbHelper.writableDatabase
        return db.delete(
            DatabaseHelper.TABLE_CONTACTOS,
            "${DatabaseHelper.COL_CONTACTO_ID} = ?",
            arrayOf(id.toString())
        )
    }

    private fun Contacto.toContentValues(): ContentValues = ContentValues().apply {
        put(DatabaseHelper.COL_CONTACTO_NOMBRE, nombre)
        put(DatabaseHelper.COL_CONTACTO_TELEFONO, telefono)
        put(DatabaseHelper.COL_CONTACTO_EMAIL, email)
    }

    private fun Cursor.toContacto(): Contacto = Contacto(
        id = getLong(getColumnIndexOrThrow(DatabaseHelper.COL_CONTACTO_ID)),
        nombre = getString(getColumnIndexOrThrow(DatabaseHelper.COL_CONTACTO_NOMBRE)),
        telefono = getString(getColumnIndexOrThrow(DatabaseHelper.COL_CONTACTO_TELEFONO)),
        email = getString(getColumnIndexOrThrow(DatabaseHelper.COL_CONTACTO_EMAIL))
    )
}
