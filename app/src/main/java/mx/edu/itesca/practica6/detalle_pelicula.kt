package mx.edu.itesca.practica6

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class detalle_pelicula : AppCompatActivity() {

    companion object {
        val lista_reservas = ArrayList<Cliente>()
    }

    private lateinit var tv_seats_left: TextView
    private var tituloPelicula: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_pelicula)

        val iv_pelicula_image: ImageView = findViewById(R.id.iv_pelicula_imagen)
        val tv_nombre_pelicula: TextView = findViewById(R.id.tv_nombre_pelicula)
        val tv_pelicula_desc: TextView = findViewById(R.id.tv_pelicula_desc)
        val btn_buy_tickets: Button = findViewById(R.id.buyTickets)
        tv_seats_left = findViewById(R.id.seatLeft)

        val bundle = intent.extras
        if (bundle != null) {
            tituloPelicula = bundle.getString("titulo") ?: ""
            iv_pelicula_image.setImageResource(bundle.getInt("header"))
            tv_nombre_pelicula.text = tituloPelicula
            tv_pelicula_desc.text = bundle.getString("sinopsis")
        }

        btn_buy_tickets.setOnClickListener {
            val intent = Intent(this, SeatSelection::class.java)
            intent.putExtra("name", tituloPelicula)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        actualizarAsientosDisponibles()
    }

    private fun actualizarAsientosDisponibles() {
        val ocupados = lista_reservas.filter { it.nombre == tituloPelicula }.size
        val disponibles = 20 - ocupados
        tv_seats_left.text = "$disponibles seats available"
    }
}