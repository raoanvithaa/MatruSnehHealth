package com.matrusneh.health.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "checkups",
    indices = [Index(value = ["scheduled_at_epoch_ms"])],
)
data class CheckupEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "title")
    val title: String,
    @ColumnInfo(name = "scheduled_at_epoch_ms")
    val scheduledAtEpochMs: Long,
)

