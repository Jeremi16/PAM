package com.itera.pam.p3

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.itera.pam.p3.data.contohLaporanP3
import com.itera.pam.p3.layar.Bagian1BerpikirDeklaratif
import com.itera.pam.p3.layar.Bagian2TataLetak
import com.itera.pam.p3.layar.Bagian3KartuLazy
import com.itera.pam.p3.ui.LayarUtama

// Preview untuk screenshot statis tiap bagian P3.
// Preview menunjukkan render komponen; runtime Android/Desktop perlu diuji terpisah.

@Preview
@Composable
private fun PreviewBagian1() {
    MaterialTheme {
        Column(Modifier.verticalScroll(rememberScrollState())) {
            Bagian1BerpikirDeklaratif()
        }
    }
}

@Preview
@Composable
private fun PreviewBagian2() {
    MaterialTheme {
        Column(Modifier.verticalScroll(rememberScrollState())) {
            Bagian2TataLetak()
        }
    }
}

@Preview
@Composable
private fun PreviewBagian3() {
    MaterialTheme {
        Bagian3KartuLazy()
    }
}

@Preview
@Composable
private fun PreviewLayarUtama() {
    MaterialTheme {
        LayarUtama(semua = contohLaporanP3)
    }
}
