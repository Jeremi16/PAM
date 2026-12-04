package com.itera.pam.p9.solusi

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import com.itera.pam.p9.vibrate
import com.itera.pam.p9.hasCameraPermission
import com.itera.pam.p9.di.GreetingRepository
import org.koin.compose.koinInject
import com.itera.pam.p9.requestCameraPermission
import com.itera.pam.p9.openAppSettings
import com.itera.pam.p9.takeEvidencePhoto

interface Pemberitahu {
    fun kirim(pesan: String)
}

class PemberitahuPalsu : Pemberitahu {
    val pesanTerkirim = mutableListOf<String>()
    override fun kirim(pesan: String) { pesanTerkirim += pesan }
}

interface AnalisisLaporan {
    fun kategorikan(deskripsi: String): String
    fun urgensi(deskripsi: String): String
}

class AnalisisLaporanPalsu : AnalisisLaporan {
    override fun kategorikan(deskripsi: String) = "Belum dikategorikan (perlu tinjauan pelapor)"
    override fun urgensi(deskripsi: String) = "Belum ditentukan (keputusan tetap pada pelapor)"
}

private val dataGedung = listOf("A", "B", "C")
fun gedungTerdekat(gedung: List<String> = dataGedung): String = gedung.first()

@Composable
fun Handson1ScreenSolusi() {
    Text("Solusi 1: getar melalui expect/actual")
    Button(onClick = ::vibrate) { Text("Getar") }
}

@Composable
fun Handson2ScreenSolusi() {
    Text("Solusi 2: izin kamera")
    Text(if (hasCameraPermission()) "Izin diberikan" else "Izin ditolak atau belum diminta")
    Text("Pada Android, demonstrasi permintaan izin ada pada layar Foto bukti di bawah.")
}

@Composable
fun Handson3ScreenSolusi() {
    val repository = koinInject<GreetingRepository>()
    Text("Solusi 3: Koin")
    Text(repository.greeting())
}

@Composable
fun PolaScreen() {
    val pemberitahu = remember { PemberitahuPalsu() }
    val pesan = remember { mutableStateListOf<String>() }
    Text("Interface Pemberitahu dan versi palsu")
    Button(onClick = {
        val text = "Laporan tersimpan untuk ditinjau"
        pemberitahu.kirim(text)
        pesan += pemberitahu.pesanTerkirim.last()
    }) { Text("Kirim pesan uji") }
    pesan.forEach { Text(it) }
    Text("Contoh gedung: ${gedungTerdekat(listOf("A", "B", "C", "D"))} (first() memilih elemen pertama).")
    Text("Fake analisis: ${AnalisisLaporanPalsu().kategorikan("jalan rusak")}; ${AnalisisLaporanPalsu().urgensi("jalan rusak")}")
}

@Composable
fun FotoScreen() {
    val status = remember { androidx.compose.runtime.mutableStateOf("Izin belum diperiksa") }
    Text("Foto bukti laporan")
    Text(status.value)
    Button(onClick = { requestCameraPermission { granted -> status.value = if (granted) "Izin diberikan — kamera siap" else "Izin ditolak. Coba lagi atau buka Pengaturan." } }) { Text("Minta izin kamera") }
    Button(onClick = openAppSettings) { Text("Buka Pengaturan aplikasi") }
    Button(onClick = { requestCameraPermission { granted -> if (granted) takeEvidencePhoto { captured -> status.value = if (captured) "Foto berhasil diambil (pratinjau kamera)." else "Pengambilan foto dibatalkan." } else status.value = "Izin ditolak; foto tidak diambil." } }) { Text("Ambil foto bukti") }
}
