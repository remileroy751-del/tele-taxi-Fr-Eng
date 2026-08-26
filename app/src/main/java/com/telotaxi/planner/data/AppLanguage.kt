package com.telotaxi.planner.data

/**
 * Langue choisie par l'utilisateur au tout premier lancement de l'application.
 * Chosen by the user on the very first app launch.
 */
enum class AppLanguage(val storageCode: String) {
    FRENCH("fr"),
    ENGLISH("en");

    companion object {
        fun fromStorageCode(code: String?): AppLanguage? = values().firstOrNull { it.storageCode == code }
    }
}
