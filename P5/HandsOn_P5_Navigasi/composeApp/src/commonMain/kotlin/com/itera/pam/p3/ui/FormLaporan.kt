package com.itera.pam.p3.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp

/** Kolom stateless: nilai turun, perubahan naik lewat callback. */
@Composable
fun KolomTeks(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    satuBaris: Boolean = true,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = modifier.fillMaxWidth(),
        singleLine = satuBaris,
        keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
    )
}

@Composable
fun FormLaporan(
    judul: String,
    lokasi: String,
    deskripsi: String,
    bisaKirim: Boolean,
    pesanGalat: String?,
    onJudulChange: (String) -> Unit,
    onLokasiChange: (String) -> Unit,
    onDeskripsiChange: (String) -> Unit,
    onKirim: () -> Unit,
    onKosongkan: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Buat laporan", style = MaterialTheme.typography.headlineSmall)
        KolomTeks("Judul", judul, onJudulChange)
        KolomTeks("Lokasi", lokasi, onLokasiChange)
        KolomTeks("Deskripsi", deskripsi, onDeskripsiChange, satuBaris = false)
        if (pesanGalat != null) Text(pesanGalat, color = MaterialTheme.colorScheme.error)
        Button(onClick = onKirim, enabled = bisaKirim, modifier = Modifier.fillMaxWidth()) {
            Text("Kirim laporan")
        }
        Button(onClick = onKosongkan, modifier = Modifier.fillMaxWidth()) { Text("Kosongkan") }
    }
}
