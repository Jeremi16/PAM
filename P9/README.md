# Tugas Praktikum 9 - Integrasi AI dengan Gemini

Muhammad Irfan Ramadhan (124140159)

Folder `HandsOn_P9_AI` berisi proyek Kotlin Multiplatform untuk integrasi AI API, prompt engineering, dan UI chat. Proyek dapat dijalankan dalam mode simulasi tanpa API key.

- Hands-on 1: `RealAiRepository.ask()` memanggil Gemini `generateContent`. Kunci API tidak disimpan di source code; Android membacanya dari `local.properties`, desktop dari environment variable `GEMINI_API_KEY`.
- Hands-on 2: `buildPrompt()` menaruh instruksi sistem di depan dan pertanyaan pengguna di akhir.
- Hands-on 3: layar chat dengan `ChatViewModel` (StateFlow). Tombol Kirim nonaktif saat memuat, dan saat gagal muncul pesan singkat di daftar chat.

Materi pada tautan referensi berlabel Pertemuan 10, jadi isi proyek tetap mengikuti referensi tersebut walaupun ditempatkan di folder P9.
