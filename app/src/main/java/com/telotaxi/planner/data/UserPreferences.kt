package com.telotaxi.planner.data

import android.content.Context
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Stocke localement (SharedPreferences) le nom du chauffeur et la date
 * du dernier message de bienvenue affiché, pour ne le montrer qu'une fois par jour.
 */
object UserPreferences {
    private const val PREFS_NAME = "teletaxi_prefs"
    private const val KEY_DRIVER_NAME = "driver_name"
    private const val KEY_LAST_GREETING_DATE = "last_greeting_date"
    private const val KEY_APP_LANGUAGE = "app_language"

    private val dayFormat = SimpleDateFormat("yyyy-MM-dd", Locale.FRANCE)

    private fun prefs(context: Context) =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    /** Langue choisie au premier lancement. Null si jamais choisie (première ouverture). */
    fun getLanguage(context: Context): AppLanguage? =
        AppLanguage.fromStorageCode(prefs(context).getString(KEY_APP_LANGUAGE, null))

    fun setLanguage(context: Context, language: AppLanguage) {
        prefs(context).edit().putString(KEY_APP_LANGUAGE, language.storageCode).apply()
    }

    /** Langue courante avec repli sur le français si jamais définie (ex: depuis un BroadcastReceiver). */
    fun getLanguageOrDefault(context: Context): AppLanguage =
        getLanguage(context) ?: AppLanguage.FRENCH

    fun getDriverName(context: Context): String? =
        prefs(context).getString(KEY_DRIVER_NAME, null)

    fun setDriverName(context: Context, name: String) {
        prefs(context).edit().putString(KEY_DRIVER_NAME, name.trim()).apply()
    }

    fun hasDriverName(context: Context): Boolean = !getDriverName(context).isNullOrBlank()

    /** Vrai si le message de salutation n'a pas encore été montré aujourd'hui. */
    fun shouldShowGreetingToday(context: Context): Boolean {
        val today = dayFormat.format(Date())
        val lastShown = prefs(context).getString(KEY_LAST_GREETING_DATE, null)
        return lastShown != today
    }

    fun markGreetingShownToday(context: Context) {
        val today = dayFormat.format(Date())
        prefs(context).edit().putString(KEY_LAST_GREETING_DATE, today).apply()
    }
}
