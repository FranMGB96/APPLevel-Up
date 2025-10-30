package com.example.level_up.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.level_up.data.EstadoApp
import com.example.level_up.data.UsuarioDao
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

/**
 * `LoginViewModel` gestiona el estado y la lógica de la `LoginScreen`.
 */
class LoginViewModel(private val usuarioDao: UsuarioDao) : ViewModel() {

    var email by mutableStateOf("")
        private set

    var password by mutableStateOf("")
        private set

    var error by mutableStateOf<String?>(null)
        private set

    private val _loginSuccess = MutableSharedFlow<Unit>()
    val loginSuccess = _loginSuccess.asSharedFlow()

    fun onEmailChange(newEmail: String) {
        email = newEmail
    }

    fun onPasswordChange(newPassword: String) {
        password = newPassword
    }

    fun onLoginClick() {
        viewModelScope.launch {
            val usuarioEncontrado = usuarioDao.getUsuarioPorEmail(email)

            if (usuarioEncontrado != null && usuarioEncontrado.password == password) {
                EstadoApp.usuarioActual.value = usuarioEncontrado
                _loginSuccess.emit(Unit)
                error = null
            } else {
                error = "Credenciales inválidas"
            }
        }
    }
}
