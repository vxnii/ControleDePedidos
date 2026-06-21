package com.example.controledepedidos.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.controledepedidos.data.entity.User
import com.example.controledepedidos.data.repository.AppRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

private const val TAG = "LoginViewModel"

class LoginViewModel(private val repository: AppRepository) : ViewModel() {

    private val _loginResult = MutableSharedFlow<Boolean>()
    val loginResult = _loginResult.asSharedFlow()

    private val _error = MutableSharedFlow<String>()
    val error = _error.asSharedFlow()

    init {
        viewModelScope.launch {
            try {
                val count = repository.getUserCount()
                if (count == 0) {
                    repository.insertUser(User(username = "admin", password = "123456"))
                    repository.insertUser(User(username = "user", password = "123"))
                    Log.i(TAG, "Inserted default users: admin and user")
                } else {
                    // Ensure admin exists and has expected password; update if necessary
                    val admin = repository.getUserByUsername("admin")
                    if (admin == null) {
                        repository.insertUser(User(username = "admin", password = "123456"))
                        Log.i(TAG, "Admin user missing - inserted with default password")
                    } else if (admin.password != "123456") {
                        val updated = admin.copy(password = "123456")
                        repository.updateUser(updated)
                        Log.i(TAG, "Admin password updated to default (for testing)")
                    }
                }
            } catch (e: Exception) {
                Log.e(TAG, "Error initializing users: ${e.message}", e)
                _error.emit("Erro interno ao inicializar usuários: ${e.message}")
            }
        }
    }

    fun login(username: String, password: String) {
        viewModelScope.launch {
            try {
                val user = repository.login(username, password)
                if (user != null) {
                    _loginResult.emit(true)
                } else {
                    Log.w(TAG, "Login failed for user=$username")
                    _error.emit("Usuário ou senha inválidos")
                }
            } catch (e: Exception) {
                Log.e(TAG, "Login error: ${e.message}", e)
                _error.emit("Erro ao efetuar login: ${e.message}")
            }
        }
    }
}

class LoginViewModelFactory(private val repository: AppRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return LoginViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
