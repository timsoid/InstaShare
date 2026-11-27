package ru.timsoid.instashare

import android.app.Application
import io.appmetrica.analytics.AppMetrica
import io.appmetrica.analytics.AppMetricaConfig

class InstaShareApp : Application() {
    override fun onCreate() {
        super.onCreate()

        // Ключ берётся из local.properties; в форках без ключа аналитика не запускается.
        val key = BuildConfig.APPMETRICA_API_KEY
        if (key.isNotEmpty()) {
            AppMetrica.activate(this, AppMetricaConfig.newConfigBuilder(key).build())
        }
    }
}
