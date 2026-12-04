# P7 - Local Data Storage

Proyek KMP + Compose Multiplatform untuk penyimpanan lokal memakai SQLDelight.

## Isi
- `Laporan.sq`: query semua, byId, simpan, hapusSemua.
- `Catatan.sq`: tabel catatan untuk demo offline-first.
- `Preferensi.sq`: key-value jumlah aplikasi dibuka.
- `Draf.sq`: penyimpanan otomatis draf form.
- `SumberLaporanOffline`: pantau daftar sebagai Flow, segarkan snapshot secara transaksional, dan cari berdasarkan id.
- Driver SQLDelight tersedia untuk Android, Desktop (SQLite file), dan iOS.

Buka folder ini di Android Studio. Jalankan task generate SQLDelight dari Gradle untuk menghasilkan kelas Kotlin dari skema. Data Desktop disimpan dalam `catatan.db` di direktori kerja.

Nama: Jeremi Pison Efrat Sianturi · NIM: 124140195 · PAM RA
