package com.example.appformulario

import android.os.Bundle
import android.text.InputFilter
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProductoActivity : AppCompatActivity() {

    private lateinit var etNombreProducto: EditText
    private lateinit var etPrecio: EditText
    private lateinit var spCategoria: Spinner
    private lateinit var cbDisponible: CheckBox
    private lateinit var btnGuardar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_producto)

        etNombreProducto = findViewById(R.id.etNombreProducto)
        etPrecio = findViewById(R.id.etPrecio)
        spCategoria = findViewById(R.id.spCategoria)
        cbDisponible = findViewById(R.id.cbDisponible)
        btnGuardar = findViewById(R.id.btnGuardar)

        // Cargar categorías desde resources
        ArrayAdapter.createFromResource(
            this,
            R.array.categorias_array,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spCategoria.adapter = adapter
        }

        // Bloquear el signo '-' (evita números negativos escritos)
        etPrecio.filters = arrayOf(InputFilter { source, _, _, _, _, _ ->
            if (source != null && source.contains('-')) "" else null
        })

        btnGuardar.setOnClickListener {
            if (validarProducto()) {
                val disponibleTxt = if (cbDisponible.isChecked) "Sí" else "No"
                val mensaje = "Producto guardado:\n" +
                        "Nombre: ${etNombreProducto.text}\n" +
                        "Precio: ${etPrecio.text}\n" +
                        "Categoría: ${spCategoria.selectedItem}\n" +
                        "Disponible: $disponibleTxt"
                Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
                limpiarProducto()
            }
        }
    }

    private fun validarProducto(): Boolean {
        val nombre = etNombreProducto.text.toString().trim()
        val precioStr = etPrecio.text.toString().trim()

        if (nombre.isEmpty()) {
            etNombreProducto.error = "Ingrese el nombre del producto"
            etNombreProducto.requestFocus()
            return false
        }

        if (precioStr.isEmpty()) {
            etPrecio.error = "Ingrese el precio"
            etPrecio.requestFocus()
            return false
        }

        // Validar número y que no sea negativo
        val precio = precioStr.toDoubleOrNull()
        if (precio == null) {
            etPrecio.error = "Precio inválido"
            etPrecio.requestFocus()
            return false
        }
        if (precio < 0) {
            etPrecio.error = "No se permiten negativos"
            etPrecio.requestFocus()
            return false
        }

        return true
    }

    private fun limpiarProducto() {
        etNombreProducto.text.clear()
        etPrecio.text.clear()
        spCategoria.setSelection(0)
        cbDisponible.isChecked = false
    }
}