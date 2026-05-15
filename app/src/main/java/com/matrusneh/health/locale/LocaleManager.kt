package com.matrusneh.health.locale

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat

/**
 * Persists and applies app language using [AppCompatDelegate.setApplicationLocales].
 * Updates string resources in-process without a full process restart (activities may recreate).
 */
object LocaleManager {

    const val LANGUAGE_EN = "en"
    const val LANGUAGE_KN = "kn"

    private const val PREFS = "matrusneh_locale"
    private const val KEY_LANGUAGE = "app_language"

    fun prefs(context: Context): SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun getSavedLanguage(context: Context): String {
        val code = prefs(context).getString(KEY_LANGUAGE, null)
        if (code == LANGUAGE_KN || code == LANGUAGE_EN) return code
        return LANGUAGE_EN
    }

    /** Call from [Application.onCreate] so the first frame uses the saved locale. */
    fun applyPersistedLocale(context: Context) {
        val tag = getSavedLanguage(context)
        AppCompatDelegate.setApplicationLocales(localeListFor(tag))
    }

    /**
     * Toggle between English and Kannada. Persists choice and applies immediately.
     */
    fun setLanguage(context: Context, languageCode: String) {
        val normalized = if (languageCode == LANGUAGE_KN) LANGUAGE_KN else LANGUAGE_EN
        prefs(context).edit().putString(KEY_LANGUAGE, normalized).apply()
        AppCompatDelegate.setApplicationLocales(localeListFor(normalized))
    }

    fun toggleEnglishKannada(context: Context) {
        val next = if (getSavedLanguage(context) == LANGUAGE_KN) LANGUAGE_EN else LANGUAGE_KN
        setLanguage(context, next)
    }

    private fun localeListFor(languageCode: String): LocaleListCompat =
        LocaleListCompat.forLanguageTags(languageCode)
}
