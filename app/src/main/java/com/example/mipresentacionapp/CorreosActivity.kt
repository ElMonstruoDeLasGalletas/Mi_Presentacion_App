package com.example.mipresentacionapp

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CorreosActivity : AppCompatActivity() {

    private lateinit var listCorreos: ListView
    private lateinit var adapter: ArrayAdapter<String>
    private var correos = mutableListOf<EmailStore.Email>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_correo)

        // Referencias
        listCorreos = findViewById(R.id.listCorreos)
        val btnVolver = findViewById<Button>(R.id.btnVolver)

        // Volver a la pantalla anterior
        btnVolver.setOnClickListener { finish() }

        // Borrar un correo con pulsación larga
        listCorreos.setOnItemLongClickListener { _, _, position, _ ->
            val email = correos[position]
            EmailStore.removeEmail(this, email)
            Toast.makeText(this, "Correo eliminado", Toast.LENGTH_SHORT).show()
            actualizarLista()
            true
        }
    }

    override fun onResume() {
        super.onResume()

        // Mensaje aleatorio inferior
        val frases = resources.getStringArray(R.array.mensajes_footer)
        findViewById<TextView>(R.id.txtFooter).text = frases.random()

        // Resumen del último envío si llega por Intent (paso de datos entre Activities)
        intent.getStringExtra("EXTRA_RESUMEN_ENVIO")?.let { resumen ->
            Toast.makeText(this, resumen, Toast.LENGTH_SHORT).show()
            intent.removeExtra("EXTRA_RESUMEN_ENVIO")
        }

        // Cargar/recargar la lista
        actualizarLista()
    }

    // Carga los correos guardados en el ListView
    private fun actualizarLista() {
        correos = EmailStore.getEmails(this).toMutableList()
        val lineas = correos.mapIndexed { i, e ->
            "${i + 1}. Para: ${e.to}\nAsunto: ${e.subject}\n${e.message}"
        }
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, lineas)
        listCorreos.adapter = adapter
    }
}
