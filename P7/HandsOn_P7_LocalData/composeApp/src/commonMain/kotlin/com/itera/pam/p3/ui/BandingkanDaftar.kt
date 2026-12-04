package com.itera.pam.p3.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.data.Laporan

// ===== Bagian 3.3: Column + forEach vs LazyColumn (200 laporan) =====
// Dua daftar berisi data yang sama:
//  - LazyColumn: hanya kartu yang terlihat yang digambar, slot dipakai ulang.
//  - Column + forEach di dalam verticalScroll: ke-200 kartu digambar sekaligus,
//    termasuk yang tidak terlihat (ada jeda saat dibuka dan saat digulir).

@Composable
fun BandingkanDaftar(
    semua: List<Laporan>,
    modifier: Modifier = Modifier,
) {
    var pakaiLazy by remember { mutableStateOf(true) }

    Column(modifier = modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
            Text(
                text = if (pakaiLazy) "LazyColumn" else "Column + forEach",
                style = MaterialTheme.typography.titleMedium,
            )
            Text(
                text = "${semua.size} laporan",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray,
            )
            Row(
                modifier = Modifier.padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                FilterChip(
                    selected = pakaiLazy,
                    onClick = { pakaiLazy = true },
                    label = { Text("LazyColumn") },
                )
                FilterChip(
                    selected = !pakaiLazy,
                    onClick = { pakaiLazy = false },
                    label = { Text("Column") },
                )
            }
        }

        if (pakaiLazy) {
            DaftarLaporan(semua = semua, modifier = Modifier.weight(1f))
        } else {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                semua.forEach { laporan ->
                    KartuLaporan(laporan)
                }
            }
        }
    }
}
