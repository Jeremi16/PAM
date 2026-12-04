# PAM Pertemuan 4 — State dan MVVM

**Nama:** Jeremi Pison Efrat Sianturi
**NIM:** 124140195
**Kelas:** PAM RA

Implementasi dan catatan ini mengikuti [Modul 04 - State dan MVVM](../Downloads/Modul%2004%20-%20State%20dan%20MVVM.pdf) dan memakai pola pada [repositori referensi Irfan](https://github.com/irfanramadhan123/Tugas_Praktikum_PAM_Irfan/tree/main/Tugas4_124140159_MuhammadIrfanRamadhan), dengan nama dan model aplikasi LaporKampus milik proyek ini.

Nama folder proyek di P4 tetap berbeda dari repo referensi: `HandsOn_P3_Compose` untuk aplikasi LaporKampus dan `MyProfileApp` untuk tugas profil.

## Jalankan proyek

- LaporKampus: buka `HandsOn_P3_Compose` di Android Studio, pilih konfigurasi `composeApp`, jalankan emulator. Tab **Beranda** memuat daftar dan form laporan. Tab **Asisten** memuat Todo App; tab **Profil** memuat Counter dan Form Registrasi.
- Profile App: buka `MyProfileApp`, pilih konfigurasi `androidApp` dan jalankan emulator.
- Kotlin Playground: salin contoh StateFlow dari halaman 15 modul, ubah urutan assignment yang diminta, dan jalankan di https://play.kotlinlang.org/.

## Bagian 1 — State: Form yang Tidak Mau Diketik

1. Di tab **Profil → Demo state → var biasa**, ketik `AC`. `println(it)` mencatat teks baru yang dikirim TextField (biasanya `A`, lalu `AC`); kolom terkontrol dan penghitung tetap kosong/0 karena Compose tidak diberi state yang diamati. Catat output Logcat/console perangkat pada tangkapan layar.
2. Pilih **remember** lalu ketik `AC`: input dan penghitung berubah. Pilih **tanpa remember**: `mutableStateOf` memberi notifikasi, tetapi setiap recomposition membuat state baru berisi `""`, jadi teks tidak bertahan. `remember` menyimpan objek state antar-recomposition.
3. Di emulator, uji **remember** dan **saveable** dengan teks yang sama lalu rotasikan menggunakan Ctrl+panah kiri/kanan. Prediksi: `remember` hilang ketika Activity dibuat ulang; `rememberSaveable` memulihkan nilai. `FormLaporan` utama menggunakan ViewModel, sehingga state dipertahankan saat rotasi. Hasil observasi aktual dan screenshot harus direkam dari emulator.
4. Tiga bentuk penulisan state yang ekuivalen:

   ```kotlin
   var judul by remember { mutableStateOf("") } // judul = "AC"
   val judulState = remember { mutableStateOf("") } // judulState.value = "AC"
   val (judul, setJudul) = remember { mutableStateOf("") } // setJudul("AC")
   ```

## Bagian 2 — State Turun, Event Naik

1. `KolomTeks` di `HandsOn_P3_Compose/composeApp/src/commonMain/kotlin/com/itera/pam/p3/ui/FormLaporan.kt` tidak menyimpan state. Ia dipakai untuk judul, lokasi, dan deskripsi.
2. Tombol Kosongkan mengirim event ke ViewModel, yang mengembalikan seluruh isian ke state awal.
3. Gunakan mode **var biasa** dan **tanpa remember** di demo untuk mengulang dua kesalahan, lalu pilih **remember** atau kembali ke form ViewModel untuk memperbaikinya. Ambil screenshot hasil di emulator; screenshot belum dibuat oleh Codex.
4. Diagram aliran:

   ```text
   FormLaporanViewModel -- FormLaporanUiState (judul/lokasi/deskripsi/bisaKirim) --> FormLaporan
   FormLaporanViewModel <-- event ubahJudul/ubahLokasi/ubahDeskripsi/kirim/kosongkan -- FormLaporan
   ```

## Bagian 3 — ViewModel dan MVVM

1. `FormLaporanUiState`, `FormLaporanViewModel`, dan UI form ada di package `viewmodel` dan `ui`; Activity configuration change mempertahankan ViewModel.
2. Aturan judul minimal tiga karakter ada pada `bisaKirim` dan validasi `kirim()`. Pesan “Judul harus berisi minimal 3 huruf” muncul saat judul terisi tetapi belum valid, sementara tombol Kirim tetap nonaktif sampai semua isian valid.
3. Jalankan `latihan/DemoStateFlow.kt` di Kotlin Playground. Urutan assignment-nya `AC`, `AC mati`, `AC`, `AC`: setelah nilai awal kosong, collector mencetak `AC`, `AC mati`, `AC`; assignment `AC` yang terakhir tidak dicetak karena sama dengan nilai sebelumnya. Contoh ini disiapkan di berkas; jalankan di Playground untuk melengkapi bukti.
4. `PenyimpananLaporan` menyimpan daftar pada `StateFlow`; setelah form valid dikirim, laporan baru muncul paling atas di daftar LaporKampus.

## Bagian 4 — Hands-on dan Checkpoint

1. Hands-on 1–3 tersedia pada tab Profil (Counter dan Form Registrasi) dan tab Asisten (Todo App). Push dan kirim URL commit LMS perlu dilakukan melalui repository/akun Anda.
2. `MyProfileApp` memiliki `ProfileUiState`, `ProfileViewModel`, edit profil dengan state hoisting (Simpan/Batal), dan switch dark mode yang state-nya dipegang ViewModel.
3. Checkpoint kelompok: form, ViewModel, validasi, dan penyimpanan bersama sudah disiapkan pada LaporKampus. Tangkapan layar form dan daftar setelah laporan disimpan perlu ditambahkan setelah menjalankan emulator.
4. Prediksi untuk contoh `if` sederhana dalam satu Activity: tombol Back Android menutup Activity/aplikasi jika tidak ada `BackHandler`; nilai `screen` tidak otomatis berubah kembali ke daftar. Uji dan catat hasil emulator agar jawaban menyatakan observasi Anda.

## Bukti dan langkah akhir

Untuk screenshot emulator, buka tab **Profil → Demo state**: ambil versi `var biasa` sambil menampilkan Logcat (`println`), versi `remember`, lalu rotasi mode `remember` dan `saveable`. Ambil juga screenshot form LaporKampus, validasi, daftar sesudah laporan ditambah, serta Profile App mode terang, gelap, dan edit. Simpan bukti ke `P4/ss/`.

Kotlin Playground: salin isi `HandsOn_P3_Compose/composeApp/src/commonMain/kotlin/com/itera/pam/p3/latihan/DemoStateFlow.kt` ke https://play.kotlinlang.org/, jalankan, lalu tempel keluaran aktual ke LMS. Terakhir commit dan push ke repository tugas Anda, lalu kirim URL commit di LMS. Emulator, screenshot, Playground, push, dan LMS belum dijalankan dari sesi ini.
