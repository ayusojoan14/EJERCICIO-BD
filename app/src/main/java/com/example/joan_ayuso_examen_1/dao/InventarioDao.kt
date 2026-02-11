package com.example.joan_ayuso_examen_1.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.joan_ayuso_examen_1.modelo.Producto



//Aqui en los hacemos la funciones que son las consultas a la base de datos


//Asi para implementar estas funciones solo tienes que llamar al DAO y la funcion

@Dao
interface InventarioDao {
    @Query ("SELECT * from Productos WHERE id = :id")
    suspend fun obtenerProducto(id: Int): Producto      //Podriamos poner mas obtenerLOQUESEA haciendo las consultas necesaria a su tabla

    @Query("SELECT * from Productos ORDER BY nombre ASC") //Aqui obtenemos a todos los productos
    suspend fun obtenerTodosProductos(): List<Producto>


    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertarProducto(producto: Producto)   //Aqui especificamos para saber que OBJETO insertamos
                                                       // (si fuesen peliculas lo mismo pero con el modelo peliculas)

    @Update
    suspend fun actualizarProducto(producto: Producto)      //Actualizamos el producto
                                                            // ( y lo mismo si fuesen pelis le pasamos el modelo pelis )


    @Delete
    suspend fun eliminarProducto(producto: Producto)       //Eliminamos el producto


}