package com.example.micafeteriaapp.contract
import com.example.micafeteriaapp.model.VariedadCafe
interface ContractCafe {
    interface MainView {
        fun mostrarCafes(nombres: List<String>)
        fun navegarADetalle(idCafe: Int)
    }

    interface DetailView {
        fun mostrarDetallesCafe(cafe: VariedadCafe)
        fun mostrarTotal(total: String)
        fun mostrarError(mensaje: String)
        fun ocultarError()
    }

    interface PresenterMain {
        fun cargarCafes()
        fun onCafeSeleccionado(posicion: Int)
        fun onVerDetalles()
    }

    interface PresenterDetail {
        fun cargarCafe(id: Int)
        fun actualizarCantidad(cantidad: Int)
    }
}