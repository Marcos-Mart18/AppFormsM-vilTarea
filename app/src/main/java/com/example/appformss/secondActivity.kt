package com.example.appformss

import android.os.Bundle
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.google.android.material.checkbox.MaterialCheckBox
import com.google.android.material.textfield.TextInputEditText

class secondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)
        val txtNombre = findViewById<TextInputEditText>(R.id.txtProductoNombre)
        val txtPrecio = findViewById<TextInputEditText>(R.id.txtPrecio)
        val spinner = findViewById<Spinner>(R.id.spinner)
        val chkDisponible = findViewById<MaterialCheckBox>(R.id.chkDisponible)
        val btnRegistrar = findViewById<MaterialButton>(R.id.btnRegistrar)

        btnRegistrar.setOnClickListener {
            val nombre = txtNombre.text.toString().trim()
            val precio = txtPrecio.text.toString().trim()
            val categoria = spinner.selectedItem.toString()
            val disponible = chkDisponible.isChecked

            when {
                nombre.isEmpty() -> {
                    txtNombre.error = "Ingrese un nombre"
                }
                precio.isEmpty() -> {
                    txtPrecio.error = "Ingrese un precio"
                }
                categoria == "-- Selecciona una categoría --" -> {
                    Toast.makeText(this, "Seleccione una categoría válida", Toast.LENGTH_SHORT).show()
                }
                else -> {
                    val mensaje = "Producto: $nombre\nPrecio: $precio\nCategoría: $categoria\nDisponible: $disponible"
                    Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}