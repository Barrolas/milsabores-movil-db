package com.example.milsaboresmovil.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.milsaboresmovil.navigation.AppScreens
import com.example.milsaboresmovil.ui.components.BotonLogin
import com.example.milsaboresmovil.ui.components.CampoTexto
import com.example.milsaboresmovil.ui.components.TituloText
import com.example.milsaboresmovil.viewmodel.LoginViewModel
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun LoginScreen(navController: NavController) {
    var correo by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    val viewModel: LoginViewModel = viewModel()
    val coroutineScope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TituloText("Mil Sabores")
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Iniciar Sesión",
                fontSize = 20.sp
            )
            Spacer(modifier = Modifier.height(32.dp))
            CampoTexto(
                valor = correo,
                onValorCambio = { correo = it },
                etiqueta = "Correo electrónico"
            )
            Spacer(modifier = Modifier.height(16.dp))
            CampoTexto(
                valor = contrasena,
                onValorCambio = { contrasena = it },
                etiqueta = "Contraseña",
                visualTransformation = PasswordVisualTransformation()
            )

            if (mensaje.isNotEmpty()) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = mensaje,
                    color = if (mensaje.contains("exitoso")) Color.Green else Color.Red
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
            BotonLogin(
                texto = "Ingresar",
                onClickAccion = {
                    // Validaciones básicas
                    if (correo.isEmpty()) {
                        mensaje = "Por favor ingrese su correo"
                        return@BotonLogin
                    }
                    if (contrasena.isEmpty()) {
                        mensaje = "Por favor ingrese su contraseña"
                        return@BotonLogin
                    }
                    if (!correo.contains("@")) {
                        mensaje = "Correo electrónico inválido"
                        return@BotonLogin
                    }

                    coroutineScope.launch(Dispatchers.IO) {
                        val loginExitoso = viewModel.login(correo, contrasena)

                        withContext(Dispatchers.Main) {
                            if (loginExitoso) {
                                mensaje = "Inicio de sesión exitoso"
                                navController.navigate(AppScreens.Home.route) {
                                    popUpTo(AppScreens.Login.route) { inclusive = true }
                                }
                            } else {
                                mensaje = "Correo o contraseña incorrectos"
                            }
                        }
                    }
                }
            )
        }
    }
}

