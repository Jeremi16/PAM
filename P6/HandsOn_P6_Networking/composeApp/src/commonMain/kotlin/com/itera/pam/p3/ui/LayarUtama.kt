package com.itera.pam.p3.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.data.Laporan
import com.itera.pam.p3.data.belumSelesai

// ===== Bagian 3.1: KartuLaporan (Modul 3 Langkah 8) =====
// Card berisi Row; Row berisi Column (judul + lokasi/waktu) dan LabelStatus.
//
// Parameter dibuat ringkas:
//   laporan  -> wajib, data yang ditampilkan
//   ringkas  -> opsional, true = sembunyikan lokasi dan waktu
//   onKlik   -> opsional, dipanggil saat kartu diklik
//
// KartuLaporan tidak tahu apa yang terjadi saat diklik; pemanggil yang
// memutuskan (pola "bel pintu").

@Composable
fun KartuLaporan(
    laporan: Laporan,
    modifier: Modifier = Modifier,
    ringkas: Boolean = false,
    onKlik: () -> Unit = {},
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onKlik() },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = laporan.judul,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (!ringkas) {
                    // Bagian 2.2: weight(2f) lokasi, weight(1f) waktu.
                    BarisLokasi(laporan)
                }
            }
            LabelStatus(laporan)
        }
    }
}

// ===== Bagian 3.3: DaftarLaporan dengan LazyColumn (Langkah 10) =====
@Composable
fun DaftarLaporan(
    semua: List<Laporan>,
    modifier: Modifier = Modifier,
    onPilih: (Laporan) -> Unit = {},
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        // key membuat Compose mengenali laporan yang sama walau urutannya berubah.
        items(semua, key = { it.id }) { laporan ->
            KartuLaporan(laporan, onKlik = { onPilih(laporan) })
        }
    }
}

// ===== LayarUtama (Langkah terakhir: menyatukan menjadi satu layar) =====
// Scaffold menyediakan tempat untuk FAB; padding dari Scaffold diteruskan ke
// isi supaya tidak ada bagian yang tertutup.
//
// Alur data di sini sekaligus menjawab Bagian 3.2:
//   sortedByDescending { it.waktu }  -> terbaru di atas
//   filter { it.belumSelesai() }     -> buang yang sudah Selesai
//
// Filter dibuat bisa diubah (chip) supaya perbedaan "Semua" dan "Belum Selesai"
// bisa dibuktikan langsung di layar.

@Composable
fun LayarUtama(
    semua: List<Laporan>,
    modifier: Modifier = Modifier,
    judul: String = "LaporKampus",
    onLapor: () -> Unit = {},
    onPilih: (Laporan) -> Unit = {},
    onKembali: () -> Unit = {},
    onPilihLaporan: (Laporan) -> Unit = onPilih,
) {
    var hanyaBelumSelesai by remember { mutableStateOf(true) }

    val terbaru = semua.sortedByDescending { it.waktu }
    val tampil = if (hanyaBelumSelesai) terbaru.filter { it.belumSelesai() } else terbaru

    Scaffold(
        modifier = modifier.fillMaxSize(),
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onLapor,
                icon = { Icon(Icons.Default.Add, contentDescription = "Buat laporan baru") },
                text = { Text("Lapor") },
            )
        },
    ) { innerPadding ->
        val layoutDirection = LocalLayoutDirection.current
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = innerPadding.calculateStartPadding(layoutDirection),
                    end = innerPadding.calculateEndPadding(layoutDirection),
                    top = innerPadding.calculateTopPadding(),
                    bottom = innerPadding.calculateBottomPadding(),
                ),
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                Text(text = judul, style = MaterialTheme.typography.headlineMedium)
                Text(
                    text = "${tampil.size} dari ${semua.size} laporan tampil" +
                        if (hanyaBelumSelesai) " (belum Selesai, terbaru di atas)" else " (semua, terbaru di atas)",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray,
                )
                Row(
                    modifier = Modifier.padding(top = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    FilterChip(
                        selected = !hanyaBelumSelesai,
                        onClick = { hanyaBelumSelesai = false },
                        label = { Text("Semua") },
                    )
                    FilterChip(
                        selected = hanyaBelumSelesai,
                        onClick = { hanyaBelumSelesai = true },
                        label = { Text("Belum Selesai") },
                    )
                }
            }
            DaftarLaporan(
                semua = tampil,
                modifier = Modifier.weight(1f),
                onPilih = onPilihLaporan,
            )
        }
    }
}
