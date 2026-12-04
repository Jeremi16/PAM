package com.itera.pam.p3.solusi

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// Hands-on 3: Product List - SOLUSI.
//
// Kartu berisi kotak warna (pengganti gambar), nama, dan harga. Polanya sama
// seperti KartuLaporan: Card -> Row -> (kotak gambar, Column dengan weight(1f)).
//
// Bedanya dengan forEach: daftar ini ditampilkan dengan LazyColumn, jadi hanya
// produk yang terlihat yang digambar. Untuk 3 produk hasilnya sama saja;
// bedanya baru terasa saat produknya ratusan.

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
            // Kotak warna sebagai pengganti gambar produk (belum ada Coil).
            Box(modifier = Modifier.size(80.dp).background(produk.warna))
            Column(
                modifier = Modifier
                    .padding(start = 12.dp)
                    .weight(1f),
            ) {
                Text(produk.nama)
                Text(produk.harga, color = Color.Gray)
            }
        }
    }
}

@Composable
fun Handson3ScreenSolusi() {
    Column {
        Text("forEach: daftar pendek yang jumlahnya pasti", style = MaterialTheme.typography.labelMedium)
        daftarProdukContoh.forEach { produk ->
            ProdukItem(produk)
        }
        Text(
            "LazyColumn: hanya item yang terlihat yang digambar",
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(top = 8.dp),
        )
        LazyColumn {
            items(daftarProdukContoh) { produk -> ProdukItem(produk) }
        }
    }
}
