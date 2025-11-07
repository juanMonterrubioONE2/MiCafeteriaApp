package com.example.micafeteriaapp.view

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.micafeteriaapp.R
import com.example.micafeteriaapp.contract.ContractCafe
import com.example.micafeteriaapp.model.VariedadCafe
import com.example.micafeteriaapp.presenter.PresenterCafe

class DetailActivity : AppCompatActivity(), ContractCafe.DetailView {

    private lateinit var presenter: PresenterCafe
    private lateinit var tvNombre: TextView
    private lateinit var tvDescripcion: TextView
    private lateinit var tvPrecio: TextView
    private lateinit var tvStock: TextView
    private lateinit var tvTotal: TextView
    private lateinit var tvError: TextView
    private lateinit var etCantidad: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        tvNombre = findViewById(R.id.tvNombre)
        tvDescripcion = findViewById(R.id.tvDescripcion)
        tvPrecio = findViewById(R.id.tvPrecio)
        tvStock = findViewById(R.id.tvStock)
        tvTotal = findViewById(R.id.tvTotal)
        tvError = findViewById(R.id.tvError)
        etCantidad = findViewById(R.id.etCantidad)

        presenter = PresenterCafe(detailView = this)

        val idCafe = intent.getIntExtra("id_cafe", -1)
        presenter.cargarCafe(idCafe)

        etCantidad.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val cantidad = s.toString().toIntOrNull() ?: 0
                presenter.actualizarCantidad(cantidad)
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    override fun mostrarDetallesCafe(cafe: VariedadCafe) {
        tvNombre.text = cafe.nombre
        tvDescripcion.text = cafe.descripcion
        tvPrecio.text = "Precio: $${cafe.precio}"
        tvStock.text = "Stock disponible: ${cafe.stock}"
    }

    override fun mostrarTotal(total: String) {
        tvTotal.text = "Total a pagar: $total"
    }

    override fun mostrarError(mensaje: String) {
        tvError.text = mensaje
        tvError.visibility = TextView.VISIBLE
    }

    override fun ocultarError() {
        tvError.visibility = TextView.GONE
    }
}
