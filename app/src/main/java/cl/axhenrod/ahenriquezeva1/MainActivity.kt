package cl.axhenrod.ahenriquezeva1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import android.text.Editable
import android.text.TextWatcher
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import cl.axhenrod.ahenriquezeva1.Modelo.*
class MainActivity : AppCompatActivity() {
    private lateinit var cuentaMesa: CuentaMesa
    private lateinit var pastelChoclo: ItemMenu
    private lateinit var cazuela: ItemMenu
    private lateinit var cantidadChoclo: EditText
    private lateinit var cantidadCazuela: EditText
    private lateinit var pastelPedido: TextView
    private lateinit var cazuelaPedido: TextView
    private lateinit var sinPropina: TextView
    private lateinit var tipSwitch: Switch
    private lateinit var cantidadPropina: TextView
    private lateinit var cantidadTotal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
            iniciandoVistas()
            pastelChoclo = ItemMenu("Pastel de Choclo", "12000")
            cazuela = ItemMenu("Cazuela", "10000")
            cuentaMesa = CuentaMesa()
            cuentaMesa.propina = true
            pastelChoclo.precioformateado()
            cazuela.precioformateado()
            iniciarListeners()
            actualizar()
        }
    private fun iniciandoVistas() {
        cantidadChoclo = findViewById(R.id.etCantplatopastel)
        cantidadCazuela = findViewById(R.id.etCantcazuela)
        pastelPedido = findViewById(R.id.tvtotalpastel)
        cazuelaPedido = findViewById(R.id.tvtotalcazuela)
        sinPropina = findViewById(R.id.tvSubtotal)
        tipSwitch = findViewById(R.id.sPropina)
        cantidadPropina = findViewById(R.id.tvTotalpropina)
        cantidadTotal = findViewById(R.id.tvCantidadtotal)
    }
    private fun iniciarListeners() {
        cantidadChoclo.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val cantidad = s.toString().toIntOrNull() ?: 0
                cuentaMesa.agregarItem(pastelChoclo, cantidad)
                actualizar()
                limpiarOrden()
            }
        })
        cantidadCazuela.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val cantidad = s.toString().toIntOrNull() ?: 0
                cuentaMesa.agregarItem(cazuela, cantidad)
                actualizar()
                limpiarOrden()
            }
        })
        tipSwitch.setOnCheckedChangeListener { _, isChecked ->
            cuentaMesa.propina = isChecked
            actualizar()
        }
    }
    private fun actualizar() {
        val pastelItem = cuentaMesa.hacerPedido("Pastel de Choclo")
        val cazuelaItem = cuentaMesa.hacerPedido("Cazuela")
        pastelPedido.text = pastelItem?.subtotalFormateado() ?: "$0"
        cazuelaPedido.text = cazuelaItem?.subtotalFormateado() ?: "$0"

        val totalSinPropina = cuentaMesa.calcularTotalSinPropina()
        val propina = cuentaMesa.calcularPropina()
        val totalConPropina = cuentaMesa.calcularTotalConPropina()

        sinPropina.text = cuentaMesa.cantidadFormateada(totalSinPropina)
        cantidadPropina.text = cuentaMesa.cantidadFormateada(propina)
        cantidadTotal.text = cuentaMesa.cantidadFormateada(totalConPropina)

        tipSwitch.isChecked = cuentaMesa.propina
    }
    private fun limpiarOrden() {
        val pastelCant = cantidadChoclo.text.toString().toIntOrNull() ?: 0
        val cazuelaCant = cantidadCazuela.text.toString().toIntOrNull() ?: 0
        if (pastelCant == 0 && cazuelaCant == 0 ) {
        cuentaMesa.limpiarOrden()
        cuentaMesa.propina = true
        tipSwitch.isChecked = false
        actualizar()}
    }
}
