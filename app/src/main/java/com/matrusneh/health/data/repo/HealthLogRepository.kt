package com.matrusneh.health.data.repo

import com.matrusneh.health.data.local.dao.HealthLogDao
import com.matrusneh.health.data.local.entity.KickLogEntity
import com.matrusneh.health.data.local.model.KickCountByHourRow
import kotlinx.coroutines.flow.Flow

class HealthLogRepository(
    private val dao: HealthLogDao,
) {
    suspend fun logKick(epochMs: Long): Long = dao.insertKick(KickLogEntity(loggedAtEpochMs = epochMs))

    fun observeKickCount(): Flow<Int> = dao.observeKickCount()

    fun observeKickCountsByHour(startInclusiveMs: Long, endExclusiveMs: Long): Flow<List<KickCountByHourRow>> =
        dao.observeKickCountsByHour(startInclusiveMs, endExclusiveMs)
}

