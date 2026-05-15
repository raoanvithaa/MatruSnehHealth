package com.matrusneh.health.prefs

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val Context.nutritionDataStore by preferencesDataStore(name = "matrusneh_nutrition")

object NutritionPrefs {
    private val KEY_CHECKED_IDS = stringSetPreferencesKey("checked_food_ids")
    private val KEY_DAY = androidx.datastore.preferences.core.stringPreferencesKey("day")

    fun observeCheckedForToday(context: Context): Flow<Set<String>> =
        context.nutritionDataStore.data.map { prefs ->
            val today = todayKey()
            val storedDay = prefs[KEY_DAY]
            if (storedDay != today) emptySet() else (prefs[KEY_CHECKED_IDS] ?: emptySet())
        }

    suspend fun setCheckedForToday(context: Context, checkedIds: Set<String>) {
        context.nutritionDataStore.edit { prefs ->
            prefs[KEY_DAY] = todayKey()
            prefs[KEY_CHECKED_IDS] = checkedIds
        }
    }

    private fun todayKey(now: Long = System.currentTimeMillis()): String {
        val df = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return df.format(Date(now))
    }
}

