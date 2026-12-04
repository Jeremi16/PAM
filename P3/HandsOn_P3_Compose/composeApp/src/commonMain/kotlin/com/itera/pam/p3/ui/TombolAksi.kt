package com.itera.pam.p3.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// ===== Bagian 1.3: TombolAksi =====
// Satu composable berisi tiga jenis tombol Material 3 (Modul 3 Langkah 7):
//
//   Button         -> aksi utama   ("Kirim laporan")
//   OutlinedButton -> aksi kedua   ("Simpan draf")
//   TextButton     -> aksi ringan  ("Batal")
//
// Satu layar sebaiknya hanya punya satu aksi utama. Tombol tidak tahu apa yang
// terjadi setelah diklik: ia hanya memanggil lambda yang dikirim pemanggil
// (pola "bel pintu" di Langkah 8).

@Composable
fun TombolAksi(
    modifier: Modifier = Modifier,
    teksUtama: String = "Kirim laporan",
    teksKedua: String = "Simpan draf",
    teksRingan: String = "Batal",
    onKirim: () -> Unit = {},
    onSimpanDraf: () -> Unit = {},
    onBatal: () -> Unit = {},
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Button(onClick = onKirim) { Text(teksUtama) }
        OutlinedButton(onClick = onSimpanDraf) { Text(teksKedua) }
        TextButton(onClick = onBatal) { Text(teksRingan) }
    }
}
