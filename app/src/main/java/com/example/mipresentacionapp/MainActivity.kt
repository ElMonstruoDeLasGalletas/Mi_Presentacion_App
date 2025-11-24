package com.example.mipresentacionapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.Button
import android.widget.TextView


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referencia al botón que pusimos en activity_main.xml
        val btnIrPresentacion = findViewById<Button>(R.id.btnIrPresentacion)

        // Al pulsar, vamos a la pantalla de Presentación
        btnIrPresentacion.setOnClickListener {
            val intent = Intent(this, PresentacionActivity::class.java)
            startActivity(intent)
        }

    }
    // muestra una frase aleatoria cada vez que entras o vuelves
    override fun onResume() {
        super.onResume()
        val frases = resources.getStringArray(R.array.mensajes_footer)
        val txtFooter = findViewById<TextView>(R.id.txtFooter)
        txtFooter.text = frases.random()
    }
}


