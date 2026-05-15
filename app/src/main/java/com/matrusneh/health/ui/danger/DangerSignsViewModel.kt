package com.matrusneh.health.ui.danger

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.matrusneh.health.AppGraph
import com.matrusneh.health.data.local.entity.EmergencyContactEntity
import kotlinx.coroutines.flow.Flow

class DangerSignsViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = AppGraph.emergencyContactRepository(app)

    val primaryContact: Flow<EmergencyContactEntity?> = repo.observePrimary()
}

