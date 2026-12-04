package com.itera.pam.p3.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.data.Laporan

// ===== Bagian 2.1: LayarDaftar dengan tiga arrangement =====
// Isi LayarDaftar sama persis (judul, keterangan, tiga kartu judul). Yang
// berubah hanya verticalArrangement, jadi perbedaan yang terlihat murni akibat
// nilai arrangement:
//
//  spacedBy(12.dp) -> jarak TETAP 12dp di antara anak, sisa ruang menganggur di bawah.
//  SpaceBetween    -> sisa ruang dibagi rata: anak pertama menempel di atas,
//                     anak terakhir menempel di bawah.
//  Center          -> semua anak dikumpulkan di tengah secara vertikal.

enum class GayaArrangement(val label: String) {
    SpacedBy("spacedBy(12.dp)"),
    SpaceBetween("SpaceBetween"),
    Center("Center"),
}

@Composable
fun LayarDaftar(
    semua: List<Laporan>,
    modifier: Modifier = Modifier,
    gaya: GayaArrangement = GayaArrangement.SpacedBy,
) {
    val arrangement = when (gaya) {
        GayaArrangement.SpacedBy -> Arrangement.spacedBy(12.dp)
        GayaArrangement.SpaceBetween -> Arrangement.SpaceBetween
        GayaArrangement.Center -> Arrangement.Center
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = arrangement,
    ) {
        Text("LaporKampus", style = androidx.compose.material3.MaterialTheme.typography.headlineMedium)
        Text("${semua.size} laporan aktif")
        semua.take(3).forEach { laporan ->
            KotakJudul(laporan.judul)
        }
        // Penanda supaya beda SpaceBetween dan Center jelas di tangkapan layar.
        Text("ujung bawah layar", style = androidx.compose.material3.MaterialTheme.typography.bodySmall)
    }
}

// Pemilih arrangement untuk uji coba langsung di aplikasi
// ("ubah satu nilai, jalankan, lalu amati").
@Composable
fun PemilihArrangement(
    dipilih: GayaArrangement,
    onPilih: (GayaArrangement) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.padding(vertical = 4.dp)) {
        ArrangementChips(dipilih, onPilih)
    }
}

@Composable
fun ArrangementChips(
    dipilih: GayaArrangement,
    onPilih: (GayaArrangement) -> Unit,
) {
    androidx.compose.foundation.layout.Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        GayaArrangement.entries.forEach { pilihan ->
            FilterChip(
                selected = dipilih == pilihan,
                onClick = { onPilih(pilihan) },
                label = { Text(pilihan.label) },
            )
        }
    }
}
