package com.example.attandance.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Dashboard : Screen("dashboard")
    object SubjectSelection : Screen("subject_selection")
    object Attendance : Screen("attendance")
    object AttendanceHistory : Screen("attendance_history")
    object Profile : Screen("profile")
    object Settings : Screen("settings")
    object Notifications : Screen("notifications")
    object Calendar : Screen("calendar")
    object Analytics : Screen("analytics")
    object HelpSupport : Screen("help_support")
    object About : Screen("about")
    object Error : Screen("error")
}
