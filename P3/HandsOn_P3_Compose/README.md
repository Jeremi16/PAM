# Hands-on P3 - Dasar Compose Multiplatform (LaporKampus)

Proyek Kotlin Multiplatform + Compose Multiplatform untuk Pertemuan 3 (IF25-22017 Pengembangan
Aplikasi Mobile, ITERA). Satu modul `composeApp` dengan source set `commonMain`, `androidMain`,
`iosMain`, dan `desktopMain`.

- **Nama:** Jeremi Pison Efrat Sianturi
- **NIM:** 124140195
- **Kelas:** PAM RA

Isi dan petunjuk mengikuti `Modul 03 - Dasar Compose Multiplatform`. Datanya memakai model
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
3. Di `App.kt` ada menu berbasis state (bukan Navigation Component) untuk pindah layar.

## Peta Menu

| Menu | Isi |
| --- | --- |
| LayarUtama | Layar utama LaporKampus: Scaffold + FAB, chip **Semua / Belum Selesai**, daftar terbaru di atas (untuk tangkapan layar README kelompok) |
| Bagian 1 | 1.1 SapaanPelapor, 1.2 panggil dari fungsi biasa, 1.3 TombolAksi, 1.4 contentDescription |
| Bagian 2 | 2.1 LayarDaftar dengan tiga arrangement, 2.2 berat `weight(2f)`/`weight(1f)`, 2.3 label dan foto dengan urutan Box ditukar, 2.4 padding dan background |
| Bagian 3 | 3.1 KartuLaporan tiga cara, 3.2 filter belum Selesai + terbaru di atas, 3.3 200 laporan LazyColumn vs Column, 3.4 output `ulangi()` |
| Preview | `PreviewP3.kt` berisi Preview Bagian 1, 2, 3, dan LayarUtama; proyek My Profile App punya `ProfilePreview.kt` |
| Latihan 1-3 / Solusi 1-3 | Jawaban latihan 1 dan 3 langsung di menu Latihan; latihan 2 opsional dan templatenya tetap tersedia; menu Solusi berisi versi pembanding |

## Struktur Kode

```
composeApp/src/commonMain/kotlin/com/itera/pam/p3/
├─ App.kt                          menu + perpindahan layar
├─ Platform.kt                     expect getPlatformName()
├─ data/Laporan.kt                 model Modul 2 + extension Modul 3
├─ data/SumberLaporan.kt           data contoh (5 dan 200 laporan)
├─ latihan/                        template TODO: Handson1ProfileCard,
│                                  Handson2LoginForm, Handson3ProductList, Ulangi
├─ solusi/                         jawaban latihan 1-3
├─ layar/                          skrin soal Bagian 1, 2, 3, 4
└─ ui/                             SapaanPelapor, TombolAksi, LayarDaftar,
                                   BarisLokasi, LabelStatus, FotoAtauKosong,
                                   KartuLaporan, LayarUtama, BandingkanDaftar
```

## Hands-on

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

Screenshot tugas belum tersedia. `:composeApp:compileKotlinDesktop` dan `:composeApp:compileDebugKotlinAndroid` berhasil. `:composeApp:run` tertahan setelah `desktopJar`; emulator Android gagal start karena ruang disk host tidak cukup; Gradle sync Android Studio juga gagal karena ruang sistem kurang dari 50 MiB. Setelah runtime berhasil, simpan tangkapan layar di folder `ss/`. Untuk checkpoint kelompok, tambahkan tangkapan layar menu **LayarUtama** ke README repo kelompok.

## Bukti layar

Tangkapan layar belum disertakan. Simpan hasil desktop dan emulator dalam folder `ss/` setelah menjalankan menu terkait. Untuk checkpoint kelompok, tambahkan tangkapan layar menu **LayarUtama** ke README repo kelompok.

## Catatan

- `div`/`Divider` sudah diganti `HorizontalDivider` (Material 3 terbaru).
- Target desktop memakai `MainKt` (`desktopMain/kotlin/com/itera/pam/p3/main.kt`).
