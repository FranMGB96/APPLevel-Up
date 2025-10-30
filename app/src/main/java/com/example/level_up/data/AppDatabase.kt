package com.example.level_up.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.level_up.model.Producto
import com.example.level_up.model.Usuario

/**
 * La clase principal de la base de datos de Room.
 * Define las tablas (entities) y provee acceso a los DAOs.
 */
@Database(entities = [Usuario::class, Producto::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    // Room generará la implementación de estos DAOs.
    abstract fun usuarioDao(): UsuarioDao
    abstract fun productoDao(): ProductoDao
}
