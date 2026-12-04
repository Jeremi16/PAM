package com.itera.pam.p3.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

// Sumber data palsu dari Modul 2. Dipakai Modul 3 sebagai bahan latihan
// supaya layar sudah memakai kode kelompok sendiri, bukan data tempelan.

suspend fun ambilLaporan(id: Int): Laporan {
    delay(1000)
    return contohLaporanP3.firstOrNull { it.id == id } ?: contohLaporan(id)
}

fun contohLaporan(id: Int) = Laporan(id, "Proyektor mati", "GKU 1 R201", null)

class SumberLaporanPalsu {
    fun pantau(id: Int): Flow<Laporan> = flow {
        // Memancarkan tiga status lewat copy(status = ...)
        var laporan = contohLaporan(id)
        emit(laporan)
        delay(1500)
        laporan = laporan.copy(status = StatusLaporan.Diproses("Pak Joko"))
        emit(laporan)
        delay(2000)
        laporan = laporan.copy(status = StatusLaporan.Selesai("Lampu proyektor diganti"))
        emit(laporan)
    }
}

// Tiga laporan contoh dari Modul 3 halaman 7-8 (data yang sama yang dipakai
// LayarDaftar dan KartuLaporan di modul), ditambah dua laporan lain supaya
// filter "belum Selesai" punya sesuatu untuk dibuang.
val contohLaporanP3 = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null, StatusLaporan.Baru, "20260309-0810"),
    Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko"), "20260309-0925"),
    Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Keran diganti"), "20260308-1410"),
    Laporan(4, "Lampu koridor redup", "Labkom 3", null, StatusLaporan.Baru, "20260311-0740"),
    Laporan(5, "Kursi patah", "GKU 1 R102", null, StatusLaporan.Ditolak("Sudah dilaporkan"), "20260307-1030"),
)

// Bagian 3.3: 200 laporan palsu untuk membandingkan Column + forEach dengan
// LazyColumn. String.format("%02d") tidak tersedia di semua target KMP, jadi
// jam dan menit dirakit dengan padStart.
val laporanBanyak: List<Laporan> = List(200) { i ->
    val id = 200 - i
    val hari = (id % 28 + 1).toString().padStart(2, '0')
    val jam = (id % 24).toString().padStart(2, '0')
    val menit = (id * 7 % 60).toString().padStart(2, '0')
    Laporan(
        id = id,
        judul = "Laporan ke-$id",
        lokasi = "GKU ${id % 3 + 1} R${100 + id % 7}",
        fotoUrl = null,
        status = when (id % 4) {
            0 -> StatusLaporan.Selesai("Beres")
            1 -> StatusLaporan.Diproses("Pak Joko")
            2 -> StatusLaporan.Baru
            else -> StatusLaporan.Ditolak("Bukan aset kampus")
        },
        waktu = "202603$hari-$jam$menit",
    )
}
