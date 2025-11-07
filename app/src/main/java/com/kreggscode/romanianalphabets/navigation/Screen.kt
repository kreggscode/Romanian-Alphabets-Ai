package com.kreggscode.romanianalphabets.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Home : Screen("home")
    object Alphabets : Screen("alphabets")
    object Scanner : Screen("scanner")
    object Chat : Screen("chat")
    object Culture : Screen("culture")
}
