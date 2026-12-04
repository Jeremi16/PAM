package com.jeremi.laporkampus.profil

// Nama, NIM, dan kelas diambil dari data yang sama dengan tugas Modul 1,
// supaya tidak ada data yang di-hardcode dua kali.
class Greeting {
    val platform = getPlatform()
    val nama = "Jeremi Pison Efrat Sianturi"
    val nim = "124140195"
    val kelas = "PAM RA"

    fun greet(): String = sayHello(nama)
}

fun sayHello(to: String): String = "Halo, $to!"
