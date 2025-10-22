package com.example.attandance.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Dashboard : Screen("dashboard")
    object Attendance : Screen("attendance")
    object AttendanceHistory : Screen("attendance_history")
    object Profile : Screen("profile")
    object Settings : Screen("settings")
    object Error : Screen("error")
}
