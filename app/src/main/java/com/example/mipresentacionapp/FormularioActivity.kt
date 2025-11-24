package com.example.mipresentacionapp

import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.content.Intent

class FormularioActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_formulario)

        val edtNombre = findViewById<EditText>(R.id.edtNombre)
        val edtEmail  = findViewById<AutoCompleteTextView>(R.id.edtEmail)
        val edtMsg    = findViewById<EditText>(R.id.edtMensaje)
        val txtConf   = findViewById<TextView>(R.id.txtConfirmacion)

        // Leer datos enviados desde PresentacionActivity
        val asuntoSugerido = intent.getStringExtra("EXTRA_ASUNTO_SUGERIDO")
        val emailSugerido  = intent.getStringExtra("EXTRA_EMAIL_SUGERIDO")
        val msgSugerido    = intent.getStringExtra("EXTRA_MENSAJE_SUGERIDO")

        asuntoSugerido?.let { edtNombre.setText(it) }
        emailSugerido?.let  { edtEmail.setText(it, false) }
        msgSugerido?.let    { edtMsg.setText(it) }

        // Configurar desplegable de emails
        val emails = resources.getStringArray(R.array.destinatarios_emails)
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, emails)
        edtEmail.setAdapter(adapter)
        edtEmail.threshold = 0
        edtEmail.setOnClickListener { edtEmail.showDropDown() }
        edtEmail.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) edtEmail.showDropDown()
        }

        // Botón ENVIAR
        findViewById<Button>(R.id.btnEnviar).setOnClickListener {
            val nombre = edtNombre.text.toString().trim()
            val email  = edtEmail.text.toString().trim()
            val msg    = edtMsg.text.toString().trim()

            if (nombre.isEmpty() || email.isEmpty() || msg.isEmpty()) {
                Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Email no válido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Guarda el correo localmente
            EmailStore.addEmail(
                context = this,
                to = email,
                subject = nombre,
                message = msg
            )

            txtConf.text = "Correo enviado a través de la red psiónica a $email.\nAsunto: $nombre"
            Toast.makeText(this, "Correo guardado", Toast.LENGTH_SHORT).show()

            // Limpia campos
            edtNombre.text.clear()
            edtEmail.setText("")
            edtMsg.text.clear()
        }

        // Botones de navegación
        findViewById<Button>(R.id.btnVolver).setOnClickListener { finish() }

        findViewById<Button>(R.id.btnVerCorreos).setOnClickListener {
            startActivity(Intent(this, CorreosActivity::class.java))
        }
    }

    // Frase aleatoria inferior
    override fun onResume() {
        super.onResume()
        val frases = resources.getStringArray(R.array.mensajes_footer)
        val txtFooter = findViewById<TextView>(R.id.txtFooter)
        txtFooter.text = frases.random()
    }
}
