package com.example.joan_ayuso_examen_1.datos


import com.example.joan_ayuso_examen_1.dao.InventarioDao
import com.example.joan_ayuso_examen_1.modelo.Producto

interface ProductoRepositorio{      //Aqui hacemos las funciones tipo CRUD
    suspend fun obtenerProducto(id: Int): Producto
    suspend fun obtenerTodosProducto(): List<Producto>
    suspend fun insertarProducto(producto: Producto)
    suspend fun actualizarProducto(producto: Producto)
    suspend fun eliminar(producto: Producto)
}

class ConexionProductoRepositorio(
    private val inventarioDao: InventarioDao
): ProductoRepositorio {
    override suspend fun obtenerProducto(id: Int): Producto = inventarioDao.obtenerProducto(id)
    override suspend fun obtenerTodosProducto(): List<Producto> = inventarioDao.obtenerTodosProductos()
    override suspend fun insertarProducto(producto: Producto) = inventarioDao.insertarProducto(producto)
    override suspend fun actualizarProducto(producto: Producto) = inventarioDao.actualizarProducto(producto)
    override suspend fun eliminar(producto: Producto) =inventarioDao.eliminarProducto(producto)
    }