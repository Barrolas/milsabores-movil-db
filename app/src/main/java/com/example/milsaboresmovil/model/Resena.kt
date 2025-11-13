package com.example.milsaboresmovil.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "resena",
    foreignKeys = [
        ForeignKey(
            entity = Producto::class,
            parentColumns = ["id"],
            childColumns = ["productoId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Resena(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val productoId: String, // Foreign key a producto
    val autor: String,
    val fecha: String, // "2024-01-15"
    val rating: Int, // 1-5
    val comentario: String
)

