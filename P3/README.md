# Hands-on dan Tugas3 PAM - Dasar Compose Multiplatform

**Nama:** Jeremi Pison Efrat Sianturi  
**NIM:** 124140195  
**Kelas PAM:** RA  
**Deadline:** 9/12/2026, 00.00.00 (sebelum Pertemuan 4)

Folder P3 ini menampung proyek Compose Multiplatform, latihan Kotlin Collections, dan proyek My Profile App.

| Folder | Isi | Cara menjalankan |
| --- | --- | --- |
| [`HandsOn_P3_Compose`](HandsOn_P3_Compose/) | Latihan Compose 1-3 (template TODO + solusi) dan layar soal Bagian 1-3 Modul 3 (LaporKampus). Ada target desktop dan Android. | Android: buka folder di Android Studio, pilih `composeApp`, jalankan ke emulator. Desktop: `cd HandsOn_P3_Compose` lalu `.\gradlew.bat :composeApp:run` |
| [`KotlinDasar_P4_Collections`](KotlinDasar_P4_Collections/) | Kotlin Dasar P4 Collections, hands-on 1: nama produk di atas harga tertentu, termurah dulu, dengan `filter`, `sortedBy`, `map`. | `cd KotlinDasar_P4_Collections` lalu `.\gradlew.bat :handson1-latihan:run` |
| [`MyProfileApp`](MyProfileApp/) | Tugas praktikum My Profile App (KMP, `shared` + `androidApp` + `iosApp`). | Android: `cd MyProfileApp` lalu `.\gradlew.bat :androidApp:installDebug` |

Catatan: folder `_lama/` adalah arsip proyek P3 sebelum dibuat ulang dengan struktur ini. Folder
itu sudah masuk `.gitignore` dan tidak perlu di-commit.

> **Untuk soal kode, tautan commit ditempel di LMS, bukan dalam README ini.** Format yang
> diminta: `https://github.com/<user>/<repo>/commit/<hash>`.

---

## Bagian 1: Berpikir Deklaratif dan Composable

### 1.1 SapaanPelapor di `commonMain/ui`, jalan di desktop dan Android

**File yang saya ubah:** `HandsOn_P3_Compose/composeApp/src/commonMain/kotlin/com/itera/pam/p3/ui/SapaanPelapor.kt`

Saya membuat satu composable `SapaanPelapor(nama, jumlahLaporan)` yang hanya berisi `Text`.
Letaknya di `commonMain` supaya satu potongan kode yang sama dipakai oleh `main.kt` (desktop)
dan `MainActivity` (Android), jadi tampilannya identik. Composable ini saya beri anotasi
`@Composable`, hanya dipanggil dari composable lain, tidak mengembalikan nilai, dan namanya
PascalCase. Ukuran huruf memakai `androidx.compose.ui.unit.sp` dan warnanya dari
`MaterialTheme`, bukan `java.awt.Color`.

Kode sudah disiapkan untuk kedua target. Tangkapan layar desktop dan Android belum tersimpan di folder bukti; jalankan menu **Bagian 1** di kedua target untuk mengambilnya.

### 1.2 Panggil SapaanPelapor dari fungsi biasa: error dan perbaikan

Saya memindahkan baris pemanggilan `SapaanPelapor(nama = nama)` ke dalam fungsi biasa
(tanpa `@Composable`), lalu build. Build gagal dengan pesan:

```
e: .../ui/SapaanPelapor.kt Composable invocations can only happen from the
   context of a @Composable function
```

Pesan ini muncul karena `SapaanPelapor` adalah fungsi `@Composable`, sedangkan pemanggilnya
fungsi Kotlin biasa. Composable hanya bisa berjalan di dalam *context* Compose, yaitu saat ada
Composition yang mengatur kapan fungsi dipanggil ulang dan di mana hasilnya diletakkan di
pohon UI. Fungsi biasa dipanggil di luar konteks itu, jadi compiler menolaknya.

**Perbaikan:** fungsi pemanggilnya saya beri anotasi `@Composable`
(`tampilkanSapaan` di `layar/Bagian1BerpikirDeklaratif.kt`), lalu `tampilkanSapaan` sendiri
saya panggil dari composable `Bagian1BerpikirDeklaratif`. Pesan seperti ini "menular ke atas":
kalau pemanggilnya juga bukan composable, error yang sama muncul lagi di baris yang lebih atas,
sampai ketemu pemanggil yang `@Composable` atau entry point seperti `setContent { }` dan
`Window { }`. Setelah diperbaiki, build berhasil dan sapaan tampil.

### 1.3 Composable TombolAksi: satu Button, satu OutlinedButton, satu TextButton

**File:** `ui/TombolAksi.kt`. Saya membuat satu `Row` berisi tiga tombol dengan tingkat
kepentingan berbeda: `Button` untuk aksi utama ("Kirim laporan"), `OutlinedButton` untuk aksi
kedua ("Simpan draf"), dan `TextButton` untuk aksi ringan ("Batal"). Semuanya menerima lambda
`onKirim`, `onSimpanDraf`, `onBatal`, jadi tombol tidak tahu apa yang terjadi setelah diklik.
Di layar Bagian 1 ada teks "Tombol terakhir diklik" supaya ketiga callback terbukti berjalan.

### 1.4 contentDescription yang tepat untuk tiga ikon LaporKampus

Aturan dari modul: `contentDescription` dibaca pembaca layar (TalkBack/VoiceOver), isinya
**arti** gambar, bukan nama gambarnya. Kalau ikon cuma hiasan dan teksnya sudah ada, isi `null`.

| Ikon | Sebelum | Sesudah | Alasan (kalimat sendiri) |
| --- | --- | --- | --- |
| Tambah (FAB "Lapor") | `"plus"` | `"Buat laporan baru"` | Tombol ini melakukan aksi. Pengguna tunanetra perlu tahu akibat menekannya, bukan bentuk ikonnya. |
| Peringatan (prioritas tinggi) | `"warning"` | `"Prioritas tinggi"` | Ikon ini membawa informasi, jadi yang dibacakan adalah artinya (laporan mendesak). Kalau teks "Prioritas tinggi" sudah tertulis di sebelahnya, cukup `null`. |
| Avatar orang (pelapor) | `"icon"` | `null` | Nama pelapor sudah ada sebagai teks, jadi ikon hanya dekorasi dan tidak perlu dibacakan dua kali. |

Kodenya ada di `ui/.../layar/Bagian1BerpikirDeklaratif.kt` fungsi `ContentDescriptionContoh`.

---

## Bagian 2: Column, Row, Box, dan Modifier

### 2.1 LayarDaftar: spacedBy, SpaceBetween, dan Center

**File:** `ui/LayarDaftar.kt`. Isi layarnya sama persis; yang berubah hanya
`verticalArrangement`, dan di layar Bagian 2 ada tombol untuk mengganti ketiganya tanpa edit
kode.

| Nilai | Hasil yang saya amati |
| --- | --- |
| `spacedBy(12.dp)` | Jarak antar anak selalu 12dp, sisa ruang menganggur di bawah. |
| `SpaceBetween` | Ruang sisa dibagi rata: anak pertama menempel di atas, anak terakhir menempel di bawah. |
| `Center` | Semua anak berkumpul di tengah secara vertikal. |

### 2.2 BarisLokasi: weight(2f) pada lokasi dan weight(1f) pada waktu

**File:** `ui/BarisLokasi.kt`. `weight` membagi **sisa** ruang Row setelah lebar ikon dan teks
tetap dihitung. Dengan `weight(2f)` pada lokasi dan `weight(1f)` pada waktu, sisa ruang dibagi
2:1, jadi kotak lokasi dua kali lebih lebar daripada kotak waktu. Hasilnya lokasi yang panjang
punya ruang lebih dulu sebelum dipotong elipsis (`maxLines = 1`, `TextOverflow.Ellipsis`),
sedangkan waktu tetap di ujung kanan dengan lebar yang cukup untuk tanggal dan jam. Kalau
keduanya `weight(1f)`, ruang terbagi rata dan waktu mendapat lebih banyak ruang daripada yang
dibutuhkan teksnya. Tanpa `weight`, keduanya menempel di kiri dan ruang kanan kosong. Ketiga
variasi ditampilkan bertumpuk di layar Bagian 2.2 supaya perbedaannya terlihat.

### 2.3 LabelStatus dan FotoLaporan, lalu tukar urutan anak Box

**File:** `ui/LabelStatus.kt`. `LabelStatus` adalah `Text` dengan
`background(warna, RoundedCornerShape(50))` dan `padding(horizontal = 12.dp, vertical = 4.dp)`;
warnanya dipilih dengan `when` pada sealed class `StatusLaporan`. `FotoLaporan` adalah `Box`
setinggi 160dp berisi `FotoAtauKosong` dan `LabelStatus`.

Hasil menukar urutan anak Box:

- **Urutan asli** (foto dulu, label belakangan): label tampil di pojok kanan atas foto, karena
  anak yang ditulis belakangan digambar paling atas.
- **Urutan ditukar** (label dulu, foto belakangan): **label hilang**. `FotoAtauKosong` memakai
  `fillMaxSize()` sehingga mengisi seluruh Box dan digambar paling atas, menutupi label.

### 2.4 Gambar di kertas `padding(16.dp).background(...).padding(8.dp)` + bukti di emulator

Sketsa:

```
┌─────────────────────── Box latar abu-abu (bukti di emulator) ──────────────────────┐
│   ← 16dp padding pertama (di LUAR warna, transparan) →                              │
│    ┌────────────────────── background kuning ─────────────────────────┐              │
│    │  ← 8dp →  "Teks di dalam kotak..."  ← 8dp (sisa ruang) →          │              │
│    └───────────────────────────────────────────────────────────────────┘              │
└────────────────────────────────────────────────────────────────────────────────────┘
```

Modifier dibaca dari atas ke bawah dan dibungkus berurutan. Padding pertama membuat jarak
transparan 16dp; `background` menggambar kotak warna pada sisa ruang; padding kedua mendorong
teks 8dp dari tepi dalam warna. Pembandingnya (`background().padding(16).padding(8)`) membuat
warna menempel ke tepi kotak karena tidak ada padding di depannya. Keduanya ada di layar Bagian
2.4 dan dapat dibuktikan setelah layar Bagian 2 dijalankan di emulator. Tangkapan layar belum tersedia di folder ini.

---

## Bagian 3: KartuLaporan dan LazyColumn

### 3.1 KartuLaporan dengan parameter ringkas dan onKlik, dipakai tiga cara

**File:** `ui/LayarUtama.kt`. Signature-nya:

```kotlin
@Composable
fun KartuLaporan(
    laporan: Laporan,          // wajib
    modifier: Modifier = Modifier,
    ringkas: Boolean = false,  // sembunyikan lokasi dan waktu
    onKlik: () -> Unit = {},   // dipanggil saat kartu diklik
)
```

Tiga cara pakai (layar Bagian 3.1):

```kotlin
KartuLaporan(laporan)                        // data saja, tampilan lengkap
KartuLaporan(laporan, ringkas = true)        // versi ringkas
KartuLaporan(laporan, onKlik = { ... })      // ada aksi klik
```

Kartu hanya memanggil `onKlik`; pemanggil yang memutuskan apa yang terjadi (pola bel pintu).

### 3.2 Hanya laporan yang belum Selesai, terbaru di atas

```kotlin
val terbaru = semua.sortedByDescending { it.waktu }     // terbaru di atas
val tampil  = terbaru.filter { it.belumSelesai() }      // buang yang Selesai
```

`belumSelesai()` memakai `when` pada sealed class, jadi kalau nanti ada status baru, compiler
meminta cabang itu ditangani (tidak ada status yang lolos diam-diam). `filter` saya jalankan
lebih dulu sebelum pengolahan lain supaya data yang diproses lebih sedikit. Di **LayarUtama**
ada chip **Semua** dan **Belum Selesai** sehingga perbedaannya bisa dibuktikan langsung: laporan
"Keran bocor" (status Selesai) tidak muncul, dan laporan tanggal 11 Mar tampil paling atas.

### 3.3 200 laporan: Column + forEach vs LazyColumn

Data 200 laporan ada di `data/SumberLaporan.kt` (`laporanBanyak`). Di layar Bagian 3.3 ada
tombol untuk berpindah cara menampilkannya.

| | Column + forEach | LazyColumn |
| --- | --- | --- |
| Kapan digambar | Semua 200 kartu dibuat sekaligus saat layar dibuka | Hanya kartu yang terlihat; slot dipakai ulang saat digulir |
| Waktu buka | Ada jeda | Langsung tampil |
| Memori | Menyimpan 200 komposisi | Menyimpan beberapa kartu saja |
| Menggulir | Harus dibungkus `verticalScroll`, seluruh daftar diukur dulu | Menggulir mulus tanpa `verticalScroll` |
| Identitas item | Tidak ada | `items(semua, key = { it.id })` menjaga identitas walau urutan berubah |

Kesimpulan saya: `LazyColumn` untuk daftar panjang atau yang jumlahnya tidak pasti, `Column`
dengan `forEach` cukup untuk daftar pendek yang jumlahnya tetap.

### 3.4 Fungsi ulangi versi sendiri yang menerima lambda `(Int) -> Unit`

**File:** `latihan/Ulangi.kt`

```kotlin
fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    for (i in 1..kali) {
        aksi(i)
    }
}

ulangi(3) { i -> println("Laporan ke-$i") }   // Laporan ke-1, ke-2, ke-3
```

`(Int) -> Unit` artinya fungsi yang menerima satu `Int` dan tidak mengembalikan apa pun. Bedanya
dengan `repeat()` bawaan Kotlin: `repeat` mulai dari 0 sampai n-1, sedangkan `ulangi` mulai
dari 1 sampai `kali` supaya penomoran "Laporan ke-1" terasa alami. Saya juga membuat
`ulangiKeList(kali) { i -> String }` agar hasilnya bisa ditampilkan di layar (layar Bagian 3.4),
tanpa `println`.

---

## Bagian 4: Hands-on dan Checkpoint

### 4.1 Hands-on 1 dan 3 (dan 2) dalam `HandsOn_P3_Compose`

| Latihan | Template (TODO) | Solusi | Yang saya ubah |
| --- | --- | --- | --- |
| 1. ProfileCard | `latihan/Handson1ProfileCard.kt` | `solusi/Handson1Solusi.kt` | Menambah `verticalAlignment = CenterVertically` pada Row, avatar bulat `size(64.dp).clip(CircleShape).background(...)`, nama `FontWeight.Bold`, bio `Color.Gray`. Urutan modifier avatar: size dulu, clip, lalu background. |
| 2. Login Form (sempat) | `latihan/Handson2LoginForm.kt` | `solusi/Handson2Solusi.kt` | `OutlinedTextField` username dan password dengan `PasswordVisualTransformation`, `Button` yang memanggil `onLogin(username, password)`. Saya memakai `rememberSaveable` supaya isian bertahan saat rotasi. |
| 3. Product List | `latihan/Handson3ProductList.kt` | `solusi/Handson3Solusi.kt` | Kartu berisi kotak warna, nama, dan harga dengan `Card` + `Row` + `Column` + `weight(1f)`. Versi solusi juga menampilkan perbandingan `forEach` dan `LazyColumn`. |

### 4.2 Kotlin Dasar P4 Collections, hands-on 1

**File:** `KotlinDasar_P4_Collections/handson1-latihan/src/main/kotlin/Latihan.kt`

```kotlin
fun produkDiAtasHarga(produk: List<Product>, minHarga: Int): List<String> =
    produk
        .filter { it.harga > minHarga }   // 1. saring harga di atas batas
        .sortedBy { it.harga }            // 2. urutkan dari yang termurah
        .map { it.nama }                  // 3. ambil namanya saja
```

Keluaran (sudah saya jalankan):

```
Produk dengan harga di atas Rp100.000 (termurah dulu):
[Laptop Stand, Webcam HD, Keyboard Mechanical, Monitor 24 inch]

Jumlah katalog asli tetap: 6
```

Alasannya: `filter` dulu supaya pengurutan hanya bekerja pada data yang lolos; `sortedBy`
sebelum `map` karena setelah dipetakan ke `String` harga aslinya sudah hilang; `map` terakhir
untuk mengambil namanya saja. Semua fungsi ini membuat list baru, jadi daftar asli tidak berubah.

### 4.3 Tugas praktikum My Profile App

**File:** `MyProfileApp/shared/src/commonMain/kotlin/com/jeremi/laporkampus/profil/App.kt`

Empat composable yang bisa dipakai ulang:

1. `ProfileHeader(nama, subjudul)` - foto profil bulat di dalam `Box` dan nama tebal.
2. `ProfileCard(title, content: @Composable ColumnScope.() -> Unit)` - kartu berjudul yang
   menerima konten dari pemanggil (slot API), dipakai untuk Bio, Informasi, dan Statistik.
3. `InfoItem(label, value, ikon)` - satu baris informasi dengan ikon.
4. `StatistikItem(angka, keterangan)` - kartu kecil berisi angka.

Layout memakai `Column`, `Row`, `Box`, `Card`, `Text`, `Button`, `Icon`, dan `Image`. Data
nama, NIM, dan kelas diambil dari objek `Greeting` supaya tidak di-hardcode dua kali. Bonus:
`AnimatedVisibility` untuk membuka/menutup bagian statistik.

### 4.4 Kelompok: checkpoint minggu 3

| No | Yang diselesaikan | Status | Bukti di tugas ini |
| --- | --- | --- | --- |
| 1 | LazyColumn berisi kartu entitas + label status dari sealed class minggu lalu | [x] (acuan) | `ui/LayarUtama.kt` `DaftarLaporan` + `LabelStatus` |
| 2 | Minimal satu filter atau urutan dengan fungsi koleksi | [x] (acuan) | chip Belum Selesai + `sortedByDescending { it.waktu }` |
| 3 | FAB tambah data | [x] (acuan) | `ui/LayarUtama.kt` menyediakan FAB “Lapor” dengan `onLapor` sebagai callback |

Yang masih perlu dilakukan manual di repo kelompok: jalankan aplikasi, ambil tangkapan layar
`LayarUtama`, tempelkan di README kelompok, lalu push commit dan kirim tautannya di LMS. Kode
P3 ini menjadi acuan; repo kelompok dan tangkapan layarnya belum tersedia di folder ini.

---

## Masalah Pertemuan 4

- **Kenapa form tidak mau diketik?** Karena `value` TextField diikat ke state yang tidak pernah
  berubah (misalnya `value = "", onValueChange = { }`). Compose menggambar ulang string kosong
  setiap kali. Perbaikan: simpan isi di `var x by remember { mutableStateOf("") }` dan ubah di
  `onValueChange = { x = it }`.
- **Kenapa isinya hilang saat layar diputar?** `remember` hanya hidup selama composable ada di
  pohon. Saat rotasi, Activity dibuat ulang dan pohon Compose dibuang. Perbaikan:
  `rememberSaveable`, yang menyimpan nilai ke Bundle dan memulihkannya. Perilaku `rememberSaveable` sudah digunakan dalam Solusi 2; bukti visualnya perlu diambil
  dengan mengetik isian lalu memutar emulator.

---

## Daftar tangkapan layar

Setelah menjalankan layar terkait di desktop atau emulator, simpan gambar di folder `ss/` dengan nama berikut. Folder bukti masih perlu dibuat dan diisi.

| Nama file | Layar |
| --- | --- |
| `1_1_desktop.png`, `1_1_android.png` | Bagian 1 |
| `1_2_error.png` | Build Output berisi pesan error composable |
| `1_3.png`, `1_4.png` | Bagian 1 |
| `2_1_spacedby.png`, `2_1_spacebetween.png`, `2_1_center.png` | Bagian 2 (tombol arrangement) |
| `2_2.png`, `2_3.png`, `2_4.png` | Bagian 2 |
| `3_1.png`, `3_2.png` (LayarUtama), `3_3_lazy.png`, `3_3_column.png`, `3_4.png` | Bagian 3 / LayarUtama |
| `4_1_handson1.png`, `4_1_handson2.png`, `4_1_handson3.png` | Latihan / Solusi |
| `4_2.png` | Terminal `KotlinDasar_P4_Collections` |
| `4_3_myprofileapp.png` | MyProfileApp |
| `layar_utama.png` | LayarUtama untuk README kelompok |
