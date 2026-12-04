# My Profile App

Tugas praktikum Pertemuan 4 (Modul 4): Profile App dengan `ProfileViewModel` dan
`ProfileUiState`, state hoisting untuk edit profil, serta mode gelap yang disimpan di ViewModel.

- **Nama:** Jeremi Pison Efrat Sianturi
- **NIM:** 124140195
- **Kelas:** PAM RA

## Cara Menjalankan

- **Android:** buka folder `MyProfileApp` di Android Studio, jalankan `androidApp`
  (atau `.\gradlew.bat :androidApp:installDebug`).
- **iOS:** buka `iosApp/iosApp.xcodeproj` di Xcode pada Mac.

## Isi Layar

- Header: foto profil bulat (120dp) di dalam `Box` + nama tebal + subjudul kelas/platform.
- Kartu **Bio**.
- Kartu **Informasi**: Email, Telepon, Lokasi.
- Edit profil dengan tombol Simpan/Batal; input diteruskan ke ViewModel.
- Switch dark mode; state tema disimpan di `ProfileUiState` pada ViewModel.
- Tombol **Tampilkan/Sembunyikan statistik** dengan animasi `AnimatedVisibility`.

## Composable yang Bisa Dipakai Ulang

| Composable | Parameter | Dipakai di |
| --- | --- | --- |
| `ProfileHeader` | `nama`, `subjudul` | atas layar |
| `ProfileCard` | `title`, `content: @Composable ColumnScope.() -> Unit` | Bio, Informasi, Statistik |
| `InfoItem` | `label`, `value`, `ikon` | kartu Informasi |
| `StatistikItem` | `angka`, `keterangan` | bagian statistik |

Layout yang dipakai: `Column`, `Row`, `Box`, `Card`, `Text`, `Button`, `Icon`, `Image`.

## Struktur

```
shared/src/commonMain/kotlin/com/jeremi/laporkampus/profil/
├─ App.kt              layar profil + composable reusable
├─ Greeting.kt         nama, NIM, kelas, platform
├─ Platform.kt         expect getPlatform()
└─ Platform.android.kt / Platform.ios.kt (androidMain / iosMain)
androidApp/            MainActivity yang memanggil App()
iosApp/                proyek Xcode (ContentView memakai MainViewController)
```

## Catatan

- Foto profil memakai `composeResources/drawable/compose-multiplatform.xml` bawaan template.
  Ganti dengan foto sendiri: taruh file di `shared/src/commonMain/composeResources/drawable/`,
  lalu panggil `Res.drawable.<nama_file>`.
- `contentDescription` foto diisi nama pemilik profil, karena foto ini membawa informasi,
  bukan hiasan.
