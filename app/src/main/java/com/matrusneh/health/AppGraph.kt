package com.matrusneh.health

import android.content.Context
import com.matrusneh.health.data.local.MatruSnehDatabase
import com.matrusneh.health.data.repo.CheckupRepository
import com.matrusneh.health.data.repo.EmergencyContactRepository
import com.matrusneh.health.data.repo.HealthLogRepository

/**
 * Lightweight service locator (replace with Hilt/Koin later).
 * Keeps the sample app simple while still aligning to Clean Architecture boundaries.
 */
object AppGraph {

    @Volatile
    private var db: MatruSnehDatabase? = null

    fun db(context: Context): MatruSnehDatabase =
        db ?: synchronized(this) {
            db ?: MatruSnehDatabase.create(context).also { db = it }
        }

    fun healthLogRepository(context: Context): HealthLogRepository =
        HealthLogRepository(db(context).healthLogDao())

    fun emergencyContactRepository(context: Context): EmergencyContactRepository =
        EmergencyContactRepository(db(context).emergencyContactDao())

    fun checkupRepository(context: Context): CheckupRepository =
        CheckupRepository(db(context).checkupDao())
}

