package com.itera.pam.p3.latihan

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight

// Hands-on 3: Product List (Modul 3 Latihan mandiri, Compose 3)
// Tugas: tampilkan daftar produk (kotak warna sebagai pengganti gambar, nama,
// dan harga) memakai Card + Row + Column, lalu ulangi untuk semua produk.
//
// Polanya mirip KartuLaporan di Langkah 8. Setelah selesai, coba ganti
// forEach dengan LazyColumn dan jelaskan bedanya.
//
// Sudah selesai? Bandingkan dengan solusi/Handson3Solusi.kt.

data class Produk(val nama: String, val harga: String, val warna: Color)

val daftarProdukContoh = listOf(
    Produk("Mouse Wireless", "Rp 75.000", Color(0xFF009688)),
    Produk("Keyboard Mechanical", "Rp 450.000", Color(0xFF9C27B0)),
    Produk("Monitor 24 inch", "Rp 1.500.000", Color(0xFF4CAF50)),
)

@Composable
fun ProdukItem(produk: Produk) {
    Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // Kotak warna sebagai pengganti gambar produk.
            Box(modifier = Modifier.size(80.dp).background(produk.warna))
            Column(modifier = Modifier.padding(start = 12.dp).weight(1f)) {
                Text(produk.nama, fontWeight = FontWeight.Bold)
                Text(produk.harga, color = Color.Gray)
            }
        }
    }
}

@Composable
fun Handson3Screen() {
    LazyColumn {
        items(daftarProdukContoh) { produk ->
            ProdukItem(produk)
        }
    }
}
