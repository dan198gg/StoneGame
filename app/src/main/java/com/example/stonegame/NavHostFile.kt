package com.example.stonegame

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun NavHostLogin(navHostController: NavHostController,
                 context: Context,
                 vm1: LoginViewModel,
                 vm2: MyViewModel,
                 sp:SharedPreferences
){
    NavHost(navHostController, Screens.RegistrScreen.route) {
        composable(Screens.LoginScreen.route){
            LoginScreen(Modifier, vm1, navHostController, sp, vm2)
        }
        composable(Screens.RegistrScreen.route){
            RegistrateScreen(Modifier, vm1, navHostController, sp)
        }
        composable(Screens.MainScreen.route){
            MainScreen( navHostController, vm2, context)
        }
        composable(Screens.cupScreen.route){
            CupScreen(navHostController)
        }
    }
}