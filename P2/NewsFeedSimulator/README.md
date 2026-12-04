# News Feed Simulator

**Nama:** Jeremi Pison Efrat Sianturi
**NIM:** 124140195
**Kelas PAM:** RA

Tugas praktikum Pertemuan 2 - News Feed Simulator. Aplikasi Kotlin Multiplatform + Compose
yang menampilkan daftar berita yang terus bertambah, dengan filter kategori, penanda berita
sudah dibaca, dan pengambilan detail berita secara async.

## Fitur

1. `NewsRepository.newsFeed()` - Flow yang memancarkan berita baru setiap 2 detik.
2. Filter kategori dengan `combine` pada `NewsViewModel.filteredNews`.
3. Transformasi judul menjadi format `[KATEGORI] Judul berita`.
4. `readCount` - StateFlow yang menghitung jumlah berita yang sudah dibaca.
5. `fetchDetail()` - coroutine async (delay 800 ms) untuk mengambil isi berita.

## Screenshot

![Screenshot News Feed](screenshotpertemuan2.png)
