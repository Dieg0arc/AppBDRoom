package com.example.appbdroom.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "personas")
data class PersonaEntity(
    @PrimaryKey
    val telefono: String,
    val nombre: String,
    val edad: Int,
    val genero: String
)
