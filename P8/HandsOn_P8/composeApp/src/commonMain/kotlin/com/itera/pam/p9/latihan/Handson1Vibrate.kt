package com.itera.pam.p9.latihan

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.itera.pam.p9.vibrate

@Composable
fun Handson1Screen() {
    Text("Hands-on 1: expect/actual")
    Text("Android dan iOS memakai haptics; desktop mencatat log.")
    Button(onClick = ::vibrate) { Text("Getar") }
}
