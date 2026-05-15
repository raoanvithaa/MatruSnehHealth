package com.matrusneh.health.ui.login

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.matrusneh.health.prefs.UserPrefs
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LoginUiState(
    val name: String = "",
    val phone: String = "",
    val isSubmitting: Boolean = false,
)

class LoginViewModel(app: Application) : AndroidViewModel(app) {
    private val context = app.applicationContext

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun setName(value: String) {
        _uiState.update { it.copy(name = value) }
    }

    fun setPhone(value: String) {
        _uiState.update { it.copy(phone = value) }
    }

    fun submit() {
        val snapshot = _uiState.value
        if (snapshot.name.trim().isBlank() || snapshot.phone.trim().isBlank()) return

        _uiState.update { it.copy(isSubmitting = true) }
        viewModelScope.launch {
            UserPrefs.login(context, snapshot.name, snapshot.phone)
            _uiState.update { it.copy(isSubmitting = false) }
        }
    }
}

