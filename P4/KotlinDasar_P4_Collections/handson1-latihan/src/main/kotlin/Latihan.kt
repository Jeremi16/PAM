// Hands-on 1: Transformasi Collection
// Tugas: Dari daftar produk LaporKampus (nama, harga, stok), tampilkan NAMA
// produk yang harganya di atas sebuah threshold, terurut dari yang termurah
// ke termahal.
// Konsep: filter, sortedBy, map
//
// Rangkaian fungsi di bawah sudah diisi. Lengkapi TODO 1-3 di komentar supaya
// kamu benar-benar paham urutannya, lalu cocokkan dengan Solusi.kt.

data class Product(val nama: String, val harga: Int, val stok: Int)

fun produkDiAtasHarga(produk: List<Product>, minHarga: Int): List<String> {
    return produk
        // 1. saring harga di atas batas (pakai `>` supaya harga sama tidak ikut)
        .filter { it.harga > minHarga }
        // 2. urutkan dari yang termurah (sortedBy, bukan sortedByDescending)
        .sortedBy { it.harga }
        // 3. ambil namanya saja
        .map { it.nama }
}

// Variasi: sekalian membawa harganya untuk ditampilkan (map ke Pair).
fun produkDiAtasHargaDenganHarga(produk: List<Product>, minHarga: Int): List<Pair<String, Int>> {
    return produk
        .filter { it.harga > minHarga }
        .sortedBy { it.harga }
        .map { it.nama to it.harga }
}

fun main() {
    val katalog = listOf(
        Product("Mouse Wireless", 75_000, 20),
        Product("Keyboard Mechanical", 450_000, 5),
        Product("Monitor 24 inch", 1_500_000, 3),
        Product("USB Flashdisk 32GB", 60_000, 50),
        Product("Webcam HD", 250_000, 8),
        Product("Laptop Stand", 120_000, 15),
    )

    val hasil = produkDiAtasHarga(katalog, 100_000)
    println("Produk dengan harga di atas Rp100.000 (termurah dulu):")
    println(hasil)
    // Expected: [Laptop Stand, Webcam HD, Keyboard Mechanical, Monitor 24 inch]

    println()
    println("Dengan harganya:")
    produkDiAtasHargaDenganHarga(katalog, 100_000).forEach { (nama, harga) ->
        println("- $nama: Rp $harga")
    }

    // Bukti bahwa daftar asli tidak berubah (filter/sortedBy/map membuat list baru):
    println()
    println("Jumlah katalog asli tetap: ${katalog.size}")
}

// ===== TODO untuk kamu =====
// TODO 1: kenapa filter dijalankan SEBELUM sortedBy? (petunjuk: berapa data
//         yang diurutkan kalau filter belakangan?)
// TODO 2: kenapa sortedBy dijalankan SEBELUM map? (petunjuk: setelah map,
//         informasi harga sudah hilang)
// TODO 3: ganti threshold 100_000 menjadi 50_000 lalu jalankan lagi.
//         Produk mana yang ikut muncul, dan mengapa USB Flashdisk (60_000)
//         sekarang ikut?
