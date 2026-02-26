package mx.edu.itesca.practica6

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Buscamos el botón por su ID
        val button: Button = findViewById(R.id.botonP)

        // Configuramos la acción al hacer clic
        button.setOnClickListener {
            val intent: Intent = Intent(this, catalogo::class.java)
            startActivity(intent)
        }
    }
}