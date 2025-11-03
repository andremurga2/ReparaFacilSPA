package com.example.reparafacil.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.reparafacil.data.remote.LoginRequest
import com.example.reparafacil.data.remote.RetrofitClient
import com.example.reparafacil.data.local.SessionManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class LoginUiState {
    object Idle: LoginUiState()
    object Loading: LoginUiState()
    data class Success(val userName: String): LoginUiState()
    data class Error(val message: String): LoginUiState()
}

class LoginViewModel(private val sessionManager: SessionManager): ViewModel() {
    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val uiState: StateFlow<LoginUiState> = _uiState

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _uiState.value = LoginUiState.Error("Email y contraseña requeridos")
            return
        }
        viewModelScope.launch {
            _uiState.value = LoginUiState.Loading
            try {
                val resp = RetrofitClient.apiService.login(LoginRequest(email, password))
                if (resp.isSuccessful) {
                    val body = resp.body()
                    if (body != null) {
                        // TODO: Guardar token en SessionManager
                        sessionManager.saveToken(body.token)
                        _uiState.value = LoginUiState.Success(body.user.name)
                    } else {
                        _uiState.value = LoginUiState.Error("Respuesta vacía del servidor")
                    }
                } else {
                    _uiState.value = LoginUiState.Error("Error: ${resp.code()} - ${resp.message()}")
                }
            } catch (e: Exception) {
                _uiState.value = LoginUiState.Error("Error de red: ${e.localizedMessage}")
            }
        }
    }
}
