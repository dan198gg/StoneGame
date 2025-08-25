package com.example.stonegame

import com.google.firebase.database.FirebaseDatabase

class SingleTonFirebase {
        companion object {
            var url = "https://stonegame-baf46-default-rtdb.europe-west1.firebasedatabase.app/"
            val pathUsers = "users"


            val userRef = FirebaseDatabase
                .getInstance(url)
                .getReference(pathUsers)
        }
}