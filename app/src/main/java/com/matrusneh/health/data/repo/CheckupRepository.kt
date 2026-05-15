package com.matrusneh.health.data.repo

import com.matrusneh.health.data.local.dao.CheckupDao
import com.matrusneh.health.data.local.entity.CheckupEntity
import kotlinx.coroutines.flow.Flow

class CheckupRepository(
    private val dao: CheckupDao,
) {
    fun observeAll(): Flow<List<CheckupEntity>> = dao.observeAll()

    suspend fun addCheckup(title: String, scheduledAtEpochMs: Long) {
        dao.upsert(
            CheckupEntity(
                title = title.trim(),
                scheduledAtEpochMs = scheduledAtEpochMs,
            ),
        )
    }
}

