package cl.axhenrod.ahenriquezeva1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private val valorpastel = 12000
    private val valorcazuela = 10000
    private val valorpropina = 0.10
    private var incluirPropina = false



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        @Suppress("DEPRECATION")
        fun formatCLP(amount: Int): String {
            val chileLocale = Locale("es", "CL")
            val formatter = NumberFormat.getCurrencyInstance(chileLocale)
            return formatter.format(amount)
        }
        val preciopastel: TextView = findViewById(R.id.tvPreciopastel)
        val preciocazuela: TextView = findViewById(R.id.tvPreciocazuela)
        val propina: Switch = findViewById(R.id.sPropina)

        preciopastel.text = formatCLP(valorpastel)
        preciocazuela.text = formatCLP(valorcazuela)
        propina.setOnCheckedChangeListener { _, isChecked ->
            incluirPropina = isChecked
        }

    }




}
