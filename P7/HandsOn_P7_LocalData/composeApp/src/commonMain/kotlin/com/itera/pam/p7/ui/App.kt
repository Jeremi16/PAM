package com.itera.pam.p7.ui
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p7.data.*
import kotlinx.coroutines.launch

@Composable
fun App() {
    var layar by remember { mutableStateOf("Beranda") }
    val scope = rememberCoroutineScope()
    val db = remember { DatabaseProvider.database }
    val repository = remember { CatatanRepository(db) }
    val pref = remember { PreferensiRepository(db) }
    val drafRepository = remember { DrafRepository(db) }
    var jumlahBuka by remember { mutableIntStateOf(pref.baca("jumlah_buka", "0").toIntOrNull() ?: 0) }
    val catatan by repository.getAll().collectAsState(initial = emptyList())
    LaunchedEffect(Unit) { jumlahBuka += 1; pref.simpan("jumlah_buka", jumlahBuka.toString()) }
    MaterialTheme {
        Scaffold { padding ->
            Column(Modifier.fillMaxSize().padding(padding).padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("P7 · Local Data Storage", style = MaterialTheme.typography.headlineSmall)
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    listOf("Beranda", "Bagian 1", "Bagian 2", "Bagian 3", "Handson 1", "Handson 2", "Handson 3").forEach { TextButton(onClick = { layar = it }) { Text(it) } }
                }
                when (layar) {
                    "Beranda" -> Text("Preferensi dan SQLite SQLDelight menyimpan data lokal agar tetap tersedia offline.")
                    "Bagian 1" -> {
                        Text("Preferensi jumlah aplikasi dibuka")
                        Text("Aplikasi sudah dibuka $jumlahBuka kali.")
                        Button(onClick = { scope.launch { jumlahBuka++; pref.simpan("jumlah_buka", jumlahBuka.toString()) } }) { Text("Tambah kunjungan") }
                    }
                    "Bagian 2" -> {
                        Text("SQLDelight repository")
                        Text("Jumlah catatan lokal: ${catatan.size}")
                        Text("Catatan dibaca sebagai Flow, serta bisa ditambah dan dihapus lewat repository.")
                    }
                    "Bagian 3" -> {
                        Text("Offline notes · data dibaca dari SQLite lokal")
                        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(catatan, key = { it.id }) { note -> Card { Row(Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) { Column { Text(note.judul, style = MaterialTheme.typography.titleMedium); Text(note.isi) }; TextButton(onClick = { scope.launch { repository.hapus(note.id) } }) { Text("Hapus") } } } }
                        }
                        var judul by remember { mutableStateOf("") }; var isi by remember { mutableStateOf("") }
                        OutlinedTextField(judul, { judul = it }, label = { Text("Judul catatan") })
                        OutlinedTextField(isi, { isi = it }, label = { Text("Isi catatan") })
                        Button(onClick = { if (judul.isNotBlank() && isi.isNotBlank()) scope.launch { repository.tambah(judul.trim(), isi.trim()); judul = ""; isi = "" } }) { Text("Simpan catatan offline") }
                    }
                    else -> {
                        val draftKey = "draft-${layar}"
                        var judul by remember(layar) { mutableStateOf(drafRepository.ambil(draftKey)?.judul.orEmpty()) }
                        var deskripsi by remember(layar) { mutableStateOf(drafRepository.ambil(draftKey)?.deskripsi.orEmpty()) }
                        var lokasi by remember(layar) { mutableStateOf(drafRepository.ambil(draftKey)?.lokasi.orEmpty()) }
                        Text("${layar} · Form laporan dengan draf otomatis")
                        OutlinedTextField(judul, { judul = it; drafRepository.simpan(DrafLaporan(it, deskripsi, lokasi), draftKey) }, label = { Text("Judul laporan") })
                        OutlinedTextField(deskripsi, { deskripsi = it; drafRepository.simpan(DrafLaporan(judul, it, lokasi), draftKey) }, label = { Text("Deskripsi") })
                        OutlinedTextField(lokasi, { lokasi = it; drafRepository.simpan(DrafLaporan(judul, deskripsi, it), draftKey) }, label = { Text("Lokasi") })
                        Text("Perubahan tersimpan otomatis di database lokal.")
                        Button(onClick = { drafRepository.hapus(draftKey); judul = ""; deskripsi = ""; lokasi = "" }) { Text("Hapus draf") }
                    }
                }
            }
        }
    }
}

