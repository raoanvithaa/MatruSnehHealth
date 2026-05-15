package com.matrusneh.health

import android.app.Application
import com.matrusneh.health.locale.LocaleManager

class MatruSnehApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        LocaleManager.applyPersistedLocale(this)
    }
}
