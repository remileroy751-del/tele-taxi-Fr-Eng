package com.telotaxi.planner.ui.components

import com.telotaxi.planner.data.AppLanguage

/**
 * Génère un message de salutation aléatoire et personnalisé, affiché une seule fois par jour
 * à l'ouverture de l'application, dans la langue choisie par le chauffeur.
 *
 * Generates a random, personalized greeting shown once a day when the app opens,
 * in the driver's chosen language.
 */
object GreetingMessages {

    private val frenchTemplates = listOf(
        { name: String -> "Bonjour $name, comment allez-vous ?" },
        { name: String -> "Bonjour $name, comment vous sentez-vous ce matin ?" },
        { name: String -> "Bonjour $name, bien réveillé ce matin ?" },
        { name: String -> "Salut $name ! Prêt pour une belle journée de courses ?" },
        { name: String -> "Bonjour $name, on prend la route en pleine forme ?" },
        { name: String -> "Hello $name, j'espère que vous avez bien dormi !" },
        { name: String -> "Bonjour $name, que la route soit belle aujourd'hui !" },
        { name: String -> "$name, bonjour ! Une nouvelle journée, de nouvelles courses." },
        { name: String -> "Bonjour $name, prudence et bonne route aujourd'hui !" },
        { name: String -> "Bien le bonjour $name, on y va en douceur ce matin ?" }
    )

    private val englishTemplates = listOf(
        { name: String -> "Good morning $name, how are you doing?" },
        { name: String -> "Hi $name, how are you feeling this morning?" },
        { name: String -> "Morning $name, did you sleep well?" },
        { name: String -> "Hey $name! Ready for a great day of rides?" },
        { name: String -> "Good morning $name, feeling ready to hit the road?" },
        { name: String -> "Hello $name, hope you had a good night's rest!" },
        { name: String -> "Good morning $name, wishing you a smooth road today!" },
        { name: String -> "Morning $name! A new day, new rides ahead." },
        { name: String -> "Good morning $name, drive safe today!" },
        { name: String -> "Hi there $name, let's ease into the morning, shall we?" }
    )

    fun randomGreeting(driverName: String, language: AppLanguage): String {
        val firstName = driverName.trim().split(" ").firstOrNull()?.takeIf { it.isNotBlank() } ?: driverName
        val templates = if (language == AppLanguage.ENGLISH) englishTemplates else frenchTemplates
        val template = templates.random()
        return template(firstName)
    }
}
