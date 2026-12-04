package com.itera.pam.p3.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// Kotak judul sederhana untuk isi LayarDaftar (Bagian 2.1).
// Nanti di Langkah 8 modul, baris ini diganti dengan KartuLaporan.

@Composable
fun KotakJudul(judul: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFFE3F2FD))
            .padding(16.dp),
        contentAlignment = Alignment.CenterStart,
    ) {
        Text(judul)
    }
}
