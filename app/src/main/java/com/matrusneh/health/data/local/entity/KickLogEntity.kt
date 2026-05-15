package com.matrusneh.health.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "kick_logs",
    indices = [Index(value = ["logged_at_epoch_ms"])],
)
data class KickLogEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    /** Wall-clock instant when the kick was logged (System.currentTimeMillis()). */
    @ColumnInfo(name = "logged_at_epoch_ms")
    val loggedAtEpochMs: Long,
)
