package com.matrusneh.health.data.local.model

import androidx.room.ColumnInfo

/** One row per wall-clock hour bucket for charting kicks per hour over a range (e.g. last 7 days). */
data class KickCountByHourRow(
    @ColumnInfo(name = "hour_start_ms")
    val hourStartMs: Long,
    @ColumnInfo(name = "kick_count")
    val kickCount: Int,
)
