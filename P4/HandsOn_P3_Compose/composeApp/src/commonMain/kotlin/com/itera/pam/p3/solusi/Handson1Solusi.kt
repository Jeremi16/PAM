package com.itera.pam.p3.solusi

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.data.contohLaporanP3

// Hands-on 1: ProfileCard - SOLUSI.
//
// Rubrik: kartu profil, avatar bulat, nama tebal, bio abu-abu di dalam Card.
//
// Urutan modifier avatar: size(64.dp) -> clip(CircleShape) -> background(warna).
//   size dulu   : menentukan kotak 64dp x 64dp yang akan digambar.
//   clip lalu   : membatasi semua gambar sesudahnya ke bentuk lingkaran.
//   background  : digambar SETELAH clip, jadi warnanya ikut terpotong bulat.
// Kalau clip dan background ditukar, kotak warnanya persegi (tidak terpotong)
// karena background digambar lebih dulu daripada clip.

@Composable
fun ProfileCard(name: String, bio: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(4.dp),
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    // Avatar hiasan: nama sudah ada sebagai teks -> null.
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
            Column(
                modifier = Modifier
                    .padding(start = 12.dp)
                    .weight(1f),
            ) {
                Text(name, fontWeight = FontWeight.Bold)
                Text(bio, color = Color.Gray)
            }
        }
    }
}

@Composable
fun Handson1ScreenSolusi() {
    ProfileCard(
        name = "Jeremi Pison Efrat Sianturi",
        bio = "Mahasiswa Teknik Informatika ITERA - memantau ${contohLaporanP3.size} laporan LaporKampus",
    )
}
