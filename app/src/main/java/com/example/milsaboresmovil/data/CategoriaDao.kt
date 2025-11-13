package com.example.milsaboresmovil.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.milsaboresmovil.model.Categoria

@Dao
interface CategoriaDao {
    @Insert
    suspend fun insertar(categoria: Categoria)

    @Update
    suspend fun actualizar(categoria: Categoria)

    @Delete
    suspend fun eliminar(categoria: Categoria)

    @Query("SELECT * FROM categoria")
    suspend fun obtenerTodas(): List<Categoria>

    @Query("SELECT * FROM categoria WHERE id = :id")
    suspend fun obtenerPorId(id: String): Categoria?
}

