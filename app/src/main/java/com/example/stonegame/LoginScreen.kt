package com.example.stonegame

import android.content.SharedPreferences
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController

@Composable
fun LoginScreen(modifier: Modifier = Modifier, viewModel: LoginViewModel, navHostController: NavHostController,
                sp:SharedPreferences, viewModel2: MyViewModel) {

    Box (Modifier.fillMaxSize()){
        Column(Modifier.align(Alignment.Center)) {
            TextField(value = viewModel.emailText.value, onValueChange = {viewModel.emailText.value = it})
            TextField(value = viewModel.pass1text.value, onValueChange = {viewModel.pass1text.value = it})
            Button(onClick = {viewModel.signin(navHostController)
            }) {
                Text("sign In")
            }
        }
    }
    if (sp.getString("email", "")!!.isNotEmpty()){
        navHostController.navigate(Screens.MainScreen.route)
    }
}