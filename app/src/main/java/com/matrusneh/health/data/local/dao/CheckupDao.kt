package com.matrusneh.health.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.matrusneh.health.data.local.entity.CheckupEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CheckupDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: CheckupEntity): Long

    @Query("DELETE FROM checkups WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("SELECT * FROM checkups ORDER BY scheduled_at_epoch_ms ASC")
    fun observeAll(): Flow<List<CheckupEntity>>
}

