package com.matrusneh.health.prefs

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "matrusneh_prefs")

object UserPrefs {
    private val KEY_LOGGED_IN = booleanPreferencesKey("logged_in")
    private val KEY_USER_NAME = stringPreferencesKey("user_name")
    private val KEY_USER_PHONE = stringPreferencesKey("user_phone")

    fun isLoggedIn(context: Context): Flow<Boolean> =
        context.dataStore.data.map { it[KEY_LOGGED_IN] ?: false }

    fun userName(context: Context): Flow<String> =
        context.dataStore.data.map { it[KEY_USER_NAME] ?: "" }

    suspend fun login(context: Context, name: String, phone: String) {
        context.dataStore.edit { prefs ->
            prefs[KEY_USER_NAME] = name.trim()
            prefs[KEY_USER_PHONE] = phone.trim()
            prefs[KEY_LOGGED_IN] = true
        }
    }

    suspend fun logout(context: Context) {
        context.dataStore.edit { prefs ->
            prefs[KEY_LOGGED_IN] = false
        }
    }
}

