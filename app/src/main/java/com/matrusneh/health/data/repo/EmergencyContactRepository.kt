package com.matrusneh.health.data.repo

import com.matrusneh.health.data.local.dao.EmergencyContactDao
import com.matrusneh.health.data.local.entity.EmergencyContactEntity
import kotlinx.coroutines.flow.Flow

class EmergencyContactRepository(
    private val dao: EmergencyContactDao,
) {
    fun observePrimary(): Flow<EmergencyContactEntity?> = dao.observePrimary()

    suspend fun savePrimary(name: String, phone: String) {
        val id = dao.upsert(
            EmergencyContactEntity(
                displayName = name.trim(),
                phoneE164OrLocal = phone.trim(),
                isPrimary = true,
            ),
        )
        dao.setPrimary(id)
    }
}

