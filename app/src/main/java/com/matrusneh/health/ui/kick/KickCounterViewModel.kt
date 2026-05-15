package com.matrusneh.health.ui.kick

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.matrusneh.health.AppGraph
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class KickCounterUiState(
    val totalKicks: Int = 0,
    val message: KickMessage? = null,
)

enum class KickMessage {
    LOGGED,
    DEBOUNCED,
}

class KickCounterViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = AppGraph.healthLogRepository(app)

    private val _uiState = MutableStateFlow(KickCounterUiState())
    val uiState: StateFlow<KickCounterUiState> = _uiState.asStateFlow()

    private var lastLogEpochMs: Long = 0L
    private val debounceWindowMs = 1500L

    init {
        viewModelScope.launch {
            repo.observeKickCount().collect { count ->
                _uiState.update { it.copy(totalKicks = count) }
            }
        }
    }

    fun onKickTap(nowEpochMs: Long = System.currentTimeMillis()) {
        if (nowEpochMs - lastLogEpochMs < debounceWindowMs) {
            _uiState.update { it.copy(message = KickMessage.DEBOUNCED) }
            return
        }
        lastLogEpochMs = nowEpochMs
        viewModelScope.launch {
            repo.logKick(nowEpochMs)
            _uiState.update { it.copy(message = KickMessage.LOGGED) }
        }
    }

    fun clearMessage() {
        _uiState.update { it.copy(message = null) }
    }
}

