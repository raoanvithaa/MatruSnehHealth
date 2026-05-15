package com.matrusneh.health.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.matrusneh.health.data.local.entity.KickLogEntity
import com.matrusneh.health.data.local.model.KickCountByHourRow
import kotlinx.coroutines.flow.Flow

@Dao
interface HealthLogDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertKick(log: KickLogEntity): Long

    @Query("DELETE FROM kick_logs WHERE id = :id")
    suspend fun deleteKickById(id: Long)

    @Query("SELECT * FROM kick_logs ORDER BY logged_at_epoch_ms DESC")
    fun observeAllKicks(): Flow<List<KickLogEntity>>

    @Query(
        """
        SELECT * FROM kick_logs
        WHERE logged_at_epoch_ms >= :startInclusiveMs
          AND logged_at_epoch_ms < :endExclusiveMs
        ORDER BY logged_at_epoch_ms ASC
        """,
    )
    fun observeKicksBetween(
        startInclusiveMs: Long,
        endExclusiveMs: Long,
    ): Flow<List<KickLogEntity>>

    @Query(
        """
        SELECT * FROM kick_logs
        WHERE logged_at_epoch_ms >= :startInclusiveMs
          AND logged_at_epoch_ms < :endExclusiveMs
        ORDER BY logged_at_epoch_ms ASC
        """,
    )
    suspend fun getKicksBetween(
        startInclusiveMs: Long,
        endExclusiveMs: Long,
    ): List<KickLogEntity>

    @Query("SELECT COUNT(*) FROM kick_logs")
    fun observeKickCount(): Flow<Int>

    @Query(
        """
        SELECT
            (logged_at_epoch_ms / 3600000) * 3600000 AS hour_start_ms,
            COUNT(*) AS kick_count
        FROM kick_logs
        WHERE logged_at_epoch_ms >= :startInclusiveMs
          AND logged_at_epoch_ms < :endExclusiveMs
        GROUP BY (logged_at_epoch_ms / 3600000)
        ORDER BY 1 ASC
        """,
    )
    fun observeKickCountsByHour(
        startInclusiveMs: Long,
        endExclusiveMs: Long,
    ): Flow<List<KickCountByHourRow>>

    @Query(
        """
        SELECT
            (logged_at_epoch_ms / 3600000) * 3600000 AS hour_start_ms,
            COUNT(*) AS kick_count
        FROM kick_logs
        WHERE logged_at_epoch_ms >= :startInclusiveMs
          AND logged_at_epoch_ms < :endExclusiveMs
        GROUP BY (logged_at_epoch_ms / 3600000)
        ORDER BY 1 ASC
        """,
    )
    suspend fun getKickCountsByHour(
        startInclusiveMs: Long,
        endExclusiveMs: Long,
    ): List<KickCountByHourRow>
}
