package com.itera.pam.p3.layar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** Demo perbandingan state untuk diamati; versi salah dipisahkan dari form aplikasi. */
@Composable
fun DemoStateForm(modifier: Modifier = Modifier) {
    var mode by remember { mutableStateOf(ModeDemo.VariabelBiasa) }
    Column(modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Demo state FormLaporan", style = MaterialTheme.typography.headlineSmall)
        Text("Pilih versi, ketik AC, lalu bandingkan teks dan penghitung. Log terlihat di Logcat/console.")
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            ModeDemo.entries.forEach { pilihan ->
                Button(onClick = { mode = pilihan }) { Text(pilihan.label) }
            }
        }
        when (mode) {
            ModeDemo.VariabelBiasa -> FormVariabelBiasa()
            ModeDemo.Remember -> FormRemember()
            ModeDemo.TanpaRemember -> FormTanpaRemember()
            ModeDemo.RememberSaveable -> FormRememberSaveable()
        }
        Text("Log yang dicetak callback:")
        var catatanLog by remember { mutableStateOf("") }
        OutlinedTextField(
            value = catatanLog,
            onValueChange = { catatanLog = it },
            label = { Text("Salin baris Logcat setelah mengetik AC") },
        )
        Text("Rotasi: uji setiap versi pada emulator dengan Ctrl+panah kiri/kanan.", style = MaterialTheme.typography.bodySmall)
    }
}

private enum class ModeDemo(val label: String) {
    VariabelBiasa("var biasa"), Remember("remember"), TanpaRemember("tanpa remember"), RememberSaveable("saveable"),
}

@Composable
private fun FormVariabelBiasa() {
    var judul = ""
    OutlinedTextField(value = judul, onValueChange = { println(it); judul = it }, label = { Text("Judul") })
    Text("${judul.length} dari 40 karakter; tampilan tetap 0 karena perubahan tidak diamati")
}

@Composable
private fun FormRemember() {
    var judul by remember { mutableStateOf("") }
    OutlinedTextField(value = judul, onValueChange = { println(it); judul = it }, label = { Text("Judul") })
    Text("${judul.length} dari 40 karakter")
}

@Composable
private fun FormTanpaRemember() {
    var judul by mutableStateOf("")
    OutlinedTextField(value = judul, onValueChange = { println(it); judul = it }, label = { Text("Judul") })
    Text("${judul.length} dari 40 karakter; state baru dibuat saat recomposition")
}

@Composable
private fun FormRememberSaveable() {
    var judul by rememberSaveable { mutableStateOf("") }
    OutlinedTextField(value = judul, onValueChange = { println(it); judul = it }, label = { Text("Judul") })
    Text("${judul.length} dari 40 karakter; nilai dipulihkan setelah rotasi")
}
