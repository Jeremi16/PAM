package com.itera.pam.p3.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Hands-on 2: Login Form (Modul 3 Latihan mandiri, Compose 2 - boleh dikerjakan
// kalau waktu tersisa).
// Tugas: buat LoginForm(onLogin) dengan field username, field password yang
// tersembunyi, dan tombol Login yang memanggil onLogin(username, password).
//
// Sekalian ini "ramalan" Masalah Pertemuan 4:
//  - form tidak mau diketik kalau `value` tidak pernah diubah di onValueChange,
//  - isinya hilang saat layar diputar kalau state hanya memakai remember.
//
// Sudah selesai? Bandingkan dengan solusi/Handson2Solusi.kt.

@Composable
fun LoginForm(onLogin: (String, String) -> Unit) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // TODO 1: Text judul "Login"
        // TODO 2: OutlinedTextField untuk username:
        //         value = username, onValueChange = { username = it },
        //         label = { Text("Username") }
        // TODO 3: OutlinedTextField untuk password, tambahkan
        //         visualTransformation = PasswordVisualTransformation()
        //         (import androidx.compose.ui.text.input.PasswordVisualTransformation)
        // TODO 4: Button "Login" dengan onClick = { onLogin(username, password) }
    }
}

@Composable
fun Handson2Screen() {
    LoginForm(onLogin = { username, _ -> println("Login sebagai $username") })
}
