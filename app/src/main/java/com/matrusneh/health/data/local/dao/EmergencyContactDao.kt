package com.matrusneh.health.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.matrusneh.health.data.local.entity.EmergencyContactEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EmergencyContactDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(contact: EmergencyContactEntity): Long

    @Query("DELETE FROM emergency_contacts WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("SELECT * FROM emergency_contacts ORDER BY is_primary DESC, display_name ASC")
    fun observeAll(): Flow<List<EmergencyContactEntity>>

    @Query("SELECT * FROM emergency_contacts WHERE is_primary = 1 LIMIT 1")
    suspend fun getPrimary(): EmergencyContactEntity?

    @Query("SELECT * FROM emergency_contacts WHERE is_primary = 1 LIMIT 1")
    fun observePrimary(): Flow<EmergencyContactEntity?>

    @Transaction
    suspend fun setPrimary(contactId: Long) {
        clearPrimaryFlags()
        setPrimaryFlag(contactId, primary = true)
    }

    @Query("UPDATE emergency_contacts SET is_primary = 0")
    suspend fun clearPrimaryFlags()

    @Query("UPDATE emergency_contacts SET is_primary = :primary WHERE id = :id")
    suspend fun setPrimaryFlag(id: Long, primary: Boolean)
}
