package com.itera.pam.p3.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.data.label
import com.itera.pam.p3.viewmodel.DetailUiState
import com.itera.pam.p3.viewmodel.DetailViewModel

@Composable
fun LayarDetail(vm: DetailViewModel, kembali: () -> Unit, modifier: Modifier = Modifier) {
    val state by vm.uiState.collectAsState()
    Column(modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Button(onClick = kembali) { Text("Kembali") }
        when (val detail = state) {
            DetailUiState.Memuat -> Text("Memuat laporan…")
            is DetailUiState.Ada -> {
                Text("Detail laporan #${detail.laporan.id}", style = MaterialTheme.typography.headlineSmall)
                Text(detail.laporan.judul, style = MaterialTheme.typography.titleLarge)
                Text("Lokasi: ${detail.laporan.lokasi}")
                Text("Status: ${detail.laporan.status.label()}")
                Text(detail.laporan.deskripsi)
            }
            DetailUiState.TidakDitemukan -> Text("Laporan tidak ditemukan.", color = MaterialTheme.colorScheme.error)
        }
    }
}
