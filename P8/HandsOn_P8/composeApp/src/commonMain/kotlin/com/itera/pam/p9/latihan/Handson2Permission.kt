package com.itera.pam.p9.latihan

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.itera.pam.p9.hasCameraPermission

@Composable
fun Handson2Screen() {
    Text("Hands-on 2: izin kamera")
    Text(if (hasCameraPermission()) "Izin kamera diberikan" else "Izin kamera belum diberikan")
    Text("Status diperiksa saat layar dibuka. Untuk meminta izin, gunakan demo kamera Android.")
    Button(onClick = {}) { Text("Periksa status (buka ulang layar)") }
}
