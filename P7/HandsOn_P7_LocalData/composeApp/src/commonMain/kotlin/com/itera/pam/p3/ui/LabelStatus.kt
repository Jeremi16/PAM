package com.itera.pam.p3.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.itera.pam.p3.data.Laporan
import com.itera.pam.p3.data.StatusLaporan
import com.itera.pam.p3.data.labelPendek

// ===== Bagian 2.3: LabelStatus dan FotoLaporan (Modul 3 Langkah 5) =====
//
// LabelStatus: Text dengan background berwarna, sudut membulat 50% (jadi
// berbentuk pil), dan padding 12dp x 4dp. Warna dipilih dari when pada sealed
// class StatusLaporan.
//
// FotoLaporan: Box berisi dua anak yang ditumpuk.
//  - Urutan asli (foto dulu, label belakangan): label digambar PALING ATAS,
//    jadi terlihat di pojok kanan atas foto.
//  - Urutan ditukar (label dulu, foto belakangan): FotoAtauKosong memakai
//    fillMaxSize() sehingga menutup seluruh Box dan digambar paling atas,
//    akibatnya label HILANG tertutup.
//  Inilah bukti bahwa urutan anak Box = urutan lapisan gambar.

private fun warnaStatus(status: StatusLaporan): Color = when (status) {
    is StatusLaporan.Baru -> Color(0xFFFFE2D6)
    is StatusLaporan.Diproses -> Color(0xFFFFE6DC)
    is StatusLaporan.Selesai -> Color(0xFFDCEFD6)
    is StatusLaporan.Ditolak -> Color(0xFFF6D5D5)
}

@Composable
fun LabelStatus(status: StatusLaporan, modifier: Modifier = Modifier) {
    Text(
        text = status.labelPendek(),
        fontSize = 12.sp,
        modifier = modifier
            .background(warnaStatus(status), RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 4.dp),
    )
}

@Composable
fun LabelStatus(laporan: Laporan, modifier: Modifier = Modifier) {
    LabelStatus(status = laporan.status, modifier = modifier)
}

@Composable
fun FotoAtauKosong(url: String?, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFFFEDE1)),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = if (url == null) "Belum ada foto" else "Foto tersedia",
            color = Color.Gray,
        )
    }
}

@Composable
fun FotoLaporan(
    laporan: Laporan,
    modifier: Modifier = Modifier,
    labelDiAtas: Boolean = true,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(160.dp),
        contentAlignment = Alignment.TopEnd,
    ) {
        if (labelDiAtas) {
            FotoAtauKosong(laporan.fotoUrl)                 // anak 1: latar
            LabelStatus(laporan, Modifier.padding(8.dp))     // anak 2: lapisan atas
        } else {
            LabelStatus(laporan, Modifier.padding(8.dp))     // anak 1: tertutup
            FotoAtauKosong(laporan.fotoUrl)                 // anak 2: menutupi semua
        }
    }
}

// ===== Bagian 2.4: urutan padding dan background =====
// padding(16.dp).background(...).padding(8.dp)
//   padding pertama -> jarak DI LUAR warna (transparan, latar Box terlihat)
//   background      -> kotak warna pada sisa ruang
//   padding kedua   -> jarak DI DALAM warna (teks menjauh dari tepi warna)
// Pembanding `background().padding(16).padding(8)` membuat warna menempel ke
// tepi Box karena tidak ada padding di depannya.

@Composable
fun KotakPaddingDemo(
    modifier: Modifier = Modifier,
    urutanAsli: Boolean = true,
) {
    val modifikasiTeks = Modifier
        .fillMaxWidth()
        .background(Color.White)
        .then(
            if (urutanAsli) {
                Modifier
                    .padding(16.dp)
                    .background(Color(0xFFFFE082))
                    .padding(8.dp)
            } else {
                Modifier
                    .background(Color(0xFFFFE082))
                    .padding(16.dp)
                    .padding(8.dp)
            }
        )

    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = if (urutanAsli) {
                "padding(16).background().padding(8)"
            } else {
                "background().padding(16).padding(8)"
            },
            style = MaterialTheme.typography.labelMedium,
            color = Color.Gray,
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFBDBDBD)) // latar abu-abu supaya jarak luar terlihat
                .padding(vertical = 8.dp),
        ) {
            Text(
                text = "Teks di dalam kotak. Dengan urutan yang benar, teks tidak menyentuh tepi warna.",
                modifier = modifikasiTeks,
            )
        }
    }
}
