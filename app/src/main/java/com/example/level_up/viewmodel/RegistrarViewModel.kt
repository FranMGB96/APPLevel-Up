package com.example.level_up.viewmodel

import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.level_up.data.EstadoApp
import com.example.level_up.data.UsuarioDao
import com.example.level_up.model.Usuario
import kotlinx.coroutines.launch

/**
 * `RegistrarViewModel` gestiona el estado y la lógica de la `RegistrarScreen`.
 */
// El ViewModel ya recibe el DAO que necesita, no tiene que buscarlo.
class RegistrarViewModel(private val usuarioDao: UsuarioDao) : ViewModel() {

    var nombre by mutableStateOf("")
        private set

    var email by mutableStateOf("")
        private set

    var password by mutableStateOf("")
        private set

    var confirmarPassword by mutableStateOf("")
        private set

    var error by mutableStateOf<String?>(null)
        private set

    var registroExitoso by mutableStateOf(false)
        private set

    fun onNombreChange(newName: String) {
        nombre = newName
    }

    fun onEmailChange(newEmail: String) {
        email = newEmail
    }

    fun onPasswordChange(newPassword: String) {
        password = newPassword
    }

    fun onConfirmarPasswordChange(newConfirm: String) {
        confirmarPassword = newConfirm
    }

    fun onRegisterClick() {
        error = null

        if (nombre.isBlank() || email.isBlank() || password.isBlank()) {
            error = "Todos los campos son obligatorios"
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            error = "El formato del correo electrónico no es válido"
            return
        }
        if (password.length < 6) {
            error = "La contraseña debe tener al menos 6 caracteres"
            return
        }
        if (password != confirmarPassword) {
            error = "Las contraseñas no coinciden"
            return
        }

        viewModelScope.launch {
            if (usuarioDao.getUsuarioPorEmail(email) != null) {
                error = "El correo electrónico ya está registrado"
                return@launch
            }

            val newUser = Usuario(email, nombre, password)
            usuarioDao.insertar(newUser)
            EstadoApp.usuarioActual.value = newUser
            
            registroExitoso = true
        }
    }
}
