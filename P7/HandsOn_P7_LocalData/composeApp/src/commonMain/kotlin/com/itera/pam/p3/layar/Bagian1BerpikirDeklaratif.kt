package com.itera.pam.p3.layar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.itera.pam.p3.getPlatformName
import com.itera.pam.p3.ui.SapaanPelapor
import com.itera.pam.p3.ui.TombolAksi

// ===== Bagian 1: Berpikir Deklaratif dan Composable =====

// 1.2 - memanggil composable dari fungsi biasa.
//
// Kalau baris di dalam `tampilkanSapaanBiasa` diaktifkan (tanpa @Composable),
// build GAGAL dengan pesan:
//
//   e: .../layar/Bagian1BerpikirDeklaratif.kt:NN:NN Composable invocations can
//   only happen from the context of a @Composable function
//
// Artinya: fungsi yang TIDAK diberi @Composable tidak boleh memanggil fungsi
// @Composable. Composable hanya bisa berjalan di dalam context Compose (ada
// Composition yang mengatur kapan dipanggil ulang dan di mana hasilnya
// diletakkan). Fungsi biasa dipanggil di luar konteks itu.
//
// PERBAIKAN: beri anotasi @Composable pada pemanggilnya, lalu pastikan pemanggil
// itu juga dipanggil dari composable. Error ini "menular ke atas" sampai ketemu
// pemanggil composable atau entry point (setContent { } / Window { }).

@Composable
private fun tampilkanSapaan(nama: String) {
    // Sebelum diperbaiki, baris ini ada di fungsi biasa dan build gagal:
    //   SapaanPelapor(nama = nama)
    SapaanPelapor(nama = nama)
}

@Composable
fun Bagian1BerpikirDeklaratif(modifier: Modifier = Modifier) {
    var diklik by remember { mutableStateOf("belum ada") }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text("1.1 SapaanPelapor di commonMain/ui", style = MaterialTheme.typography.titleSmall)
        SapaanPelapor(nama = "Jeremi", jumlahLaporan = 3)
        Text(
            "Platform sekarang: ${getPlatformName()}",
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray,
        )

        Text("1.2 Dipanggil dari fungsi lain yang @Composable", style = MaterialTheme.typography.titleSmall)
        tampilkanSapaan("Rina")
        KotakPenjelasan(
            judul = "Pesan error asli",
            isi = "Composable invocations can only happen from the context of a " +
                "@Composable function. Obatnya: anotasi @Composable pada pemanggilnya " +
                "dan pastikan pemanggil itu juga composable.",
        )

        Text("1.3 TombolAksi: Button, OutlinedButton, TextButton", style = MaterialTheme.typography.titleSmall)
        TombolAksi(
            onKirim = { diklik = "Kirim laporan" },
            onSimpanDraf = { diklik = "Simpan draf" },
            onBatal = { diklik = "Batal" },
        )
        Text(
            text = "Tombol terakhir diklik: $diklik",
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray,
        )

        Text("1.4 contentDescription tiga ikon LaporKampus", style = MaterialTheme.typography.titleSmall)
        ContentDescriptionContoh()
    }
}

@Composable
fun KotakPenjelasan(judul: String, isi: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFFF6E0), MaterialTheme.shapes.small)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(text = judul, style = MaterialTheme.typography.labelLarge)
        Text(
            text = isi,
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF5A4A1A),
        )
    }
}

// 1.4 - contentDescription yang tepat untuk tiga ikon di aplikasi kelompok.
//
// Aturan modul: contentDescription dibaca pembaca layar (TalkBack/VoiceOver)
// untuk pengguna tunanetra. Isinya ARTI gambar, bukan nama gambarnya. Kalau
// ikon hanya hiasan dan sudah ada teksnya, isi null agar tidak dibacakan dua kali.
//
// 1. Ikon tambah (FAB "Lapor")
//    SEBELUM: "plus"   -> dibaca "plus, tombol"
//    SESUDAH: "Buat laporan baru" -> pembaca layar tahu AKIBAT menekan tombol.
// 2. Ikon peringatan (prioritas tinggi di kartu laporan)
//    SEBELUM: "warning" -> dibaca "warning"
//    SESUDAH: "Prioritas tinggi" -> ini informasi, yang penting artinya.
// 3. Ikon orang (avatar pelapor di kartu laporan)
//    SEBELUM: "icon" -> tidak informatif
//    SESUDAH: null, karena nama pelapor sudah tertulis sebagai teks di sebelahnya.

@Composable
private fun ContentDescriptionContoh() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        BarisIkon(
            ikon = {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Buat laporan baru",
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary)
                        .padding(8.dp),
                    tint = MaterialTheme.colorScheme.onPrimary,
                )
            },
            keterangan = "FAB: \"Buat laporan baru\" (aksi)",
        )
        BarisIkon(
            ikon = {
                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = "Prioritas tinggi",
                    tint = Color(0xFFB3261E),
                )
            },
            keterangan = "Peringatan: \"Prioritas tinggi\" (informasi)",
        )
        BarisIkon(
            ikon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    tint = Color.Gray,
                )
            },
            keterangan = "Avatar: null, nama pelapor sudah ada di teks",
        )
    }
}

@Composable
private fun BarisIkon(
    ikon: @Composable () -> Unit,
    keterangan: String,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        ikon()
        Text(
            text = keterangan,
            modifier = Modifier.weight(1f),
            fontSize = 12.sp,
            color = Color.Gray,
        )
    }
}
