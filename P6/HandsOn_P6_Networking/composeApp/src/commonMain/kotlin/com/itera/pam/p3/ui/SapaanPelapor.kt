package com.itera.pam.p3.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ===== Bagian 1.1: SapaanPelapor di commonMain/ui =====
// Composable pertama Modul 3 (Langkah 2). Letaknya di commonMain supaya satu
// kode ini dipakai bersama target desktop dan Android (dan iOS kalau Xcode-nya
// dijalankan di Mac).
//
// Aturan main composable function yang tampak di sini:
//  - diberi anotasi @Composable,
//  - hanya dipanggil dari composable lain,
//  - tidak mengembalikan nilai (Unit),
//  - namanya PascalCase seperti Text dan Button.
//
// Catatan import (jebakan target desktop): ukuran memakai
// androidx.compose.ui.unit.sp dan warna memakai MaterialTheme. Jangan sampai
// Android Studio mengimpor java.awt.Color atau java.awt.Font - build akan gagal
// dengan "Type mismatch: expected Color".

@Composable
fun SapaanPelapor(
    nama: String,
    modifier: Modifier = Modifier,
    jumlahLaporan: Int? = null,
) {
    Text(
        text = if (jumlahLaporan == null) {
            "Halo, $nama!"
        } else {
            "Halo, $nama! Ada $jumlahLaporan laporan menunggumu."
        },
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.primary,
        modifier = modifier.padding(vertical = 4.dp),
    )
}
