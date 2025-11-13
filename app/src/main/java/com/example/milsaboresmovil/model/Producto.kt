package com.example.milsaboresmovil.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "producto",
    foreignKeys = [
        ForeignKey(
            entity = Categoria::class,
            parentColumns = ["id"],
            childColumns = ["categoriaId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Producto(
    @PrimaryKey
    val id: String, // "TC001", "TT002", etc.
    val nombre: String,
    val precio: Int,
    val imagen: String?,
    val descripcion: String,
    val descripcionDetallada: String,
    val rating: Double,
    val reviews: Int,
    val porciones: String,
    val calorias: String,
    val ingredientes: String,
    val categoriaId: String // Foreign key a categoría
)

