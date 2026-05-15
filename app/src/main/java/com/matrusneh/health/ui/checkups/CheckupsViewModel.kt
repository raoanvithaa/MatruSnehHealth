package com.matrusneh.health.ui.checkups

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.matrusneh.health.AppGraph
import com.matrusneh.health.data.local.entity.CheckupEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CheckupsViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = AppGraph.checkupRepository(app)

    val checkups: StateFlow<List<CheckupEntity>> =
        repo.observeAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addCheckup(title: String, scheduledAtEpochMs: Long) {
        if (title.trim().isBlank()) return
        viewModelScope.launch {
            repo.addCheckup(title, scheduledAtEpochMs)
        }
    }
}

