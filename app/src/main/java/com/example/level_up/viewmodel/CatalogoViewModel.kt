package com.example.level_up.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.level_up.data.EstadoApp
import com.example.level_up.data.ProductoDao
import com.example.level_up.model.Articulo
import com.example.level_up.model.Producto
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

/**
 * `CatalogoViewModel` es el cerebro de la pantalla del catálogo.
 */
class CatalogoViewModel(productoDao: ProductoDao) : ViewModel() {

    val productos: StateFlow<List<Producto>> = productoDao.obtenerTodos()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun agregarAlCarrito(producto: Producto) {
        val carrito = EstadoApp.carrito
        val articuloExistente = carrito.find { it.producto.id == producto.id }

        if (articuloExistente != null) {
            val indice = carrito.indexOf(articuloExistente)
            carrito[indice] = articuloExistente.copy(cantidad = articuloExistente.cantidad + 1)
        } else {
            carrito.add(Articulo(producto, 1))
        }
    }
}
