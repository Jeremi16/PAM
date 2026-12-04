package com.itera.pam.p3.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.data.ALAMAT_API
import com.itera.pam.p3.data.ApiLaporan
import com.itera.pam.p3.data.LaporanUiState
import com.itera.pam.p3.data.SumberLaporanJaringan
import kotlinx.coroutines.CancellationException

@Composable
fun HttpRestDemo() {
    var status by remember { mutableStateOf("Memeriksa respons HTTP…") }
    LaunchedEffect(Unit) {
        val api = ApiLaporan()
        status = try {
            val semua = api.semua()
            val satu = api.satu(1)
            val notFound = runCatching { api.satu(999) }.exceptionOrNull()
            val terkirim = api.kirim(com.itera.pam.p3.data.LaporanBaruDto(title = "Tes PAM", body = "Tes POST"))
            "GET /posts: ${semua.size} item; GET /posts/1: ${satu.id}; " +
                "GET /posts/999: ${notFound?.message ?: "cek status di Network"}; POST /posts: ${terkirim.id}"
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            "Permintaan gagal: ${e.message}"
        } finally {
            api.close()
        }
    }
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("HTTP, REST, dan Status")
        Text("API latihan: $ALAMAT_API")
        Text("GET /posts · GET /posts/{id} · POST /posts")
        Text(status)
        Text("Kode status bisa dilihat di DevTools > Network atau curl -i.")
    }
}

@Composable
fun UjiKeadaanJaringan() {
    val sumber = remember { SumberLaporanJaringan() }
    var state by remember { mutableStateOf<LaporanUiState>(LaporanUiState.Loading) }
    LaunchedEffect(Unit) { state = sumber.muat() }
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Uji Loading / Success / Kosong / Error")
        when (val s = state) {
            LaporanUiState.Loading -> Text("Memuat…")
            is LaporanUiState.Success -> Text("Success: ${s.laporan.size} laporan")
            LaporanUiState.Kosong -> Text("Belum ada laporan.")
            is LaporanUiState.Error -> {
                Text(s.message)
                Button(onClick = { state = LaporanUiState.Loading; /* lihat README untuk uji layar utama */ }) { Text("Coba lagi") }
            }
        }
    }
}
