package com.example.joan_ayuso_examen_1.ViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.room.Insert
import com.example.joan_ayuso_examen_1.datos.ProductoRepositorio
import com.example.joan_ayuso_examen_1.modelo.Producto
import kotlinx.coroutines.launch
import okhttp3.Call

sealed interface UIState{
    data class ObtenerProductoExitoTodos(val productos: List<Producto>) : UIState
    data class ObtenerProductoExito(val producto: Producto) : UIState

    object CrearExito: UIState
    object ActualizarExito: UIState
    object Error: UIState
    object Cargando: UIState
}

class ViewModel (private val productoRepositorio: ProductoRepositorio): ViewModel() {
    var uiState: UIState by mutableStateOf(UIState.Cargando)
        private set

    var productoPulsado: Producto by mutableStateOf(Producto(0, "", 0.0, 0))
        private set

    init {
        ObtenerProductos()
    }

    fun ObtenerProductos() {
        viewModelScope.launch {
            uiState = try {
                val lista = productoRepositorio.obtenerTodosProducto()
                UIState.ObtenerProductoExitoTodos(lista)
            } catch (e: Exception) {
                UIState.Error
            }
        }
    }

    fun ObtenerProducto(id: Int) {
        viewModelScope.launch {
            uiState = try {
                val producto = productoRepositorio.obtenerProducto(id)
                UIState.ObtenerProductoExito(producto)
            } catch (e: Exception) {
                UIState.Error
            }
        }
    }

    fun InsertarProducto(producto: Producto) {
        viewModelScope.launch {
            uiState = try {
                val producto = productoRepositorio.insertarProducto(producto)
                UIState.CrearExito
            } catch (e: Exception) {
                UIState.Error
            }
        }
    }


    fun ActualizarProducto(producto: Producto) {
        viewModelScope.launch {
            uiState = try {
                val producto = productoRepositorio.actualizarProducto(producto)
                UIState.ActualizarExito

            } catch (e: Exception) {
                UIState.Error
            }
        }
    }


    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val aplicacion = (this [APPLICATION_KEY] as InventarioAplicacion)
                val productoRepositorio = aplicacion.contenedor.preductoRepositorio
                ViewModel(productoRepositorio = productoRepositorio)
            }
        }
    }


}


