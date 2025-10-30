package com.example.level_up.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usuarios") // Etiqueta para definir la clase como una tabla de la base de datos.
data class Usuario(
    @PrimaryKey // Etiqueta para definir el email como la clave única.
    val email: String,
    val nombre: String,
    val password: String
)
