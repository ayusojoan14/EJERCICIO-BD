package com.example.joan_ayuso_examen_1.datos

import android.content.Context
import com.example.joan_ayuso_examen_1.conexion.BaseDatos


interface ContenedorApp{
    val productoRepositorio: ProductoRepositorio
}

class ProductoContenedorApp(private val context: Context): ContenedorApp{
    override val productoRepositorio: ProductoRepositorio by Lazy{
        ConexionProductoRepositorio(BaseDatos.obtenerBaseDatos(context).inventarioDao())
    }

}