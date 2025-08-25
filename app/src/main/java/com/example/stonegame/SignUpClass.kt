package com.example.stonegame

import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import android.widget.Toast
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.database.FirebaseDatabase

class SignUpClass(
    var email: String,
    val pass:String,
    val  confirmPassword: String,
    val context: Context,
    val sp: SharedPreferences) {
    fun signUpUser() {
        val notAllowed = "!@#$%^&*()_-+={[}]|\\:;\"'<,>.?"
        val db = FirebaseDatabase.getInstance(SingleTonFirebase.url).getReference("users")
        val auth = Firebase.auth
        // check pass
        if (email.isBlank() || pass.isBlank() || confirmPassword.isBlank()) {
            Toast.makeText( context, "Email and Password can't be blank", Toast.LENGTH_SHORT).show()
            return
        }

        if (pass != confirmPassword) {
            Toast.makeText(context, "Password and Confirm Password do not match", Toast.LENGTH_SHORT)
                .show()
            return
        }
        // If all credential are correct
        // We call createUserWithEmailAndPassword
        // using auth object and pass the
        // email and pass in it.
        auth.createUserWithEmailAndPassword(email, pass).addOnCompleteListener {
            if (it.isSuccessful) {
                email.forEach {
                    if(it.toString() in notAllowed){
                        email = email.replace(it.toString(), "")
                    }
                }
                Toast.makeText(context, "Successfully Singed Up", Toast.LENGTH_SHORT).show()
                db.child(email).setValue(0)
                sp.edit().putString("email", email).apply()
            } else {
                Toast.makeText(context, "Singed Up Failed!", Toast.LENGTH_SHORT).show()
                Log.e("error", it.exception?.message.toString())
            }
        }
    }
}