package com.itera.pam.p3

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

// Entry point target desktop. Isinya sama dengan MainActivity di Android:
// cukup memanggil App() dari commonMain. Modul 3 menyarankan latihan dijalankan
// di desktop supaya hasilnya cepat terlihat setiap kali nilai diubah.
//
// Jalankan: ./gradlew :composeApp:run   (Windows: .\gradlew.bat :composeApp:run)

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "P3 - Dasar Compose Multiplatform - LaporKampus (Jeremi 124140195)",
    ) {
        App()
    }
}
