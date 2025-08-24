package com.example.appformulario

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etCorreo: EditText
    private lateinit var etPassword: EditText
    private lateinit var rgGenero: RadioGroup
    private lateinit var cbTerminos: CheckBox
    private lateinit var btnRegistrar: Button
    private lateinit var btnIrProducto: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        etNombre = findViewById(R.id.etNombre)
        etCorreo = findViewById(R.id.etCorreo)
        etPassword = findViewById(R.id.etPassword)
        rgGenero = findViewById(R.id.rgGenero)
        cbTerminos = findViewById(R.id.cbTerminos)
        btnRegistrar = findViewById(R.id.btnRegistrar)
        btnIrProducto = findViewById(R.id.btnIrProducto)

        btnRegistrar.setOnClickListener {
            if (validarFormularioUsuario()) {
                Toast.makeText(this, "Usuario registrado correctamente", Toast.LENGTH_LONG).show()
                limpiarUsuario()
            }
        }

        btnIrProducto.setOnClickListener {
            startActivity(Intent(this, ProductoActivity::class.java))
        }
    }

    private fun validarFormularioUsuario(): Boolean {
        val nombre = etNombre.text.toString().trim()
        val correo = etCorreo.text.toString().trim()
        val password = etPassword.text.toString()

        if (nombre.isEmpty()) {
            etNombre.error = "Ingrese su nombre"
            etNombre.requestFocus()
            return false
        }

        if (correo.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etCorreo.error = "Correo inválido"
            etCorreo.requestFocus()
            return false
        }

        if (password.length < 6) {
            etPassword.error = "Mínimo 6 caracteres"
            etPassword.requestFocus()
            return false
        }

        if (rgGenero.checkedRadioButtonId == -1) {
            Toast.makeText(this, "Seleccione su género", Toast.LENGTH_SHORT).show()
            return false
        }

        if (!cbTerminos.isChecked) {
            Toast.makeText(this, "Debe aceptar los términos", Toast.LENGTH_SHORT).show()
            return false
        }

        return true
    }

    private fun limpiarUsuario() {
        etNombre.text.clear()
        etCorreo.text.clear()
        etPassword.text.clear()
        rgGenero.clearCheck()
        cbTerminos.isChecked = false
    }
}