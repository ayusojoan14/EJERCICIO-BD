package com.example.joan_ayuso_examen_1.modelo

import androidx.room.Entity
import androidx.room.PrimaryKey


//Aqui si el objeto con el que jugamos es distinto lo sustituimos por este

@Entity(tableName = "Productos")  //Aqui ponemos el nombre de la tabla tal y como ese llama en la base de datos
data class Producto (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val precio: Double,
    val cantidad: Int
)