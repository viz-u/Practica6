package mx.edu.itesca.practica6

import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SeatSelection : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seat_selection)

        val title: TextView = findViewById(R.id.titleSeats)
        var movieName = ""

        // 1. Recuperar datos de la película
        val bundle = intent.extras
        if (bundle != null) {
            movieName = bundle.getString("name") ?: ""
            title.text = movieName
        }

        val row1: RadioGroup = findViewById(R.id.row1)
        val row2: RadioGroup = findViewById(R.id.row2)
        val row3: RadioGroup = findViewById(R.id.row3)
        val row4: RadioGroup = findViewById(R.id.row4)
        val groups = listOf(row1, row2, row3, row4)

        // 2. BLOQUEO VISUAL: Cargar asientos ocupados para esta película
        for (reserva in detalle_pelicula.lista_reservas) {
            if (reserva.nombre == movieName) {
                // Buscamos en cada RadioGroup el botón que tenga el Tag correspondiente
                for (group in groups) {
                    for (i in 0 until group.childCount) {
                        val view = group.getChildAt(i)
                        if (view is RadioButton && view.tag == reserva.asiento.toString()) {
                            view.isEnabled = false
                            view.setBackgroundResource(R.drawable.radio_disabled)
                        }
                    }
                }
            }
        }

        // 3. Lógica de selección única entre filas (Tu lógica original)
        row1.setOnCheckedChangeListener { _, checkedId ->
            if (checkedId > -1) {
                row2.clearCheck(); row3.clearCheck(); row4.clearCheck()
            }
        }
        row2.setOnCheckedChangeListener { _, checkedId ->
            if (checkedId > -1) {
                row1.clearCheck(); row3.clearCheck(); row4.clearCheck()
                row2.check(checkedId)
            }
        }
        row3.setOnCheckedChangeListener { _, checkedId ->
            if (checkedId > -1) {
                row2.clearCheck(); row1.clearCheck(); row4.clearCheck()
                row3.check(checkedId)
            }
        }
        row4.setOnCheckedChangeListener { _, checkedId ->
            if (checkedId > -1) {
                row2.clearCheck(); row3.clearCheck(); row1.clearCheck()
                row4.check(checkedId)
            }
        }

        // 4. Botón Confirmar: Guardar selección
        val confirm: Button = findViewById(R.id.confirm)
        confirm.setOnClickListener {
            var selectedRadioButton: RadioButton? = null

            // Buscamos cuál botón está seleccionado en los grupos
            for (group in groups) {
                if (group.checkedRadioButtonId != -1) {
                    selectedRadioButton = findViewById(group.checkedRadioButtonId)
                    break
                }
            }

            if (selectedRadioButton != null) {
                // Obtenemos el número de asiento desde el TAG del XML
                val seatTag = selectedRadioButton.tag.toString().toInt()

                // Guardamos la reserva en la lista global de detalle_pelicula
                val nuevaReserva = Cliente(movieName, "Efectivo", seatTag)
                detalle_pelicula.lista_reservas.add(nuevaReserva)

                Toast.makeText(this, "Enjoy the movie! :D", Toast.LENGTH_LONG).show()
                finish() // Regresar al detalle
            } else {
                Toast.makeText(this, "Please select a seat", Toast.LENGTH_SHORT).show()
            }
        }
    }
}