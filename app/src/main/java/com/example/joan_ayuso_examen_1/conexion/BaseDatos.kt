package com.example.joan_ayuso_examen_1.conexion

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.joan_ayuso_examen_1.dao.InevntarioDao
import com.example.joan_ayuso_examen_1.modelo.Producto


@Database(entities = [Producto::class], version=1, exportSchema = false)
abstract class BaseDatos: RoomDatabase() {
    abstract fun dao(): InevntarioDao

    companion object {
        @Volatile
        private var Instance: BaseDatos? = null         //Aqui donde ponemos BaseDatos es la BaseDatos de conexion

        fun obtenerBaseDatos(context: Context): BaseDatos {         //Esta funcion obtiene base de datos Y LA LLAMAREMOS EN conexion/BaseDatos
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, BaseDatos::class.java, "inventariodb")            //IMPORTANTE CAMBIAR EL NOMBRE DE LA NASE DE DATOS
                    .build()
                    .also { Instance = it }
            }
        }
    }
}