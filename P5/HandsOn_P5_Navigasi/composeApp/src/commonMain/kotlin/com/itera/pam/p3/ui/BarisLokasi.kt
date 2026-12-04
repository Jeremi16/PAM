package com.itera.pam.p3.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.data.Laporan
import com.itera.pam.p3.data.waktuTampil

// ===== Bagian 2.2: BarisLokasi dan weight =====
//
// Row menyusun anak dari kiri ke kanan; weight membagi SISA ruang Row.
//
//  Tanpa weight      : ketiga anak selebar isinya, menempel di kiri, ruang
//                      kosong menganggur di kanan.
//  weight(2f) lokasi + weight(1f) waktu (yang diminta tugas):
//                      sisa ruang dibagi 2:1. Kotak lokasi dua kali lebih lebar
//                      daripada kotak waktu, sehingga lokasi panjang punya ruang
//                      lebih dulu sebelum dipotong elipsis, dan waktu tetap
//                      rapi di ujung kanan dengan lebar yang cukup.
//  weight(1f) + weight(1f): sisa ruang dibagi rata, waktu mendapat lebih banyak
//                      ruang daripada yang dibutuhkan teksnya.

@Composable
fun BarisLokasi(
    lokasi: String,
    waktu: String,
    modifier: Modifier = Modifier,
    weightLokasi: Float = 2f,
    weightWaktu: Float = 1f,
) {
    androidx.compose.foundation.layout.Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // Ikon hiasan: teks lokasi di sebelahnya sudah menjelaskan isinya,
        // jadi contentDescription = null supaya tidak dibacakan dua kali.
        Icon(imageVector = Icons.Default.Place, contentDescription = null, tint = Color.Gray)
        Text(
            text = lokasi,
            modifier = Modifier
                .padding(horizontal = 8.dp)
                .weight(weightLokasi),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            text = waktu,
            color = Color.Gray,
            modifier = Modifier.weight(weightWaktu),
        )
    }
}

@Composable
fun BarisLokasi(laporan: Laporan, modifier: Modifier = Modifier) {
    BarisLokasi(lokasi = laporan.lokasi, waktu = laporan.waktuTampil(), modifier = modifier)
}

// Tiga variasi bertumpuk untuk dibandingkan di layar Bagian 2.2.
@Composable
fun DemoWeight(modifier: Modifier = Modifier) {
    val lokasiPanjang = "Perpustakaan Pusat Lantai 3 Ruang Baca"
    Column(modifier = modifier.fillMaxWidth()) {
        LabelDemo("Tanpa weight (menempel kiri)")
        KotakDemo(Color(0xFFF5F5F5)) {
            androidx.compose.foundation.layout.Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(Icons.Default.Place, contentDescription = null, tint = Color.Gray)
                Text(lokasiPanjang, modifier = Modifier.padding(horizontal = 8.dp))
                Text("09 Mar 2026 08.10", color = Color.Gray)
            }
        }

        LabelDemo("weight(2f) lokasi + weight(1f) waktu")
        KotakDemo(Color(0xFFE8F5E9)) {
            BarisLokasi(lokasi = lokasiPanjang, waktu = "09 Mar 2026 08.10")
        }

        LabelDemo("weight(1f) + weight(1f) (pembanding)")
        KotakDemo(Color(0xFFFFF8E1)) {
            BarisLokasi(
                lokasi = lokasiPanjang,
                waktu = "09 Mar 2026 08.10",
                weightLokasi = 1f,
            )
        }
    }
}

@Composable
private fun LabelDemo(teks: String) {
    Text(
        text = teks,
        color = MaterialTheme.colorScheme.primary,
        style = MaterialTheme.typography.labelMedium,
        modifier = Modifier.padding(top = 12.dp, bottom = 4.dp),
    )
}

@Composable
private fun KotakDemo(warna: Color, isi: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(warna)
            .padding(8.dp),
    ) {
        isi()
    }
}
