package com.jeremypedraza.tallerui

import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.jeremypedraza.tallerui.data.UsuarioDao

class RegisterActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var etPasswordConfirm: EditText
    private lateinit var btnRegister: Button
    private lateinit var tvGoToLogin: TextView

    private lateinit var usuarioDao: UsuarioDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        usuarioDao = UsuarioDao(this)
        bindViews()
        setupListeners()
    }

    private fun bindViews() {
        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        etPasswordConfirm = findViewById(R.id.etPasswordConfirm)
        btnRegister = findViewById(R.id.btnRegister)
        tvGoToLogin = findViewById(R.id.tvGoToLogin)
    }

    private fun setupListeners() {
        btnRegister.setOnClickListener { attemptRegister() }
        tvGoToLogin.setOnClickListener { finish() }
    }

    private fun attemptRegister() {
        val name = etName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString()
        val passwordConfirm = etPasswordConfirm.text.toString()

        if (name.isEmpty() || email.isEmpty() ||
            password.isEmpty() || passwordConfirm.isEmpty()) {
            toast(getString(R.string.msg_empty_fields))
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            toast(getString(R.string.msg_invalid_email))
            return
        }
        if (password.length < 6) {
            toast(getString(R.string.msg_password_short))
            return
        }
        if (password != passwordConfirm) {
            toast(getString(R.string.msg_password_mismatch))
            return
        }

        // Evita correos duplicados antes de insertar en la base de datos.
        if (usuarioDao.existeEmail(email)) {
            toast(getString(R.string.msg_email_exists))
            return
        }

        // Inserta (persiste) el nuevo usuario en la tabla `usuarios` de SQLite.
        val id = usuarioDao.registrar(name, email, password)
        if (id == -1L) {
            toast(getString(R.string.msg_register_error))
            return
        }

        toast(getString(R.string.msg_register_success))
        finish()
    }

    private fun toast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}
