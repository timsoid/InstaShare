package ru.timsoid.instashare

import android.content.Context
import android.content.SharedPreferences

object Prefs {
    const val KEY_DOMAIN = "TARGET_DOMAIN"
    const val DEFAULT_DOMAIN = "kkclip.com"

    const val KEY_APP_PACKAGE = "TARGET_APP_PACKAGE"
    const val DEFAULT_APP_PACKAGE = "org.telegram.messenger"

    fun get(context: Context): SharedPreferences =
        context.getSharedPreferences("InstaSharePrefs", Context.MODE_PRIVATE)

    fun targetDomain(context: Context): String =
        get(context).getString(KEY_DOMAIN, DEFAULT_DOMAIN) ?: DEFAULT_DOMAIN

    fun targetAppPackage(context: Context): String =
        get(context).getString(KEY_APP_PACKAGE, DEFAULT_APP_PACKAGE) ?: DEFAULT_APP_PACKAGE
}
