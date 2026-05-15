package com.matrusneh.health.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.matrusneh.health.data.local.dao.CheckupDao
import com.matrusneh.health.data.local.dao.EmergencyContactDao
import com.matrusneh.health.data.local.dao.HealthLogDao
import com.matrusneh.health.data.local.entity.CheckupEntity
import com.matrusneh.health.data.local.entity.EmergencyContactEntity
import com.matrusneh.health.data.local.entity.KickLogEntity

@Database(
    entities = [
        KickLogEntity::class,
        EmergencyContactEntity::class,
        CheckupEntity::class,
    ],
    version = 2,
    exportSchema = false,
)
abstract class MatruSnehDatabase : RoomDatabase() {

    abstract fun healthLogDao(): HealthLogDao
    abstract fun emergencyContactDao(): EmergencyContactDao
    abstract fun checkupDao(): CheckupDao

    companion object {
        private const val DB_NAME = "matrusneh.db"

        fun create(context: Context): MatruSnehDatabase =
            Room.databaseBuilder(
                context.applicationContext,
                MatruSnehDatabase::class.java,
                DB_NAME,
            )
                .fallbackToDestructiveMigration()
                .build()
    }
}
