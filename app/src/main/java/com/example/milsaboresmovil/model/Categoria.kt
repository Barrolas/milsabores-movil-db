package com.example.milsaboresmovil.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "categoria")
data class Categoria(
    @PrimaryKey
    val id: String, // "tortas-cuadradas", "tortas-circulares", etc.
    val nombre: String,
    val icono: String // "fas fa-square", etc.
)

