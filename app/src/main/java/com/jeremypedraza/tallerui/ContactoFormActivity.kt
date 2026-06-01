package com.jeremypedraza.tallerui

import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.jeremypedraza.tallerui.data.Contacto
import com.jeremypedraza.tallerui.data.ContactoDao

/**
 * Formulario para crear (CREATE) o editar (UPDATE) un contacto.
 * Si recibe [EXTRA_ID] mayor que 0 entra en modo edición y precarga los datos;
 * en caso contrario crea un contacto nuevo.
 */
class ContactoFormActivity : AppCompatActivity() {

    private lateinit var contactoDao: ContactoDao
    private lateinit var tvTitle: TextView
    private lateinit var etNombre: EditText
    private lateinit var etTelefono: EditText
    private lateinit var etEmail: EditText
    private lateinit var btnGuardar: Button
    private lateinit var btnCancelar: Button

    private var contactoId: Long = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contacto_form)

        contactoDao = ContactoDao(this)
        bindViews()

        contactoId = intent.getLongExtra(EXTRA_ID, 0L)
        if (contactoId > 0) {
            tvTitle.setText(R.string.contact_form_edit_title)
            precargarContacto()
        } else {
            tvTitle.setText(R.string.contact_form_new_title)
        }

        btnGuardar.setOnClickListener { guardar() }
        btnCancelar.setOnClickListener { finish() }
    }

    private fun bindViews() {
        tvTitle = findViewById(R.id.tvFormTitle)
        etNombre = findViewById(R.id.etNombre)
        etTelefono = findViewById(R.id.etTelefono)
        etEmail = findViewById(R.id.etEmailContacto)
        btnGuardar = findViewById(R.id.btnGuardar)
        btnCancelar = findViewById(R.id.btnCancelar)
    }

    private fun precargarContacto() {
        val contacto = contactoDao.obtenerPorId(contactoId) ?: return
        etNombre.setText(contacto.nombre)
        etTelefono.setText(contacto.telefono)
        etEmail.setText(contacto.email)
    }

    private fun guardar() {
        val nombre = etNombre.text.toString().trim()
        val telefono = etTelefono.text.toString().trim()
        val email = etEmail.text.toString().trim()

        if (nombre.isEmpty() || telefono.isEmpty() || email.isEmpty()) {
            toast(getString(R.string.msg_empty_fields))
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            toast(getString(R.string.msg_invalid_email))
            return
        }

        val contacto = Contacto(
            id = contactoId,
            nombre = nombre,
            telefono = telefono,
            email = email
        )

        if (contactoId > 0) {
            contactoDao.actualizar(contacto)
            toast(getString(R.string.msg_contact_updated))
        } else {
            contactoDao.insertar(contacto)
            toast(getString(R.string.msg_contact_created))
        }
        finish()
    }

    private fun toast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }

    companion object {
        const val EXTRA_ID = "extra_id"
    }
}
