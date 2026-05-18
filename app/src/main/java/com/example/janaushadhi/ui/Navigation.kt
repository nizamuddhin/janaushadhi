package com.example.janaushadhi.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Login : Screen("login", "Login", Icons.Default.Lock)
    object Onboarding : Screen("onboarding", "Welcome", Icons.Default.Start)
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Search : Screen("search", "Search", Icons.Default.Search)
    object Finder : Screen("finder", "Map", Icons.Default.Map)
    object Requests : Screen("requests", "Requests", Icons.Default.Description)
    object Reminders : Screen("reminders", "Reminders", Icons.Default.Notifications)
    object SavingsSummary : Screen("savings_summary", "Savings", Icons.Default.AccountBalanceWallet)
}

val bottomNavItems = listOf(
    Screen.Home,
    Screen.Search,
    Screen.Finder,
    Screen.Requests,
    Screen.Reminders
)
