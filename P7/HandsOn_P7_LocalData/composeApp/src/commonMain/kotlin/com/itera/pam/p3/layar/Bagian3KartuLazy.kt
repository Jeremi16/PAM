package com.itera.pam.p3.layar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.data.belumSelesai
import com.itera.pam.p3.data.contohLaporanP3
import com.itera.pam.p3.data.laporanBanyak
import com.itera.pam.p3.latihan.contohRepeatBawaan
import com.itera.pam.p3.latihan.ulangiKeList
import com.itera.pam.p3.ui.BandingkanDaftar
import com.itera.pam.p3.ui.KartuLaporan

// ===== Bagian 3: KartuLaporan dan LazyColumn =====
// Semua bagian modul yang sudah dipelajari disatukan di sini. LayarUtama
// (menu "LayarUtama") memakai komponen yang sama dan dipakai untuk tangkapan
// layar README kelompok.

@Composable
fun Bagian3KartuLazy(modifier: Modifier = Modifier) {
    var diklik by remember { mutableStateOf("-") }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        // 3.1 KartuLaporan dipakai tiga cara.
        Text("3.1 KartuLaporan - tiga cara pakai", style = MaterialTheme.typography.titleSmall)
        Text("1) tanpa parameter opsional", style = MaterialTheme.typography.labelMedium)
        KartuLaporan(laporan = contohLaporanP3[0])
        Text("2) ringkas = true", style = MaterialTheme.typography.labelMedium)
        KartuLaporan(laporan = contohLaporanP3[0], ringkas = true)
        Text("3) dengan onKlik", style = MaterialTheme.typography.labelMedium)
        KartuLaporan(
            laporan = contohLaporanP3[0],
            onKlik = { diklik = "Kartu #${contohLaporanP3[0].id} diklik" },
        )
        Text("onKlik terakhir: $diklik", style = MaterialTheme.typography.bodySmall, color = Color.Gray)

        // 3.2 Hanya yang belum Selesai, terbaru di atas.
        Text("3.2 Hanya belum Selesai, terbaru di atas", style = MaterialTheme.typography.titleSmall)
        KotakKode("semua.sortedByDescending { it.waktu }.filter { it.belumSelesai() }")
        contohLaporanP3
            .sortedByDescending { it.waktu }
            .filter { it.belumSelesai() }
            .forEach { laporan ->
                KartuLaporan(laporan)
            }

        // 3.3 200 laporan: Column + forEach vs LazyColumn.
        Text("3.3 200 laporan: LazyColumn vs Column + forEach", style = MaterialTheme.typography.titleSmall)
        KotakPenjelasan(
            judul = "Yang diamati",
            isi = "Pilih LazyColumn atau Column, lalu gulir cepat. LazyColumn hanya " +
                "menggambar kartu yang terlihat; Column + forEach menggambar ke-200 " +
                "kartu sekaligus.",
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(360.dp),
        ) {
            BandingkanDaftar(semua = laporanBanyak)
        }

        // 3.4 ulangi() versi sendiri.
        Text("3.4 ulangi(kali, aksi: (Int) -> Unit)", style = MaterialTheme.typography.titleSmall)
        KotakOutput(baris = ulangiKeList(3) { i -> "ulangi: Laporan ke-$i" })
        KotakOutput(baris = contohRepeatBawaan(3).map { "bawaan: $it" })
    }
}

@Composable
private fun KotakKode(isi: String) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
        Text(
            text = isi,
            modifier = Modifier.padding(12.dp),
            style = MaterialTheme.typography.bodySmall,
            fontFamily = FontFamily.Monospace,
        )
    }
}

@Composable
private fun KotakOutput(baris: List<String>) {
    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E))) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            baris.forEach { teks ->
                Text(text = teks, color = Color(0xFFB5EAD7), fontFamily = FontFamily.Monospace)
            }
        }
    }
}

// Bagian 3.2 versi ringkas untuk disebut di README: daftar judul saja.
@Composable
fun DaftarJudulBelumSelesai(modifier: Modifier = Modifier) {
    Row(modifier = modifier.fillMaxWidth()) {
        Text(
            text = contohLaporanP3
                .sortedByDescending { it.waktu }
                .filter { it.belumSelesai() }
                .joinToString(" | ") { it.judul },
            style = MaterialTheme.typography.bodySmall,
        )
    }
}
