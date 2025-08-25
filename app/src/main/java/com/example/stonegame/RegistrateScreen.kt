package com.example.stonegame

import android.content.SharedPreferences
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController

@Composable
fun RegistrateScreen(modifier: Modifier = Modifier, viewModel: LoginViewModel, navHostController: NavHostController,
                     sp:SharedPreferences) {
    Box (Modifier.fillMaxSize()){
        Column(Modifier.align(Alignment.Center)) {
            TextField(value = viewModel.emailText.value, onValueChange = {viewModel.emailText.value = it})
            TextField(value = viewModel.pass1text.value, onValueChange = {viewModel.pass1text.value = it})
            TextField(value = viewModel.pass2text.value, onValueChange = {viewModel.pass2text.value = it})
            Button(onClick = {viewModel.signUp()
            navHostController.navigate(Screens.RegistrScreen.route)}) {
                Text("sign up")
            }
            Text(text = "Уже зарегистрированы? Жмите сюда!", color = Color.Blue, modifier = Modifier.clickable {
                navHostController.navigate(Screens.LoginScreen.route)
            })
        }
    }
    if (sp.getString("email", "")!!.isNotEmpty()){
        navHostController.navigate(Screens.MainScreen.route)
    }
}