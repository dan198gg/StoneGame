package com.example.stonegame

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.core.Context

@SuppressLint("RestrictedApi")
@Composable
fun MainScreen(navHostController: NavHostController, vm: MyViewModel, context: android.content.Context) {
         val db = SingleTonFirebase.userRef.child(context.getSharedPreferences(NAME, 0).getString("email","").toString())

    Box(Modifier.fillMaxSize()) {
        Button(modifier = Modifier.align(Alignment.TopEnd).padding(10.dp).height(70.dp).width(100.dp), onClick = {
            navHostController.navigate(Screens.cupScreen.route)
        }) {
            Image(painterResource(R.drawable.cupgamestone), "")
        }
        Box() {
            vm.listToLazy.clear()
            repeat(5) {
                vm.listToLazy.add(vm.num + it)
            }
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {


                Text(vm.listToLazy[1].toString())
                Row {
                    val color = remember { mutableStateOf(Color.LightGray) }
                    for (i in 0..<vm.num.toString().length) {
                        if (i == vm.idNum.value) {
                            color.value = Color.Green
                        } else {
                            color.value = Color.LightGray
                        }
                        Box(
                            Modifier.padding(end = 5.dp).width(50.dp)
                                .border(5.dp, color.value, shape = RoundedCornerShape(10.dp))
                        ) {
                            Text(
                                text = vm.num.toString()[i].toString(),
                                fontSize = 54.sp,
                                modifier = Modifier.align(Alignment.Center)
                            )
                        }
                    }
                }

            }
            BottomAppBar(
                Modifier.align(Alignment.BottomCenter),
                containerColor = Color.Transparent
            ) {
                Button(
                    onClick = {
                        if (((vm.num.toString().indexOf(
                                string = vm.num.toString()[vm.idNum.value].toString(),
                                startIndex = vm.idNum.value
                            ) + 1) % 2 != 0) || vm.idNum.value == 0
                        ) {
                            if ((vm.idNum.value + 1) == vm.num.toString().length) {
                                vm.listToLazy.remove(vm.num)
                                vm.num++
                                db.setValue(vm.num)
                                vm.idNum.value = 0
                                vm.listToLazy.add(vm.num + 4)
                            } else {
                                var c = 0
                                for (i in vm.num.toString().substring(vm.idNum.value + 1)) {
                                    if (i == '0') {
                                        c++
                                    }
                                }
                                if (c == vm.num.toString().substring(vm.idNum.value + 1).length) {
                                    vm.listToLazy.remove(vm.num)
                                    vm.num++
                                    db.setValue(vm.num)
                                    vm.idNum.value = 0
                                    vm.listToLazy.add(vm.num + 4)
                                } else {
                                    vm.idNum.value++
                                }
                            }
                        } else {
                            vm.num = 0
                            db.setValue(vm.num)
                            vm.idNum.value = 0
                            vm.listToLazy.clear()
                            repeat(5) {
                                vm.listToLazy.add(it)
                            }
                        }

                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    modifier = Modifier.weight(1f)
                ) {
                    Image(painterResource(R.drawable.stonegame1), "")
                }
                Button(
                    onClick = {

                        if (((vm.num.toString().indexOf(
                                string = vm.num.toString()[vm.idNum.value].toString(),
                                startIndex = vm.idNum.value
                            ) + 1) % 2 == 0) || vm.idNum.value != 0
                        ) {
                            if ((vm.idNum.value + 1) == vm.num.toString().length) {
                                vm.listToLazy.remove(vm.num)
                                vm.num++
                                db.setValue(vm.num)
                                vm.idNum.value = 0
                                vm.listToLazy.add(vm.num + 4)
                            } else {
                                var c = 0
                                for (i in vm.num.toString().substring(vm.idNum.value + 1)) {
                                    if (i == '0') {
                                        c++
                                    }
                                }
                                if (c == vm.num.toString().substring(vm.idNum.value + 1).length) {
                                    vm.listToLazy.remove(vm.num)
                                    vm.num++
                                    db.setValue(vm.num)
                                    vm.idNum.value = 0
                                    vm.listToLazy.add(vm.num + 4)
                                } else {
                                    vm.idNum.value++
                                }
                            }
                        } else {
                            vm.num = 0
                            db.setValue(vm.num)
                            vm.idNum.value = 0
                            vm.listToLazy.clear()
                            repeat(5) {
                                vm.listToLazy.add(it)
                            }
                        }

                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    modifier = Modifier.weight(1f)
                ) {
                    Image(painterResource(R.drawable.stonegame1), "")
                }
            }
        }
    }
}