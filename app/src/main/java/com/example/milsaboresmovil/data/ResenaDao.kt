package com.example.milsaboresmovil.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.milsaboresmovil.model.Resena

@Dao
interface ResenaDao {
    @Insert
    suspend fun insertar(resena: Resena)

    @Update
    suspend fun actualizar(resena: Resena)

    @Delete
    suspend fun eliminar(resena: Resena)

    @Query("SELECT * FROM resena")
    suspend fun obtenerTodas(): List<Resena>

    @Query("SELECT * FROM resena WHERE id = :id")
    suspend fun obtenerPorId(id: Int): Resena?

    @Query("SELECT * FROM resena WHERE productoId = :productoId")
    suspend fun obtenerPorProducto(productoId: String): List<Resena>
}

