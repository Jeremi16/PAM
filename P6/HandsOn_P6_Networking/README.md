# P6 — HTTP, REST, Ktor, dan Repository (LaporKampus)

Adaptasi dari [referensi P6 Irfan](https://github.com/irfanramadhan123/Tugas_Praktikum_PAM_Irfan/tree/main/Tugas6_124140159_MuhammadIrfanRamadhan), dengan UI, model, dan form LaporKampus dari P5 milik Jeremi.

- **Nama:** Jeremi Pison Efrat Sianturi
- **NIM:** 124140195
- **Kelas:** PAM RA
- **API latihan:** `https://jsonplaceholder.typicode.com`
- **Entitas API:** `posts` (`userId`, `id`, `title`, `body`)

## Menjalankan

Buka folder `P6/HandsOn_P6_Networking` di Android Studio, pilih konfigurasi `composeApp`, kemudian jalankan di emulator dengan internet aktif. Izin INTERNET telah dicantumkan di `composeApp/src/androidMain/AndroidManifest.xml`. Ktor engine tersedia untuk Android, Desktop, dan iOS.

Layar Beranda memuat daftar post dari `GET /posts`. Pilih post untuk melihat detail melalui `GET /posts/{id}`. Tombol **Lapor** membuka form, dan pengiriman memanggil `POST /posts`; form kembali ke daftar hanya setelah berhasil.

> JSONPlaceholder adalah API simulasi: POST membalas objek seolah dibuat, tetapi tidak menyimpan perubahan permanen. Karena itu laporan yang dikirim tidak akan muncul lagi setelah aplikasi dibuka ulang. Untuk persistensi nyata, ganti alamat API dengan backend kelompok.

## Bagian 1 — HTTP, REST, dan Kode Status

### 1. Network DevTools

API dipanggil aplikasi langsung, sehingga gunakan tab **Network** pada browser untuk permintaan API yang sama. Contoh baris yang perlu dicatat setelah uji langsung:

| Method | Endpoint | Status |
|---|---|---|
| GET | `https://jsonplaceholder.typicode.com/posts` | isi dari Network |
| GET | `https://jsonplaceholder.typicode.com/posts/1` | isi dari Network |
| POST | `https://jsonplaceholder.typicode.com/posts` | isi dari Network |

Status aktual sengaja tidak ditebak; catat yang terlihat pada saat pengujian.

### 2. curl

Jalankan di terminal:

```bash
curl -i https://jsonplaceholder.typicode.com/posts/1
curl -i https://jsonplaceholder.typicode.com/posts/999
```

Bandingkan status HTTP dan body yang benar-benar diterima. Jika endpoint `/posts/999` mengembalikan `404`, API mungkin memberi body JSON kosong; catat persis output di terminal Anda.

### 3. Peta REST entitas laporan

| Method | Endpoint | Kegunaan |
|---|---|---|
| GET | `/posts` | Mengambil semua laporan |
| GET | `/posts/{id}` | Mengambil satu laporan |
| POST | `/posts` | Membuat laporan |
| PUT | `/posts/{id}` | Mengganti seluruh data laporan |
| DELETE | `/posts/{id}` | Menghapus laporan |

Pada implementasi saat ini GET semua, GET satu, dan POST sudah dipakai aplikasi. PUT dan DELETE dicantumkan sebagai rancangan REST checkpoint.

### 4. Redirect 3xx

`pesanUntuk(error)` pada `data/ApiLaporan.kt` memetakan timeout, HTTP 4xx, HTTP 5xx, dan error koneksi. Redirect normal diikuti otomatis oleh Ktor; untuk mengamati respons 301, uji URL yang mengalihkan dan lihat status awal di DevTools/curl. Belum ada server redirect khusus di proyek ini.

## Bagian 2 — JSON, DTO, dan Ktor Client

1. `LaporanDto` cocok dengan JSON post API (`userId`, `id`, `title`, `body`). `LaporanBaruDto` menjadi request body POST. Fungsi `keLaporan()` memetakan DTO ke model UI LaporKampus: title → judul dan body → deskripsi; lokasi/status/foto diberi nilai lokal karena tidak disediakan API.
2. Dependensi Ktor berada di version catalog dan setiap source set memakai engine masing-masing: Android, CIO (Desktop), dan Darwin (iOS). Manifest Android memiliki izin INTERNET.
3. `buatClient()` memasang `ContentNegotiation` dan JSON. `ApiLaporan` menyediakan `semua()`, `satu(id)`, dan `kirim(dto)`.
4. Untuk melihat kegagalan `ignoreUnknownKeys`, ubah parameter `buatClient(ignoreUnknownKeys = false)`, jalankan decode `/posts`, lalu salin pesan `SerializationException` dari Logcat. DTO daftar harus cocok dengan semua field respons.

## Bagian 3 — Repository dan keadaan layar

`SumberLaporanJaringan` merangkum akses API, pemetaan DTO, dan error. `LaporanUiState` memakai `sealed interface`: `Loading`, `Success`, `Kosong`, `Error`. Layar Beranda menampilkan spinner, daftar LaporKampus, keadaan kosong, atau pesan error dengan tombol Coba lagi.

Untuk menguji error, matikan koneksi emulator dengan mode pesawat, buka ulang aplikasi, lalu tekan **Coba lagi**. Pulihkan koneksi dan coba lagi untuk memastikan daftar berhasil dimuat. Hasil visual dan pesan aktual perlu dicatat saat pengujian perangkat.

Pada form, `FormLaporanViewModel.kirim()` menjalankan POST secara coroutine dan hanya memberi sinyal kembali ketika `Result` sukses. Jika request gagal, form tetap terbuka dan menampilkan pesan error.

Tantangan compiler sudah tercakup oleh `sealed interface LaporanUiState`: `when` daftar harus menangani keempat cabang termasuk `Kosong`.

## Bagian 4 — Hands-on dan Checkpoint

1. Handson jaringan dan state UI terdapat pada `data/ApiLaporan.kt`, `data/SumberLaporanJaringan.kt`, `viewmodel/LaporanJaringanViewModel.kt`, dan `App.kt`. Uji error mode pesawat di emulator dan simpan screenshot di `ss/`.
2. UiState sudah berupa sealed interface; pesan error jaringan dibuat oleh `pesanUntuk()`.
3. Push ke repository pribadi dan tempel tautan commit ke LMS setelah selesai. Belum ada URL commit dari workspace ini.
4. README kelompok perlu menyebut base URL API. Untuk latihan saat ini: `https://jsonplaceholder.typicode.com`; untuk checkpoint kelompok, gantikan dengan endpoint backend kelompok yang benar.

## Bukti uji yang perlu diisi

- Status tiga request dari Network DevTools.
- Perbedaan status dan body hasil `curl -i` untuk id 1 dan 999.
- Pesan error aktual saat `ignoreUnknownKeys = false`.
- Screenshot Loading, Success, Error (mode pesawat), tombol Coba lagi, dan form POST sukses.
- URL commit hasil push pribadi dan URL API kelompok pada README checkpoint.
