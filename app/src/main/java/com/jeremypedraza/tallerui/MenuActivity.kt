package com.jeremypedraza.tallerui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.jeremypedraza.tallerui.data.Contacto
import com.jeremypedraza.tallerui.data.ContactoDao

/**
 * Menú de usuario (tercera Activity). Es el centro de la aplicación tras el
 * inicio de sesión: muestra el listado de contactos (READ) y permite agregar,
 * editar y eliminar, cubriendo el CRUD completo sobre SQLite. También permite
 * cerrar sesión y regresar al Login.
 */
class MenuActivity : AppCompatActivity() {

    private lateinit var contactoDao: ContactoDao
    private lateinit var tvWelcome: TextView
    private lateinit var tvEmpty: TextView
    private lateinit var listView: ListView
    private lateinit var adapter: ContactoAdapter

    private val contactos = mutableListOf<Contacto>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        contactoDao = ContactoDao(this)
        bindViews()

        val nombre = intent.getStringExtra(EXTRA_NOMBRE) ?: getString(R.string.menu_default_user)
        tvWelcome.text = getString(R.string.menu_welcome, nombre)

        adapter = ContactoAdapter(
            context = this,
            items = contactos,
            onEditar = { abrirFormulario(it.id) },
            onEliminar = { confirmarEliminar(it) }
        )
        listView.adapter = adapter

        findViewById<Button>(R.id.btnAgregar).setOnClickListener { abrirFormulario(0) }
        findViewById<Button>(R.id.btnLogout).setOnClickListener { cerrarSesion() }
    }

    /** Se recarga cada vez que se vuelve al menú (p. ej. tras crear/editar). */
    override fun onResume() {
        super.onResume()
        cargarContactos()
    }

    private fun bindViews() {
        tvWelcome = findViewById(R.id.tvWelcome)
        tvEmpty = findViewById(R.id.tvEmpty)
        listView = findViewById(R.id.listContactos)
    }

    private fun cargarContactos() {
        contactos.clear()
        contactos.addAll(contactoDao.obtenerTodos())
        adapter.notifyDataSetChanged()
        tvEmpty.visibility = if (contactos.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun abrirFormulario(id: Long) {
        val intent = Intent(this, ContactoFormActivity::class.java)
        if (id > 0) intent.putExtra(ContactoFormActivity.EXTRA_ID, id)
        startActivity(intent)
    }

    private fun confirmarEliminar(contacto: Contacto) {
        AlertDialog.Builder(this)
            .setTitle(R.string.menu_delete_title)
            .setMessage(getString(R.string.menu_delete_message, contacto.nombre))
            .setPositiveButton(R.string.action_delete) { _, _ ->
                contactoDao.eliminar(contacto.id)
                cargarContactos()
                toast(getString(R.string.msg_contact_deleted))
            }
            .setNegativeButton(R.string.action_cancel, null)
            .show()
    }

    private fun cerrarSesion() {
        val intent = Intent(this, LoginActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
        finish()
    }

    private fun toast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }

    companion object {
        const val EXTRA_NOMBRE = "extra_nombre"
        const val EXTRA_EMAIL = "extra_email"
    }
}
