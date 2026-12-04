package com.itera.pam.p3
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
    val repository = remember { CatatanRepository(DatabaseProvider.database) }
    val pref = remember { PreferensiRepository(DatabaseProvider.database) }
    var jumlahBuka by remember { mutableIntStateOf(pref.baca("jumlah_buka", "0").toIntOrNull() ?: 0) }
    val catatan by repository.getAll().collectAsState(initial = emptyList())
    LaunchedEffect(Unit) {
        jumlahBuka += 1
        pref.simpan("jumlah_buka", jumlahBuka.toString())
    }
    MaterialTheme {
        Scaffold { padding ->
            Column(Modifier.fillMaxSize().padding(padding).padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("P7 · Local Data Storage", style = MaterialTheme.typography.headlineSmall)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Beranda", "Latihan 1", "Latihan 2", "Latihan 3", "Solusi 1", "Solusi 2", "Solusi 3").forEach { item ->
                        TextButton(onClick = { layar = item }) { Text(item) }
                    }
                }
                when (layar) {
                    "Beranda" -> Text("Pilih salah satu latihan atau solusi. Database SQLite siap untuk Android, iOS, dan Desktop.")
                    "Latihan 1", "Solusi 1" -> {
                        Text("Hand-on 1 · Preferensi jumlah aplikasi dibuka")
                        Text("Aplikasi sudah dibuka $jumlahBuka kali.")
                        Button(onClick = { scope.launch { jumlahBuka += 1; pref.simpan("jumlah_buka", jumlahBuka.toString()) } }) { Text("Tambah kunjungan") }
                    }
                    "Latihan 2", "Solusi 2" -> {
                        Text("Hands-on 2 · SQLDelight repository")
                        Text("Jumlah catatan di database: ${catatan.size}")
                        Text("Gunakan Latihan 3 untuk menambah dan menghapus catatan dengan repository.")
                        Text("Repository menyediakan getAll(), tambah(), hapus(), dan jumlah().")
                    }
                    else -> {
                        Text("Hands-on 3 · Offline Notes")
                        Text("Catatan tersimpan secara lokal dan tetap tersedia tanpa internet.")
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(catatan, key = { it.id }) { note ->
                                Card { Row(Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Column { Text(note.judul, style = MaterialTheme.typography.titleMedium); Text(note.isi) }
                                    TextButton(onClick = { scope.launch { repository.hapus(note.id) } }) { Text("Hapus") }
                                } }
                            }
                        }
                        var judul by remember { mutableStateOf("") }
                        var isi by remember { mutableStateOf("") }
                        OutlinedTextField(judul, { judul = it }, label = { Text("Judul catatan") })
                        OutlinedTextField(isi, { isi = it }, label = { Text("Isi catatan") })
                        Button(onClick = { if (judul.isNotBlank() && isi.isNotBlank()) scope.launch { repository.tambah(judul.trim(), isi.trim()); judul = ""; isi = "" } }) { Text("Simpan catatan") }
                    }
                }
            }
        }
    }
}

