package com.example.stonegame

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.google.firebase.Firebase
import com.google.firebase.database.FirebaseDatabase

class MyViewModel(val context: Context, val sp: SharedPreferences):ViewModel() {
    var num by mutableIntStateOf(0)
    val idNum = mutableStateOf(0)
    var listToLazy = mutableStateListOf<Int>()


    init {
        val email = sp.getString("email", "")
        FirebaseDatabase.getInstance(SingleTonFirebase.url).getReference("users").get().addOnCompleteListener {
            if(it.isSuccessful){
                it.result.children.forEach {
                    if (it.key as String == email){
                        num = it.value.toString().toInt()
                        repeat(5){
                            listToLazy.add(num + it)
                        }
                    }
                }
            }
        }

    }
}