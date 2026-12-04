package com.itera.pam.p3.data

// Model data hasil Modul 2 (sudah ada sebelum Modul 3), dipindahkan apa adanya
// supaya semua latihan Modul 3 memakai data kelompok sendiri, bukan data
// tempelan.

// Modul 2, Langkah 1: satu laporan.
// Hanya fotoUrl yang boleh kosong (String?), kolom lain wajib terisi.
data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val fotoUrl: String?,
    val status: StatusLaporan = StatusLaporan.Baru,
    // Urutkan waktu supaya "terbaru di atas" (Bagian 3.2) punya bahan.
    // Format yyyyMMdd-HHmm agar sortedByDescending pada String ikut urut waktu.
    val waktu: String = "20260101-0000",
    val deskripsi: String = "",
)

// Modul 2, Langkah 2: status laporan memakai sealed class.
// Cabang Ditolak ada karena Modul 2 Bagian 1.2 menambahkannya; when yang
// belum menangani Ditolak akan ditolak compiler ("must be exhaustive").
sealed class StatusLaporan {
    data object Baru : StatusLaporan()
    data class Diproses(val petugas: String) : StatusLaporan()
    data class Selesai(val catatan: String) : StatusLaporan()
    data class Ditolak(val alasan: String) : StatusLaporan()
}

// Modul 2, Langkah 4: extension function menambah kemampuan tanpa mengubah class.
fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Menunggu petugas"
    is StatusLaporan.Diproses -> "Ditangani $petugas"
    is StatusLaporan.Selesai -> "Selesai: $catatan"
    is StatusLaporan.Ditolak -> "Ditolak: $alasan"
}

fun Laporan.ringkas(): String = "#$id $judul, $lokasi"

fun Laporan.adaFoto(): Boolean = fotoUrl?.isNotBlank() == true

// ===== Tambahan Modul 3 =====

// Label pendek untuk pil LabelStatus (Bagian 2.3) supaya muat di kartu.
fun StatusLaporan.labelPendek(): String = when (this) {
    StatusLaporan.Baru -> "Baru"
    is StatusLaporan.Diproses -> "Diproses"
    is StatusLaporan.Selesai -> "Selesai"
    is StatusLaporan.Ditolak -> "Ditolak"
}

// Bagian 3.2: laporan dianggap belum selesai kalau statusnya bukan Selesai.
fun Laporan.belumSelesai(): Boolean = when (status) {
    StatusLaporan.Baru, is StatusLaporan.Diproses, is StatusLaporan.Ditolak -> true
    is StatusLaporan.Selesai -> false
}

// "20260309-0840" -> "09 Mar 2026 08.40" untuk ditampilkan di BarisLokasi.
fun Laporan.waktuTampil(): String {
    if (waktu.length < 13) return waktu
    val bulan = listOf(
        "Jan", "Feb", "Mar", "Apr", "Mei", "Jun",
        "Jul", "Agu", "Sep", "Okt", "Nov", "Des",
    )
    val indexBulan = (waktu.substring(4, 6).toIntOrNull() ?: 1) - 1
    return "${waktu.substring(6, 8)} ${bulan[indexBulan.coerceIn(0, 11)]} " +
        "${waktu.substring(0, 4)} ${waktu.substring(9, 11)}.${waktu.substring(11, 13)}"
}
