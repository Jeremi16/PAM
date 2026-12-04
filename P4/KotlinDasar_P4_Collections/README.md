# Kotlin Dasar P4 - Collections and co. (Hands-on 1)

Proyek Kotlin/JVM untuk hands-on 1 materi Kotlin Dasar P4 Collections
(Pertemuan 4 - IF25-22017 Pengembangan Aplikasi Mobile, ITERA).

- **Nama:** Jeremi Pison Efrat Sianturi
- **NIM:** 124140195

## Cara Menjalankan

1. Buka folder `KotlinDasar_P4_Collections` di Android Studio, tunggu Gradle sync.
2. Buka `handson1-latihan/src/main/kotlin/Latihan.kt`, lalu klik tombol Run di sebelah `fun main()`.
3. Dari terminal: `.\gradlew.bat :handson1-latihan:run`.

## Hands-on 1 - Transformasi Collection

**Soal:** dari daftar `Product(nama, harga, stok)`, tampilkan **nama** produk yang harganya di
atas batas tertentu, terurut dari yang termurah.

**Konsep:** `filter`, `sortedBy`, `map`.

```kotlin
fun produkDiAtasHarga(produk: List<Product>, minHarga: Int): List<String> =
    produk
        .filter { it.harga > minHarga }   // 1. saring harga di atas batas
        .sortedBy { it.harga }            // 2. urutkan dari yang termurah
        .map { it.nama }                  // 3. ambil namanya saja
```

Keluaran untuk batas Rp100.000:

```
Produk dengan harga di atas Rp100.000 (termurah dulu):
[Laptop Stand, Webcam HD, Keyboard Mechanical, Monitor 24 inch]

Jumlah katalog asli tetap: 6
```

Kenapa urutannya begitu:

1. `filter` dijalankan pertama supaya pengurutan hanya bekerja pada data yang lolos, bukan
   pada seluruh katalog.
2. `sortedBy` dijalankan sebelum `map`, karena setelah dipetakan ke `String` informasi harga
   sudah hilang dan tidak bisa diurutkan lagi.
3. `map` terakhir hanya mengambil nama, sesuai soal.

Semua fungsi di atas membuat list **baru**; `katalog` asli tidak berubah.

## TODOs

Lihat bagian "TODO untuk kamu" di akhir `Latihan.kt`: alasan urutan `filter`/`sortedBy`/`map`,
dan percobaan mengganti batas harga menjadi Rp50.000.

## Troubleshooting

| Error | Penyebab | Solusi |
| --- | --- | --- |
| Hasil kosong / `emptyList()` | `filter` dibalik (`<` bukan `>`) | Periksa operator perbandingan |
| Hasil urut terbalik | Memakai `sortedByDescending` | Soal meminta termurah dulu, pakai `sortedBy` |
| Hasil berisi `Product(...)` bukan nama | Lupa `map { it.nama }` | Tambahkan `map` di akhir |
