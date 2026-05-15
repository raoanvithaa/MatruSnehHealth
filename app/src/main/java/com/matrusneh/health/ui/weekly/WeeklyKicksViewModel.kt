package com.matrusneh.health.ui.weekly

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.matrusneh.health.AppGraph
import com.matrusneh.health.data.local.model.KickCountByHourRow
import kotlinx.coroutines.flow.Flow

class WeeklyKicksViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = AppGraph.healthLogRepository(app)

    fun observeLast7DaysByHour(nowEpochMs: Long = System.currentTimeMillis()): Flow<List<KickCountByHourRow>> {
        val end = nowEpochMs
        val start = end - 7L * 24L * 60L * 60L * 1000L
        return repo.observeKickCountsByHour(startInclusiveMs = start, endExclusiveMs = end)
    }
}

