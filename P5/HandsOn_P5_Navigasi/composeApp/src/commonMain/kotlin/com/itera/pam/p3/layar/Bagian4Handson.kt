package com.itera.pam.p3.layar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.latihan.Handson1Screen
import com.itera.pam.p3.latihan.Handson2Screen
import com.itera.pam.p3.latihan.Handson3Screen

// ===== Bagian 4.1: Hands-on =====
// Latihan 1 dan 3 wajib, latihan 2 kalau sempat. Di layar ini ditampilkan
// versi latihan (template TODO); versi jawaban ada di menu "Solusi".

@Composable
fun Bagian4Handson(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text("Hands-on 1 - ProfileCard", style = MaterialTheme.typography.titleSmall)
        Handson1Screen()

        Text("Hands-on 3 - Product List", style = MaterialTheme.typography.titleSmall)
        Handson3Screen()

        Text("Hands-on 2 - Login Form (kalau sempat)", style = MaterialTheme.typography.titleSmall)
        Handson2Screen()

        KotakCatatan(
            judul = "Masalah Pertemuan 4",
            isi = "Form tidak mau diketik karena value TextField tidak pernah diubah di " +
                "onValueChange. Isinya hilang saat diputar karena remember di-reset ketika " +
                "Activity dibuat ulang; pakai rememberSaveable (lihat Solusi 2).",
        )
    }
}

@Composable
private fun KotakCatatan(judul: String, isi: String) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(judul, style = MaterialTheme.typography.labelLarge)
            Text(
                text = isi,
                style = MaterialTheme.typography.bodySmall,
                fontFamily = FontFamily.Monospace,
                color = Color(0xFF3A3A3A),
            )
        }
    }
}
