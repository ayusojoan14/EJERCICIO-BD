package com.example.joan_ayuso_examen_1

import android.app.Application
import com.example.joan_ayuso_examen_1.datos.ContenedorApp
import com.example.joan_ayuso_examen_1.datos.ProductoContenedorApp

class InventarioAplicacion : Application(){
    lateinit var contenedor: ContenedorApp
    override fun onCreate() {
        super.onCreate()
        contenedor = ProductoContenedorApp(this)
    }
}