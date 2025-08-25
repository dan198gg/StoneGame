package com.example.stonegame

import androidx.appcompat.widget.`AppCompatButton$InspectionCompanion`
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun CupScreen(navHostController: NavHostController) {
    val sl = SnapshotStateList<UserData>()
    val height = (LocalConfiguration.current.screenHeightDp / 14).dp
    val db = SingleTonFirebase.userRef.get().addOnCompleteListener {
        it.result.children.forEach {
            sl.add(UserData(it.key.toString(), it.value.toString().toInt()))
        }
    }
    Box(Modifier.fillMaxSize().padding(20.dp)) {
        Button(
            onClick = {
                navHostController.navigate(Screens.MainScreen.route)
            }, Modifier.align(Alignment.TopStart).padding(10.dp)
        ) { }
        LazyColumn(Modifier.align(Alignment.Center)) {
            items(sl) {
                Card(Modifier.height(height).padding(start = 10.dp, top = 5.dp).border(2.dp, Color.Gray, RoundedCornerShape(25.dp)), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxHeight()) {
                        Text(
                            text = it.email,
                            modifier = Modifier.weight(8f).padding(start = 10.dp),
                            fontSize = 15.sp
                        )
                        Spacer(Modifier.width(100.dp))
                        Text(
                            it.num.toString(),
                            Modifier.weight(1f).padding(end = 10.dp),
                            fontSize = 15.sp
                        )

                    }
                }
            }
        }
    }
}