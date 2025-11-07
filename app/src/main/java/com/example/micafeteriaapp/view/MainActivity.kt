package com.example.micafeteriaapp.view

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.micafeteriaapp.R
import com.example.micafeteriaapp.contract.ContractCafe
import com.example.micafeteriaapp.presenter.PresenterCafe

class MainActivity : AppCompatActivity(), ContractCafe.MainView {

    private lateinit var presenter: PresenterCafe
    private lateinit var spinner: Spinner
    private lateinit var btnDetalles: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinner = findViewById(R.id.spinnerCafes)
        btnDetalles = findViewById(R.id.btnVerDetalles)

        presenter = PresenterCafe(mainView = this)
        presenter.cargarCafes()

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: android.view.View?, position: Int, id: Long) {
                presenter.onCafeSeleccionado(position)
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        btnDetalles.setOnClickListener { presenter.onVerDetalles() }
    }

    override fun mostrarCafes(nombres: List<String>) {
        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, nombres)
    }

    override fun navegarADetalle(idCafe: Int) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("id_cafe", idCafe)
        startActivity(intent)
    }
}
