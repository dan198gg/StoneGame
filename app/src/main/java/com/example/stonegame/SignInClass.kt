package com.example.stonegame

import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import android.widget.Toast
import androidx.navigation.NavHostController
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.database.FirebaseDatabase

class SignInClass(
    var email: String,
    val pass: String,
    val context: Context,
    val sp: SharedPreferences,
    val navHostController: NavHostController) {
    fun login() {
        val auth = Firebase.auth
        val notAllowed = "!@#$%^&*()_-+={[}]|\\:;\"'<,>.?"


        // calling signInWithEmailAndPassword(email, pass)
        // function using Firebase auth object
        // On successful response Display a Toast
        auth.signInWithEmailAndPassword(email, pass).addOnCompleteListener {
            if (it.isSuccessful) {
                email.forEach {
                    if (it.toString() in notAllowed){
                        email = email.replace(it.toString(), "")
                    }
                }
                navHostController.navigate(Screens.MainScreen.route)
                sp.edit().putString("email", email)
                Toast.makeText(context, "Successfully LoggedIn", Toast.LENGTH_SHORT).show()
            } else
                Toast.makeText(context, "Log In failed ", Toast.LENGTH_SHORT).show()
                Log.e("ERRORRRRR", it.exception?.message.toString())
        }
    }

}