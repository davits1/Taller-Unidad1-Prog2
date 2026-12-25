package com.example.restaurant

import com.example.restaurant.modelo.CuentaMesa
import com.example.restaurant.modelo.ItemMenu
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import com.example.restaurant.modelo.ItemMesa
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Recuperación de items para pantalla
        val etCantidadPasteldeChoclo = findViewById<EditText>(R.id.etCantidadPasteldeChoclo)
        val etCantidadCazuela = findViewById<EditText>(R.id.etCantidadCazuela)
        val tvTotalPasteldeChoclo = findViewById<TextView>(R.id.tvTotalPasteldeChoclo)
        val tvTotalCazuela = findViewById<TextView>(R.id.tvTotalCazuela)
        val tvMontoComida = findViewById<TextView>(R.id.tvMontoComida)
        val tvMontoPropina = findViewById<TextView>(R.id.tvMontoPropina)
        val tvMontoTotal = findViewById<TextView>(R.id.tvMontoTotal)
        val swPropina = findViewById<SwitchCompat>(R.id.swPropina)
        // Opciones del menú
        val pastelDeChoclo = com.example.restaurant.modelo.ItemMenu("Pastel de Choclo", "12000")
        val cazuela = com.example.restaurant.modelo.ItemMenu("Cazuela de Vacuno", "10000")
        // CuentaMesa
        val cuentaMesa = com.example.restaurant.modelo.CuentaMesa(1, true)

        // Convertidor a CLP
        val formatoCLP = NumberFormat.getCurrencyInstance(Locale("es", "CL"))

        // Recálculo
        fun actualizarTotales() {
            val cantPastel = etCantidadPasteldeChoclo.text.toString().toIntOrNull() ?: 0
            val cantCazuela = etCantidadCazuela.text.toString().toIntOrNull() ?: 0
            val cuentaMesa = CuentaMesa(1, swPropina.isChecked)

            val itemPastel = ItemMesa(cantPastel, pastelDeChoclo)
            val itemCazuela = ItemMesa(cantCazuela, cazuela)
            cuentaMesa.agregarItem(itemPastel)
            cuentaMesa.agregarItem(itemCazuela)
            tvTotalPasteldeChoclo.text = "${formatoCLP.format(itemPastel.calcularSubtotal())}"
            tvTotalCazuela.text = "${formatoCLP.format(itemCazuela.calcularSubtotal())}"
            tvMontoComida.text = "${formatoCLP.format(cuentaMesa.calcularTotalSinPropina())}"
            tvMontoPropina.text = "${formatoCLP.format(cuentaMesa.calcularPropina())}"
            tvMontoTotal.text = "${formatoCLP.format(cuentaMesa.calcularTotalConPropina())}"
        }

        // Conexión de EditText y swPropina para que llamen a actualizarTotales
        etCantidadPasteldeChoclo.doAfterTextChanged { actualizarTotales() }
        etCantidadCazuela.doAfterTextChanged { actualizarTotales() }
        swPropina.setOnCheckedChangeListener { _, _ -> actualizarTotales() }





        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}