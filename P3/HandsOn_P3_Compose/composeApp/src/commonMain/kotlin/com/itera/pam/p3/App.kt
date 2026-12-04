package com.itera.pam.p3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.data.contohLaporanP3
import com.itera.pam.p3.layar.Bagian1BerpikirDeklaratif
import com.itera.pam.p3.layar.Bagian2TataLetak
import com.itera.pam.p3.layar.Bagian3KartuLazy
import com.itera.pam.p3.layar.Bagian4Handson
import com.itera.pam.p3.latihan.Handson1Screen
import com.itera.pam.p3.latihan.Handson2Screen
import com.itera.pam.p3.latihan.Handson3Screen
import com.itera.pam.p3.solusi.Handson1ScreenSolusi
import com.itera.pam.p3.solusi.Handson2ScreenSolusi
import com.itera.pam.p3.solusi.Handson3ScreenSolusi
import com.itera.pam.p3.ui.LayarUtama

// Menu sederhana berbasis state (BUKAN Navigation Component - itu materi
// Pertemuan 5) untuk berpindah antar layar latihan/solusi dan layar soal
// Modul 3 (Bagian 1 sampai 3).
//
// LayarUtama adalah layar utama aplikasi LaporKampus (dipakai untuk tangkapan
// layar README kelompok).
private enum class Screen(val label: String) {
    Menu("Menu"),
    Utama("LayarUtama"),
    Bagian1("Bagian 1 - Berpikir deklaratif"),
    Bagian2("Bagian 2 - Column, Row, Box"),
    Bagian3("Bagian 3 - KartuLaporan & LazyColumn"),
    Latihan1("Latihan 1 - ProfileCard"),
    Solusi1("Solusi 1"),
    Latihan2("Latihan 2 - Login Form"),
    Solusi2("Solusi 2"),
    Latihan3("Latihan 3 - Product List"),
    Solusi3("Solusi 3"),
}

@Composable
fun App() {
    MaterialTheme {
        var screen by remember { mutableStateOf(Screen.Menu) }

        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    // LazyColumn (Latihan 3 solusi, Bagian 3) tidak boleh berada di
                    // dalam verticalScroll, jadi layar itu tidak diberi scroll luar.
                    .then(
                        if (screen == Screen.Solusi3 || screen == Screen.Bagian3) Modifier
                        else Modifier.verticalScroll(rememberScrollState())
                    )
            ) {
                if (screen != Screen.Menu) {
                    Button(onClick = { screen = Screen.Menu }) { Text("< Kembali ke Menu") }
                }
                when (screen) {
                    Screen.Menu -> MenuUtama(onPilih = { screen = it })

                    Screen.Utama -> LayarUtama(
                        semua = contohLaporanP3,
                        modifier = Modifier.weight(1f),
                        onLapor = { },
                        onPilih = { },
                    )

                    Screen.Bagian1 -> Bagian1BerpikirDeklaratif()
                    Screen.Bagian2 -> Bagian2TataLetak()
                    Screen.Bagian3 -> Bagian3KartuLazy(modifier = Modifier.weight(1f))

                    Screen.Latihan1 -> Handson1Screen()
                    Screen.Solusi1 -> Handson1ScreenSolusi()
                    Screen.Latihan2 -> Handson2Screen()
                    Screen.Solusi2 -> Handson2ScreenSolusi()
                    Screen.Latihan3 -> Handson3Screen()
                    Screen.Solusi3 -> Handson3ScreenSolusi()
                }
            }
        }
    }
}

@Composable
private fun MenuUtama(onPilih: (Screen) -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text("P3 - Dasar Compose Multiplatform", style = MaterialTheme.typography.headlineSmall)
        Text(
            "LaporKampus - Jeremi Pison Efrat Sianturi (124140195)",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray,
        )
        HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
        Screen.entries.filter { it != Screen.Menu }.forEach { pilihan ->
            Button(
                onClick = { onPilih(pilihan) },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(pilihan.label)
            }
        }
    }
}
