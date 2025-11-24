package com.example.mipresentacionapp


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PresentacionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_presentacion)

        findViewById<Button>(R.id.btnVolver).setOnClickListener {
            finish()  //  Cierra esta Activity y vuelve a la anterior
        }


        findViewById<Button>(R.id.btnIrFormulario).setOnClickListener {
            val intent = Intent(this, FormularioActivity::class.java).apply {
                putExtra("EXTRA_ASUNTO_SUGERIDO", "Solicitud de tropas de la Guardia Imperial(Form 38-B)")
                putExtra("EXTRA_EMAIL_SUGERIDO", "AdeptusAdministratum@Terra.com")
                putExtra(
                    "EXTRA_MENSAJE_SUGERIDO",
                    "Por la presente solicito la revisión del expediente 7213684 para la petición de tropas. Gracias."
                )
            }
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
