package com.example.milsaboresmovil.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.milsaboresmovil.data.MilSaboresDatabase

class LoginViewModel(application: Application) : AndroidViewModel(application) {
    private val database = MilSaboresDatabase.getDatabase(application)
    private val usuarioDao = database.usuarioDao()

    suspend fun login(correo: String, contrasena: String): Boolean {
        val usuarioEncontrado = usuarioDao.login(correo, contrasena)
        return usuarioEncontrado != null
    }
}

