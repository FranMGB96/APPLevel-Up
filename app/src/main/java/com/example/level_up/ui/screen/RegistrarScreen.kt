package com.example.level_up.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.level_up.ui.components.AppButton
import com.example.level_up.ui.components.AppTextField
import com.example.level_up.ui.components.Logo
import com.example.level_up.viewmodel.RegistrarViewModel
import kotlinx.coroutines.delay

/**
 * `RegistrarScreen` es la pantalla de UI para el registro de nuevos usuarios.
 */
@Composable
fun RegistrarScreen(
    registrarViewModel: RegistrarViewModel,
    onSuccess: () -> Unit,
    onBack: () -> Unit
) {
    if (registrarViewModel.registroExitoso) {
        LaunchedEffect(Unit) {
            delay(3000)
            onSuccess()
        }
    }

    Box(
        modifier = Modifier.fillMaxSize().background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        if (registrarViewModel.registroExitoso) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Logo()
                Spacer(Modifier.height(32.dp))
                Text(
                    text = "¡Gracias por registrarte, ${registrarViewModel.nombre}!",
                    color = Color(0xFF00FF00),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(16.dp))
                Text(
                    text = "Serás redirigido al catálogo...",
                    color = Color.Gray,
                    fontSize = 16.sp
                )
            }
        } else {
            Column(
                modifier = Modifier.fillMaxWidth().padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Logo()

                Spacer(Modifier.height(32.dp))

                AppTextField(
                    value = registrarViewModel.nombre,
                    onValueChange = { registrarViewModel.onNombreChange(it) },
                    label = "Nombre"
                )
                Spacer(Modifier.height(16.dp))
                AppTextField(
                    value = registrarViewModel.email,
                    onValueChange = { registrarViewModel.onEmailChange(it) },
                    label = "Email"
                )
                Spacer(Modifier.height(16.dp))
                AppTextField(
                    value = registrarViewModel.password,
                    onValueChange = { registrarViewModel.onPasswordChange(it) },
                    label = "Contraseña (mín. 6 caracteres)",
                    isPassword = true
                )
                Spacer(Modifier.height(16.dp))
                AppTextField(
                    value = registrarViewModel.confirmarPassword,
                    onValueChange = { registrarViewModel.onConfirmarPasswordChange(it) },
                    label = "Confirmar Contraseña",
                    isPassword = true
                )

                // Movemos el mensaje de error aquí para que sea más visible.
                registrarViewModel.error?.let {
                    Spacer(Modifier.height(16.dp))
                    Text(it, color = Color.Red)
                }

                Spacer(Modifier.height(24.dp))

                AppButton(
                    text = "REGISTRARSE",
                    onClick = { registrarViewModel.onRegisterClick() }
                )

                TextButton(onClick = onBack) {
                    Text("¿Ya tienes cuenta? Inicia sesión", color = Color(0xFF00FF00))
                }
            }
        }
    }
}
