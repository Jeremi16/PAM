package com.itera.pam.p3.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Hands-on 2: Login Form - SOLUSI.
//
// Jawaban Masalah Pertemuan 4:
// 1) Form tidak mau diketik kalau nilainya ditulis seperti
//      OutlinedTextField(value = "", onValueChange = { })
//    karena state tidak pernah berubah, Compose selalu menggambar ulang string
//    kosong. Yang benar: simpan di state, lalu ubah di onValueChange.
// 2) Isi form hilang saat layar diputar karena remember hanya hidup selama
//    composable ada di pohon. Saat rotasi, Activity dibuat ulang dan state
//    di-reset. rememberSaveable menyimpan nilai ke Bundle dan memulihkannya.
//
// Catatan: di bawah memakai rememberSaveable (bukan remember) supaya isian
// bertahan saat rotasi - bisa dibuktikan dengan memutar emulator.

@Composable
fun LoginForm(onLogin: (String, String) -> Unit) {
    var username by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("Login", fontSize = 24.sp)
        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Username") },
        )
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
        )
        Button(onClick = { onLogin(username, password) }) { Text("Login") }
    }
}

@Composable
fun Handson2ScreenSolusi() {
    LoginForm(onLogin = { username, _ -> println("Login sebagai $username") })
}
