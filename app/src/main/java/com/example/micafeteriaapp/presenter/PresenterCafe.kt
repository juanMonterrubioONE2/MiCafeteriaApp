package com.example.micafeteriaapp.presenter

import com.example.micafeteriaapp.contract.ContractCafe
import com.example.micafeteriaapp.model.ModelCafe

class PresenterCafe(private val mainView: ContractCafe.MainView? = null,
                    private val detailView: ContractCafe.DetailView? = null
) : ContractCafe.PresenterMain, ContractCafe.PresenterDetail {

    private val model = ModelCafe()
    private var cafes = listOf<com.example.micafeteriaapp.model.VariedadCafe>()
    private var cafeSeleccionadoId: Int = -1
    private var cafeActual = com.example.micafeteriaapp.model.VariedadCafe(0, "", "", 0.0, 0)

    // --- MÉTODOS PARA MAIN ---
    override fun cargarCafes() {
        cafes = model.obtenerVariedades()
        val nombres = cafes.map { it.nombre }
        mainView?.mostrarCafes(nombres)
    }

    override fun onCafeSeleccionado(posicion: Int) {
        cafeSeleccionadoId = cafes[posicion].id
    }

    override fun onVerDetalles() {
        if (cafeSeleccionadoId != -1)
            mainView?.navegarADetalle(cafeSeleccionadoId)
    }

    // --- MÉTODOS PARA DETAIL ---
    override fun cargarCafe(id: Int) {
        val cafe = model.obtenerCafePorId(id)
        if (cafe != null) {
            cafeActual = cafe
            detailView?.mostrarDetallesCafe(cafe)
        }
    }

    override fun actualizarCantidad(cantidad: Int) {
        if (cantidad > cafeActual.stock) {
            detailView?.mostrarError("Stock insuficiente. Máximo: ${cafeActual.stock}")
            detailView?.mostrarTotal("$0.00")
        } else {
            detailView?.ocultarError()
            val total = cantidad * cafeActual.precio
            detailView?.mostrarTotal("$${"%.2f".format(total)}")
        }
    }
}