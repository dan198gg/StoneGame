package com.example.stonegame

sealed class Screens(val route: String) {
    object LoginScreen: Screens("login_screen")
    object RegistrScreen: Screens("registr_screen")
    object MainScreen: Screens("main_screen")
    object cupScreen: Screens("cup_screen")
}