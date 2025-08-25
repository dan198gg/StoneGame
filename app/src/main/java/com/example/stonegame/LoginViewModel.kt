package com.example.stonegame

import android.annotation.SuppressLint
import android.content.Context
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.navigation.NavHostController

const val NAME  = "sp_name_my"

class LoginViewModel(val context: Context): ViewModel() {

    val emailText = mutableStateOf("")
    val pass1text = mutableStateOf("")
    val pass2text = mutableStateOf("")

    val notAllowed = "!@#$%^&*()_-+={[}]|\\:;\"'<,>.?"

    fun signin(navHostController: NavHostController){
        val sp = context.getSharedPreferences(NAME, Context.MODE_PRIVATE)
        SignInClass(emailText.value, pass1text.value, context, sp, navHostController).login()

    }
    fun signUp(){
        val sp = context.getSharedPreferences(NAME, Context.MODE_PRIVATE)
        SignUpClass(emailText.value, pass1text.value, pass2text .value, context, sp).signUpUser()
    }
}