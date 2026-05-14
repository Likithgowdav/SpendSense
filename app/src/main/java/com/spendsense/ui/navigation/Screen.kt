package com.spendsense.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Dashboard : Screen("dashboard")
    object AddTransaction : Screen("add_transaction?id={id}") {
        fun createRoute(id: Int? = null) = if (id != null) "add_transaction?id=$id" else "add_transaction"
    }
    object Analytics : Screen("analytics")
    object Budget : Screen("budget")
    object History : Screen("history")
    object Profile : Screen("profile")
}
