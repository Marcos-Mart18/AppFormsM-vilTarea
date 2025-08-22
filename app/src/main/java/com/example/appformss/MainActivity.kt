package com.example.appformss

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.checkbox.MaterialCheckBox
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val txtNombre = findViewById<TextInputEditText>(R.id.txtNombre)
        val txtCorreo = findViewById<TextInputEditText>(R.id.txtCorreo)
        val txtPassword = findViewById<TextInputEditText>(R.id.txtPassword)

        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)
        val radioMasculino = findViewById<RadioButton>(R.id.radioMasculino)
        val radioFemenino = findViewById<RadioButton>(R.id.radioFemenino)

        val chkTerminos = findViewById<MaterialCheckBox>(R.id.chkTerminos)
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)

        btnRegistrar.setOnClickListener {
            val nombre = txtNombre.text.toString().trim()
            val correo = txtCorreo.text.toString().trim()
            val password = txtPassword.text.toString().trim()

            when {
                nombre.isEmpty() -> {
                    txtNombre.error = "Ingresa tu nombre"
                    txtNombre.requestFocus()
                    return@setOnClickListener
                }
                correo.isEmpty() -> {
                    txtCorreo.error = "Ingresa tu correo"
                    txtCorreo.requestFocus()
                    return@setOnClickListener
                }
                !Patterns.EMAIL_ADDRESS.matcher(correo).matches() -> {
                    txtCorreo.error = "Correo inválido"
                    txtCorreo.requestFocus()
                    return@setOnClickListener
                }
                password.isEmpty() -> {
                    txtPassword.error = "Ingresa tu contraseña"
                    txtPassword.requestFocus()
                    return@setOnClickListener
                }
                radioGroup.checkedRadioButtonId == -1 -> {
                    Toast.makeText(this, "Selecciona tu género", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
                !chkTerminos.isChecked -> {
                    Toast.makeText(this, "Debes aceptar los términos", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
            }

            val genero = when {
                radioMasculino.isChecked -> "Masculino"
                radioFemenino.isChecked -> "Femenino"
                else -> "No seleccionado"
            }

            val mensaje = """
                Nombre: $nombre
                Correo: $correo
                Contraseña: $password
                Género: $genero
            """.trimIndent()

            Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
            val intent = Intent(this, secondActivity::class.java)
            startActivity(intent)
        }


    }
}