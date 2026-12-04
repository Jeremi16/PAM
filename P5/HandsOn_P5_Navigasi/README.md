# Hands-on P4 - State dan MVVM (LaporKampus)

Proyek Kotlin Multiplatform + Compose Multiplatform untuk Pertemuan 4 (IF25-22017 Pengembangan
Aplikasi Mobile, ITERA). Satu modul `composeApp` dengan source set `commonMain`, `androidMain`,
`iosMain`, dan `desktopMain`.

- **Nama:** Jeremi Pison Efrat Sianturi
- **NIM:** 124140195
- **Kelas:** PAM RA

Isi dan petunjuk mengikuti `Modul 04 - State dan MVVM`. Datanya memakai model
LaporKampus dari Modul 2 (`data/Laporan.kt`: `Laporan`, `StatusLaporan`, extension `label()`),
jadi tidak ada data tempelan.

## Cara Menjalankan

1. Buka folder `HandsOn_P3_Compose` di Android Studio (`File > Open`), tunggu Gradle sync.
2. Pilih target:
   - **Android** - pilih configuration `composeApp`, pilih emulator, klik Run
     (atau `.\gradlew.bat :composeApp:installDebug`).
   - **Desktop** - `.\gradlew.bat :composeApp:run` dari terminal di folder ini. Ini cara
     tercepat untuk melihat hasil setiap kali nilai diubah.
   - **iOS** - khusus Mac + Xcode (target `iosX64`, `iosArm64`, `iosSimulatorArm64` sudah ada).
3. Navigasi LaporKampus memakai Navigation Compose Multiplatform, rute bertipe, dan menu bawah tiga tab.

## P4 - State dan MVVM

- `ui/FormLaporan.kt`: KolomTeks stateless dengan state turun dan event naik.
- `viewmodel/FormLaporanViewModel.kt`: FormLaporanUiState, validasi judul minimal tiga karakter, dan fungsi kirim/kosongkan.
- `data/PenyimpananLaporan.kt`: daftar laporan StateFlow yang dipakai layar beranda dan form.
- `latihan/Handson1Counter.kt`, `Handson2RegistrationForm.kt`, `Handson3TodoApp.kt`: tiga hands-on Counter, state hoisting, dan Todo StateFlow.
- `viewmodel/TodoViewModel.kt`: state todo private MutableStateFlow dan uiState publik StateFlow.

## P5 - Navigasi Antar Layar

Implementasi P5 ada di `composeApp/src/commonMain/kotlin/com/itera/pam/p3/`:

- `nav/Rute.kt`: lima rute bertipe (`RuteBeranda`, `RuteDetail(id)`, `RuteForm`, `RuteAsisten`, `RuteProfil`).
- `App.kt`: `NavHost`, menu bawah dan helper `pindahTab` dengan `popUpTo`, `saveState`, `launchSingleTop`, dan `restoreState`.
- `viewmodel/DetailViewModel.kt` dan `ui/LayarDetail.kt`: detail mengambil laporan dari penyimpanan berdasarkan id, mengikuti perubahan data, serta memiliki keadaan memuat, ditemukan, dan tidak ditemukan.
- Form kembali ke layar sebelumnya sesudah pengiriman berhasil. Tab Asisten memuat Todo App dan tab Profil memuat Counter serta Form Registrasi.

### Peta navigasi P5

```mermaid
flowchart TD
    B[Beranda / Daftar] -->|ketuk laporan: id| D[Detail]
    B -->|tombol Lapor| F[Form]
    F -->|berhasil / kembali| B
    D -->|kembali| B
    B <-->|tab bawah| A[Asisten]
    B <-->|tab bawah| P[Profil]
    A <-->|tab bawah| P
```

### Menjalankan dan mengamati

Jalankan di emulator Android untuk menguji tombol Kembali sistem. Ketuk laporan, misalnya `Proyektor mati` (`id=1`), untuk membuka detail; id yang tidak tersedia menampilkan “Laporan tidak ditemukan.” Pilih tab lalu pindah tab beberapa kali untuk melihat bahwa tab memakai satu tumpukan navigasi dengan state yang dipulihkan.

Untuk latihan perbandingan navigate polos dan `pindahTab`, perubahan status saat detail terbuka, serta eksperimen menghapus `@Serializable`/`restoreState`, lakukan eksperimen sementara saat praktikum dan catat hasil yang benar-benar diamati pada emulator. Perilaku runtime dan pesan crash tidak diklaim di README karena emulator belum dijalankan di lingkungan ini.

Dependency Navigation memakai `org.jetbrains.androidx.navigation:navigation-compose:2.8.0-alpha10` agar cocok dengan Android Gradle Plugin 8.7.3 dan compile SDK 35 proyek ini. Plugin Kotlin serialization dan runtime JSON juga dipasang.

## Jawaban pengamatan P5

Jawaban berikut adalah prediksi dari perilaku back stack berdasarkan opsi yang dipakai, bukan hasil uji emulator.

### Bagian 1 — NavHost

1. Navigation Compose dan plugin Kotlin serialization ditambahkan melalui version catalog dan `composeApp/build.gradle.kts`.
2. Lima rute bertipe ada di `nav/Rute.kt`; `App.kt` mendaftarkan layar lewat `NavHost`.
3. Alur Daftar → Detail laporan #7 menambah satu tujuan pada back stack; `popBackStack()` mengembalikan pengguna ke Daftar.
4. Tanpa `@Serializable`, rute bertipe tidak dapat diserialisasi Navigation. Biasanya gagal saat kompilasi dengan pesan sejenis `Serializer has not been found for type ...` atau unresolved generated serializer. Pesan persis bergantung versi plugin/pustaka.

### Bagian 2 — Back stack dan menu bawah

1. Form menerima callback `selesai`; sesudah `kirim()` sukses, `LaunchedEffect` memanggil callback itu dan form di-pop.
2. Jika tiga tab dibuka berurutan memakai `navigate` polos, tumpukan menjadi Beranda → Asisten → Profil. Prediksi: perlu dua kali Kembali untuk mencapai Beranda dan satu kali lagi untuk keluar, total **3 kali**.
3. Dengan `pindahTab`, `popUpTo(startDestination)` memangkas tujuan tab sebelumnya dan `launchSingleTop` mencegah duplikat. Prediksi: **2 kali** Kembali (kembali ke Beranda, lalu keluar).
4. Tanpa `restoreState = true`, tab tujuan dibuka tanpa memulihkan state tersimpan, sehingga state lokal/posisi tab yang sebelumnya disimpan kembali ke nilai awal.

### Bagian 3 — Passing id dan detail

1. `DetailUiState` dan `DetailViewModel` ada di `viewmodel/DetailViewModel.kt`; ViewModel mengamati daftar penyimpanan berdasarkan id.
2. `LayarDetail` menampilkan Memuat, detail laporan ditemukan, atau Tidak ditemukan. Id yang tidak ada menghasilkan pesan “Laporan tidak ditemukan.”
3. Karena state detail berasal dari `StateFlow` penyimpanan, perubahan pada laporan yang sama akan dipancarkan dan UI memperbarui status. Penyimpanan saat ini masih in-memory; perubahan status belum memiliki aksi di UI.
4. Rute string `detail/abc` untuk argumen bertipe Int diperkirakan gagal saat parsing argumen dengan `IllegalArgumentException` yang menyebut nilai `abc` tidak dapat diubah menjadi Int. Rute aktif proyek ini bertipe sehingga nilai salah dapat dicegah lebih awal.

### Bagian 4 — Hands-on dan checkpoint

1. Aplikasi LaporKampus memuat contoh state form, Counter, form registrasi, dan Todo di tab Profil/Asisten; latihan dasar NavHost string terpisah seperti di referensi teman belum dibuat sebagai menu latihan.
2. Rute utama sudah memakai kelas rute bertipe dan `entry.toRoute<RuteDetail>()` untuk mengambil id.
3. Push dan tautan commit belum dilakukan.
4. Checkpoint proyek ini memiliki lima rute dan peta navigasi di atas; tangkapan layar emulator belum disertakan.

## Peta Menu

Tab **Beranda** berisi LaporKampus, form laporan dengan ViewModel, dan halaman detail yang
membawa `id` laporan. Tab **Asisten** berisi latihan Todo ViewModel; tab **Profil** berisi latihan
Counter dan Form Registrasi. Pola ini mempertahankan navigasi bertipe dan daftar dari proyek
sebelumnya, lalu menambahkan materi state dan MVVM.

## Demonstrasi State dan Form Laporan

Form final menggunakan ViewModel agar isian bertahan saat rotasi. `KolomTeks` menerima nilai
dari pemilik state dan meneruskan ketikan lewat callback. `bisaKirim` menghitung aturan judul
minimal tiga karakter, lokasi, deskripsi, serta status pengiriman. `PenyimpananLaporan` menyimpan
daftar in-memory agar item baru langsung terlihat pada tab Beranda.

Perbandingan variabel biasa, `remember`, state tanpa `remember`, dan `rememberSaveable` dijelaskan
di README utama P4; demonstrasi variabel bermasalah dikerjakan sementara dan tidak dibiarkan
sebagai implementasi aktif.

| Menu | Isi |
| --- | --- |
| LayarUtama | Layar utama LaporKampus: Scaffold + FAB, chip **Semua / Belum Selesai**, daftar terbaru di atas (untuk tangkapan layar README kelompok) |
| Bagian 1 | 1.1 SapaanPelapor, 1.2 panggil dari fungsi biasa, 1.3 TombolAksi, 1.4 contentDescription |
| Bagian 2 | 2.1 LayarDaftar dengan tiga arrangement, 2.2 berat `weight(2f)`/`weight(1f)`, 2.3 label dan foto dengan urutan Box ditukar, 2.4 padding dan background |
| Bagian 3 | 3.1 KartuLaporan tiga cara, 3.2 filter belum Selesai + terbaru di atas, 3.3 200 laporan LazyColumn vs Column, 3.4 output `ulangi()` |
| Tab Profil | Hands-on Counter dan Form Registrasi |
| Tab Asisten | Todo App berbasis TodoViewModel dan StateFlow |
| Form Laporan | Form stateless, validasi ViewModel, penyimpanan StateFlow, kembali ke daftar |
| Bagian 1-3 | Demo deklaratif, layout, daftar, LazyColumn, dan latihan P3 yang tetap tersedia |

## Struktur Kode

```
composeApp/src/commonMain/kotlin/com/itera/pam/p3/
├─ App.kt                          menu + perpindahan layar
├─ Platform.kt                     expect getPlatformName()
├─ data/Laporan.kt                 model Modul 2 + extension Modul 3
├─ data/SumberLaporan.kt           data contoh (5 dan 200 laporan)
├─ latihan/                        hands-on P3 serta Counter, Form Registrasi,
│                                  Todo App, dan Ulangi
├─ solusi/                         jawaban latihan P3
├─ layar/                          skrin soal Bagian 1, 2, 3, 4
└─ ui/                             SapaanPelapor, TombolAksi, LayarDaftar,
                                   BarisLokasi, LabelStatus, FotoAtauKosong,
                                   KartuLaporan, LayarUtama, BandingkanDaftar
```

## Hands-on dan solusi P3

### 1. ProfileCard (`latihan/Handson1ProfileCard.kt`, jawaban: `solusi/Handson1Solusi.kt`)

Kartu berisi avatar bulat, nama tebal, dan bio abu-abu. Avatar memakai
`Modifier.size(64.dp).clip(CircleShape).background(warna)`. Kalau `clip` dan `background`
ditukar, kotak warnanya persegi, karena `background` digambar lebih dulu daripada `clip`.

### 2. Login Form (`latihan/Handson2LoginForm.kt`, jawaban: `solusi/Handson2Solusi.kt`)

`LoginForm(onLogin)` dengan field username, password tersembunyi
(`PasswordVisualTransformation`), dan tombol Login. Konsep: `OutlinedTextField`, state
(`remember`/`mutableStateOf`), callback lambda. Jawaban memakai `rememberSaveable` supaya isian
bertahan saat layar diputar.

### 3. Product List (`latihan/Handson3ProductList.kt`, jawaban: `solusi/Handson3Solusi.kt`)

Kartu berisi kotak warna pengganti gambar, nama, dan harga. `forEach` cukup untuk 3 produk;
versi solusi juga menampilkan perbandingan dengan `LazyColumn`.

## Troubleshooting

| Error | Penyebab | Solusi |
| --- | --- | --- |
| `@Composable invocations can only happen from the context of a @Composable function` | Memanggil fungsi `@Composable` dari fungsi biasa | Beri `@Composable` pada pemanggilnya, dan pastikan pemanggil itu juga dipanggil dari composable |
| `Unresolved reference: dp` / `sp` | Import belum ada | `import androidx.compose.ui.unit.dp` (atau `.sp`) |
| `Type mismatch: expected Color` | Memakai `Color` dari package salah | `androidx.compose.ui.graphics.Color`, bukan `java.awt.Color` |
| `Unresolved reference: Icons` | Import ikon belum lengkap | `import androidx.compose.material.icons.Icons` dan `import androidx.compose.material.icons.filled.<Nama>` |
| `Unresolved reference: Res` | Kelas resource belum dibuat | Build sekali setelah menambah gambar di `composeResources` |

## Bukti layar

Screenshot belum disertakan. Simpan hasil desktop dan emulator dalam folder `ss/` setelah menjalankan menu terkait. Untuk checkpoint kelompok, tambahkan tangkapan layar menu **LayarUtama** ke README repo kelompok.

## Bukti layar

Tangkapan layar belum disertakan. Simpan hasil desktop dan emulator dalam folder `ss/` setelah menjalankan menu terkait. Untuk checkpoint kelompok, tambahkan tangkapan layar menu **LayarUtama** ke README repo kelompok.

## Catatan

- `div`/`Divider` sudah diganti `HorizontalDivider` (Material 3 terbaru).
- Target desktop memakai `MainKt` (`desktopMain/kotlin/com/itera/pam/p3/main.kt`).
