package com.itera.pam.p3.latihan

// ===== Bagian 3.4: fungsi ulangi versi sendiri (Modul 3 Langkah 8) =====
//
// Tantangan: tulis fungsi yang menerima lambda (Int) -> Unit.
//
//   (Int) -> Unit       tipe fungsi: satu masukan Int, tidak mengembalikan nilai
//   aksi: (Int) -> Unit parameter berupa fungsi, bukan data
//   aksi(i)             memanggil lambda milik pemanggil untuk tiap nomor
//
// Bedanya dengan repeat() bawaan Kotlin: repeat(n) mulai dari 0 sampai n-1,
// sedangkan ulangi(kali) mulai dari 1 sampai kali supaya penomoran
// "Laporan ke-1" terasa alami.

fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    for (i in 1..kali) {
        aksi(i)
    }
}

// Versi yang mengembalikan daftar, memakai lambda (Int) -> String.
// Berguna untuk menampilkan hasil di layar Compose tanpa println.
fun ulangiKeList(kali: Int, ubah: (Int) -> String): List<String> =
    buildList {
        for (i in 1..kali) {
            add(ubah(i))
        }
    }

// Pembanding: bawaan Kotlin, mulai dari 0.
fun contohRepeatBawaan(kali: Int): List<String> =
    buildList {
        repeat(kali) { i -> add("repeat index $i") }
    }
