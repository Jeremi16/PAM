package com.jeremi.laporkampus.profil

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Switch
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource

import myprofileapp_jeremi_124140195.shared.generated.resources.Res
import myprofileapp_jeremi_124140195.shared.generated.resources.compose_multiplatform

// ===== Tugas Praktikum My Profile App (Modul 3, Bagian 4.3) =====
//
// Rubrik: halaman profil berisi header (foto + nama), bio, dan daftar
// informasi (email, telepon, lokasi). Minimal tiga composable yang bisa
// dipakai ulang: ProfileHeader, ProfileCard, InfoItem (+ StatistikItem).
//
// Layout yang dipakai: Column (halaman), Row (baris info), Box (avatar bulat),
// Card, Text, Button, Icon, Image.

private data class InfoProfil(
    val label: String,
    val nilai: String,
    val ikon: ImageVector,
)

private val infoProfil = listOf(
    InfoProfil("Email", "jeremi.124140195@student.itera.ac.id", Icons.Default.Email),
    InfoProfil("Telepon", "0812-0000-0195", Icons.Default.Phone),
    InfoProfil("Lokasi", "Lampung Selatan, Lampung", Icons.Default.LocationOn),
)

@Composable
fun App() {
    val greeting = remember { Greeting() }
    // Bonus: animasi AnimatedVisibility untuk membuka/menutup bagian detail.
    var tampilkanDetail by remember { mutableStateOf(true) }

    val profileViewModel: ProfileViewModel = viewModel()
    val state by profileViewModel.uiState.collectAsState()

    MaterialTheme(colorScheme = if (state.darkMode) darkColorScheme() else lightColorScheme()) {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background)
                .safeContentPadding()
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Composable 1: header profil (avatar + nama + subjudul).
            ProfileHeader(
                nama = state.nama,
                subjudul = "${state.subjudul} - ${greeting.platform.name}",
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Composable 2: kartu berjudul yang menerima konten (slot API).
            ProfileCard(title = "Bio") {
                Text(
                    text = state.bio + " Di P4 ini saya mengembangkan LaporKampus dengan Compose Multiplatform.",
                )
            }

            if (state.sedangEdit) {
                ProfileCard(title = "Edit profil") {
                    OutlinedTextField(value = state.namaEdit, onValueChange = profileViewModel::ubahNama, label = { Text("Nama") })
                    OutlinedTextField(value = state.bioEdit, onValueChange = profileViewModel::ubahBio, label = { Text("Bio") }, minLines = 3)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = profileViewModel::simpanEdit) { Text("Simpan") }
                        Button(onClick = profileViewModel::batalEdit) { Text("Batal") }
                    }
                }
            } else {
                Button(onClick = profileViewModel::mulaiEdit) { Text("Edit profil") }
            }

            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Mode gelap")
                Switch(checked = state.darkMode, onCheckedChange = profileViewModel::ubahDarkMode)
            }

            ProfileCard(title = "Informasi") {
                infoProfil.forEach { info ->
                    // Composable 3: satu baris info yang bisa dipakai berkali-kali.
                    InfoItem(
                        label = info.label,
                        value = info.nilai,
                        ikon = info.ikon,
                    )
                }
            }

            Button(onClick = { tampilkanDetail = !tampilkanDetail }) {
                Text(if (tampilkanDetail) "Sembunyikan statistik" else "Tampilkan statistik")
            }

            AnimatedVisibility(visible = tampilkanDetail) {
                ProfileCard(title = "Statistik Modul 3") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        StatistikItem(angka = "10", keterangan = "Langkah modul", modifier = Modifier.weight(1f))
                        StatistikItem(angka = "3", keterangan = "Hands-on", modifier = Modifier.weight(1f))
                        StatistikItem(angka = "16", keterangan = "Soal tugas", modifier = Modifier.weight(1f))
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = greeting.greet() + " - NIM ${greeting.nim}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

// Composable 1: header dengan avatar bulat dan nama.
// Urutan modifier avatar: size -> clip -> background, supaya gambar dan warna
// latar ikut terpotong bulat.
@Composable
fun ProfileHeader(nama: String, subjudul: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center,
        ) {
            Image(
                painter = painterResource(Res.drawable.compose_multiplatform),
                contentDescription = "Foto profil $nama",
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .padding(24.dp),
                contentScale = ContentScale.Fit,
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = nama,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = subjudul,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

// Composable 2: kartu berjudul. Konten dikirim pemanggil lewat parameter
// lambda `content: @Composable ColumnScope.() -> Unit` (slot API).
@Composable
fun ProfileCard(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, style = MaterialTheme.typography.titleMedium)
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            content()
        }
    }
}

// Composable 3: satu baris informasi (ikon, label, nilai).
// Ikon bersifat hiasan karena labelnya sudah sebagai teks -> contentDescription null.
@Composable
fun InfoItem(
    label: String,
    value: String,
    ikon: ImageVector,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = ikon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(20.dp),
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(text = label, style = MaterialTheme.typography.labelMedium)
            Text(text = value, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

// Composable 4: kartu statistik kecil (dipakai di bagian bonus).
@Composable
fun StatistikItem(
    angka: String,
    keterangan: String,
    modifier: Modifier = Modifier,
) {
    Card(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(text = angka, style = MaterialTheme.typography.headlineSmall)
            Text(
                text = keterangan,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
