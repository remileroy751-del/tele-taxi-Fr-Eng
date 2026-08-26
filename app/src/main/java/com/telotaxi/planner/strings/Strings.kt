package com.telotaxi.planner.strings

import androidx.compose.runtime.compositionLocalOf
import com.telotaxi.planner.data.AppLanguage
import java.util.Locale

/**
 * Tous les textes affichés dans l'application, en français et en anglais.
 * All the text displayed in the app, in French and in English.
 *
 * Utilisé aussi bien depuis les écrans Compose (via [LocalAppStrings]) que depuis
 * du code non-Compose (notifications, export PDF) via [stringsFor].
 */
data class AppStrings(
    val locale: Locale,

    // Language selection screen (first launch only)
    val chooseLanguageTitle: String,
    val chooseLanguageSubtitle: String,
    val languageFrenchLabel: String,
    val languageEnglishLabel: String,
    val continueButton: String,

    // Welcome screen (driver name)
    val welcomeTitle: String,
    val welcomeSubtitle: String,
    val nameFieldLabel: String,
    val nameFieldHelper: String,
    val startButton: String,

    // Daily greeting dialog
    val greetingDialogTitle: String,
    val greetingDialogButton: String,

    // Bottom navigation
    val navDashboard: String,
    val navRides: String,

    // Dashboard
    val dashboardTitle: String,
    val dashboardSubtitle: String,
    val viewRevenueReports: String,
    val statToday: String,
    val statTomorrow: String,
    val statCompleted: String,
    val sectionTodayRides: String,
    val sectionTomorrowRides: String,
    val emptyTodayRides: String,
    val emptyTomorrowRides: String,
    val newRideFab: String,

    // Rides list screen
    val myRidesTitle: String,
    val tabToday: String,
    val tabTomorrow: String,
    val tabUpcoming: String,
    val emptyCategoryRides: String,

    // Ride card
    val reminderPrefix: String,
    val reminderSuffix: String,
    val completeAction: String,
    val cancelAction: String,
    val towardClient: String,
    val towardDestination: String,
    val statusPlanned: String,
    val statusInProgress: String,
    val statusCompleted: String,
    val statusCancelled: String,

    // Add / edit ride screen
    val newRideTitle: String,
    val editRideTitle: String,
    val backAction: String,
    val clientNameLabel: String,
    val clientPhoneLabel: String,
    val pickupAddressLabel: String,
    val destinationLabel: String,
    val gpsRouteTitle: String,
    val dateTimeTitle: String,
    val reminderAlertTitle: String,
    val minutesSuffix: String,
    val priceLabel: String,
    val notesLabel: String,
    val scheduleRideButton: String,
    val saveChangesButton: String,
    val deleteRideButton: String,

    // Reports screen
    val reportsTitle: String,
    val thisWeekChip: String,
    val customPeriodChip: String,
    val totalRevenueLabel: String,
    val exportPdfButton: String,
    val pdfSavedToast: String,
    val pdfErrorToast: String,
    val rideDetailsTitle: String,
    val noCompletedRidesInPeriod: String,
    val currencySuffix: String,

    // PDF report
    val pdfReportHeader: String,
    val pdfCompletedRidesCount: String,
    val pdfTotalRevenue: String,
    val pdfColumnDate: String,
    val pdfColumnClient: String,
    val pdfColumnTrip: String,
    val pdfColumnPrice: String,

    // Notifications
    val notificationTitlePrefix: String,
    val notificationClientFallback: String,
    val notificationDepartureLabel: String,
    val notificationClientLine: String,
    val notificationPickupTimeLine: String,
    val notificationDepartureLine: String,
    val notificationDestinationLine: String,

    // Footer
    val footerCreatedBy: String,
    val footerContact: String
) {
    fun fromLabel(date: String): String = if (locale == Locale.FRANCE) "Du $date" else "From $date"
    fun toLabel(date: String): String = if (locale == Locale.FRANCE) "Au $date" else "To $date"
    fun weekRangeLabel(date: String): String =
        if (locale == Locale.FRANCE) "Du $date à aujourd'hui" else "From $date to today"
    fun weekOfLabel(date: String): String =
        if (locale == Locale.FRANCE) "Semaine du $date à aujourd'hui" else "Week of $date to today"
    fun periodLabel(start: String, end: String): String =
        if (locale == Locale.FRANCE) "Période du $start au $end" else "Period from $start to $end"
    fun completedRidesInPeriod(count: Int): String =
        if (locale == Locale.FRANCE) "$count course(s) terminée(s) sur la période"
        else "$count completed ride(s) in this period"
}

private val frenchStrings = AppStrings(
    locale = Locale.FRANCE,

    chooseLanguageTitle = "Choisissez votre langue",
    chooseLanguageSubtitle = "Vous pourrez modifier ce choix plus tard dans les paramètres du téléphone.",
    languageFrenchLabel = "Français",
    languageEnglishLabel = "Anglais",
    continueButton = "Continuer",

    welcomeTitle = "Bienvenue sur TéléTaxi Planner",
    welcomeSubtitle = "Pour personnaliser votre expérience, indiquez votre nom et prénom.",
    nameFieldLabel = "Nom et prénom *",
    nameFieldHelper = "Merci de saisir au moins 2 caractères",
    startButton = "Commencer",

    greetingDialogTitle = "Bonjour !",
    greetingDialogButton = "Bonne route 🚕",

    navDashboard = "Accueil",
    navRides = "Courses",

    dashboardTitle = "Tableau de bord",
    dashboardSubtitle = "Bonne route aujourd'hui 🚕",
    viewRevenueReports = "Voir les rapports de chiffre d'affaires",
    statToday = "Aujourd'hui",
    statTomorrow = "Demain",
    statCompleted = "Terminées",
    sectionTodayRides = "Courses d'aujourd'hui",
    sectionTomorrowRides = "Courses de demain",
    emptyTodayRides = "Aucune course programmée aujourd'hui",
    emptyTomorrowRides = "Aucune course programmée demain",
    newRideFab = "Nouvelle course",

    myRidesTitle = "Mes courses",
    tabToday = "Aujourd'hui",
    tabTomorrow = "Demain",
    tabUpcoming = "À venir",
    emptyCategoryRides = "Aucune course dans cette catégorie",

    reminderPrefix = "⏰ Rappel",
    reminderSuffix = "min avant",
    completeAction = "Terminée",
    cancelAction = "Annuler",
    towardClient = "Vers le client",
    towardDestination = "Vers destination",
    statusPlanned = "Planifiée",
    statusInProgress = "En cours",
    statusCompleted = "Terminée",
    statusCancelled = "Annulée",

    newRideTitle = "Nouvelle course",
    editRideTitle = "Modifier la course",
    backAction = "Retour",
    clientNameLabel = "Nom du client *",
    clientPhoneLabel = "Téléphone du client",
    pickupAddressLabel = "Adresse de prise en charge *",
    destinationLabel = "Destination",
    gpsRouteTitle = "Itinéraire GPS",
    dateTimeTitle = "Date et heure de la course",
    reminderAlertTitle = "Alerte de rappel",
    minutesSuffix = "min",
    priceLabel = "Prix estimé (optionnel)",
    notesLabel = "Notes (bagages, accès, préférences…)",
    scheduleRideButton = "Programmer la course",
    saveChangesButton = "Enregistrer les modifications",
    deleteRideButton = "Supprimer la course",

    reportsTitle = "Rapports de chiffre d'affaires",
    thisWeekChip = "Cette semaine",
    customPeriodChip = "Période personnalisée",
    totalRevenueLabel = "Chiffre d'affaires total",
    exportPdfButton = "Exporter en PDF",
    pdfSavedToast = "Rapport PDF enregistré dans Téléchargements",
    pdfErrorToast = "Erreur lors de la génération du PDF",
    rideDetailsTitle = "Détail des courses",
    noCompletedRidesInPeriod = "Aucune course terminée sur cette période",
    currencySuffix = "FCFA",

    pdfReportHeader = "TéléTaxi Planner — Rapport de chiffre d'affaires",
    pdfCompletedRidesCount = "Nombre de courses terminées : ",
    pdfTotalRevenue = "Chiffre d'affaires total : ",
    pdfColumnDate = "Date",
    pdfColumnClient = "Client",
    pdfColumnTrip = "Trajet",
    pdfColumnPrice = "Prix",

    notificationTitlePrefix = "🚕 Course dans",
    notificationClientFallback = "Client",
    notificationDepartureLabel = "Départ",
    notificationClientLine = "Client",
    notificationPickupTimeLine = "Heure de prise en charge",
    notificationDepartureLine = "Départ",
    notificationDestinationLine = "Destination",

    footerCreatedBy = "Application créée par Ecom Academy",
    footerContact = "Contact : +228 99 37 36 35"
)

private val englishStrings = AppStrings(
    locale = Locale.US,

    chooseLanguageTitle = "Choose your language",
    chooseLanguageSubtitle = "You can change this choice later in your phone settings.",
    languageFrenchLabel = "French",
    languageEnglishLabel = "English",
    continueButton = "Continue",

    welcomeTitle = "Welcome to TeleTaxi Planner",
    welcomeSubtitle = "To personalize your experience, please enter your full name.",
    nameFieldLabel = "Full name *",
    nameFieldHelper = "Please enter at least 2 characters",
    startButton = "Get Started",

    greetingDialogTitle = "Hello!",
    greetingDialogButton = "Have a safe ride 🚕",

    navDashboard = "Home",
    navRides = "Rides",

    dashboardTitle = "Dashboard",
    dashboardSubtitle = "Have a great day on the road 🚕",
    viewRevenueReports = "View revenue reports",
    statToday = "Today",
    statTomorrow = "Tomorrow",
    statCompleted = "Completed",
    sectionTodayRides = "Today's rides",
    sectionTomorrowRides = "Tomorrow's rides",
    emptyTodayRides = "No rides scheduled today",
    emptyTomorrowRides = "No rides scheduled tomorrow",
    newRideFab = "New ride",

    myRidesTitle = "My Rides",
    tabToday = "Today",
    tabTomorrow = "Tomorrow",
    tabUpcoming = "Upcoming",
    emptyCategoryRides = "No rides in this category",

    reminderPrefix = "⏰ Reminder",
    reminderSuffix = "min before",
    completeAction = "Complete",
    cancelAction = "Cancel",
    towardClient = "To client",
    towardDestination = "To destination",
    statusPlanned = "Planned",
    statusInProgress = "In progress",
    statusCompleted = "Completed",
    statusCancelled = "Cancelled",

    newRideTitle = "New ride",
    editRideTitle = "Edit ride",
    backAction = "Back",
    clientNameLabel = "Client name *",
    clientPhoneLabel = "Client phone",
    pickupAddressLabel = "Pickup address *",
    destinationLabel = "Destination",
    gpsRouteTitle = "GPS route",
    dateTimeTitle = "Ride date and time",
    reminderAlertTitle = "Reminder alert",
    minutesSuffix = "min",
    priceLabel = "Estimated price (optional)",
    notesLabel = "Notes (luggage, access, preferences…)",
    scheduleRideButton = "Schedule ride",
    saveChangesButton = "Save changes",
    deleteRideButton = "Delete ride",

    reportsTitle = "Revenue Reports",
    thisWeekChip = "This week",
    customPeriodChip = "Custom period",
    totalRevenueLabel = "Total revenue",
    exportPdfButton = "Export to PDF",
    pdfSavedToast = "PDF report saved to Downloads",
    pdfErrorToast = "Error generating the PDF",
    rideDetailsTitle = "Ride details",
    noCompletedRidesInPeriod = "No completed rides in this period",
    currencySuffix = "FCFA",

    pdfReportHeader = "TeleTaxi Planner — Revenue Report",
    pdfCompletedRidesCount = "Number of completed rides: ",
    pdfTotalRevenue = "Total revenue: ",
    pdfColumnDate = "Date",
    pdfColumnClient = "Client",
    pdfColumnTrip = "Trip",
    pdfColumnPrice = "Price",

    notificationTitlePrefix = "🚕 Ride in",
    notificationClientFallback = "Client",
    notificationDepartureLabel = "Pickup",
    notificationClientLine = "Client",
    notificationPickupTimeLine = "Pickup time",
    notificationDepartureLine = "Pickup",
    notificationDestinationLine = "Destination",

    footerCreatedBy = "App created by Ecom Academy",
    footerContact = "Contact: +228 99 37 36 35"
)

fun stringsFor(language: AppLanguage): AppStrings = when (language) {
    AppLanguage.FRENCH -> frenchStrings
    AppLanguage.ENGLISH -> englishStrings
}

/** Fournit les [AppStrings] courantes à tout l'arbre Compose. Défaut : français. */
val LocalAppStrings = compositionLocalOf { frenchStrings }
