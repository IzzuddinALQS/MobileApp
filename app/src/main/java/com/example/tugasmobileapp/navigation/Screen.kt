package com.example.tugasmobileapp.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Profile : Screen("profile")
    object Features : Screen("features")
    object SmartUtility : Screen("smart_utility")
    object Quiz : Screen("quiz")
    object Pooling : Screen("pooling")
    object Interaction : Screen("interaction")
}
