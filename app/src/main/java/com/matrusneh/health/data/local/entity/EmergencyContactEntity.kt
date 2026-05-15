package com.matrusneh.health.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "emergency_contacts",
    indices = [
        Index(value = ["is_primary"]),
    ],
)
data class EmergencyContactEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "display_name")
    val displayName: String,
    /** E.164 or local digits; normalize before [android.content.Intent.ACTION_DIAL]. */
    @ColumnInfo(name = "phone_e164_or_local")
    val phoneE164OrLocal: String,
    @ColumnInfo(name = "is_primary", defaultValue = "0")
    val isPrimary: Boolean = false,
)
