package com.itera.pam.p3.layar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.data.StatusLaporan
import com.itera.pam.p3.data.contohLaporanP3
import com.itera.pam.p3.ui.ArrangementChips
import com.itera.pam.p3.ui.DemoWeight
import com.itera.pam.p3.ui.FotoLaporan
import com.itera.pam.p3.ui.GayaArrangement
import com.itera.pam.p3.ui.KotakPaddingDemo
import com.itera.pam.p3.ui.LabelStatus
import com.itera.pam.p3.ui.LayarDaftar

// ===== Bagian 2: Column, Row, Box, dan Modifier =====
// "Coba ubah satu nilai, jalankan, lalu amati." Semua nilai di sini bisa diubah
// langsung dari layar supaya perbedaannya terlihat tanpa edit kode.

@Composable
fun Bagian2TataLetak(modifier: Modifier = Modifier) {
    var gaya by remember { mutableStateOf(GayaArrangement.SpacedBy) }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        // 2.1 LayarDaftar dengan tiga arrangement.
        Text("2.1 LayarDaftar - verticalArrangement", style = MaterialTheme.typography.titleSmall)
        ArrangementChips(dipilih = gaya, onPilih = { gaya = it })
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp),
        ) {
            LayarDaftar(semua = contohLaporanP3, gaya = gaya)
        }

        // 2.2 weight(2f) lokasi dan weight(1f) waktu.
        Text("2.2 BarisLokasi - weight(2f) dan weight(1f)", style = MaterialTheme.typography.titleSmall)
        DemoWeight()

        // 2.3 Box: label di atas foto, lalu urutan anak ditukar.
        Text("2.3 FotoLaporan - urutan anak Box", style = MaterialTheme.typography.titleSmall)
        Text(
            "Asli: foto dulu, label belakangan -> label terlihat",
            style = MaterialTheme.typography.labelMedium,
        )
        FotoLaporan(laporan = contohLaporanP3[1], modifier = Modifier.padding(vertical = 4.dp))
        Text(
            "Ditukar: label dulu, foto belakangan -> label tertutup",
            style = MaterialTheme.typography.labelMedium,
        )
        FotoLaporan(
            laporan = contohLaporanP3[1],
            modifier = Modifier.padding(vertical = 4.dp),
            labelDiAtas = false,
        )
        KotakPenjelasan(
            judul = "Kenapa label hilang?",
            isi = "Anak yang ditulis belakangan digambar paling atas. FotoAtauKosong " +
                "memakai fillMaxSize(), jadi ia menutup seluruh Box dan menimpa label " +
                "yang ditulis sebelumnya.",
        )
        androidx.compose.foundation.layout.Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text("LabelStatus:", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            LabelStatus(StatusLaporan.Baru)
            LabelStatus(StatusLaporan.Diproses("Pak Joko"))
            LabelStatus(StatusLaporan.Selesai("Beres"))
        }

        // 2.4 padding dan background.
        Text("2.4 padding(16.dp).background(...).padding(8.dp)", style = MaterialTheme.typography.titleSmall)
        KotakPaddingDemo(urutanAsli = true)
        Text("Pembanding: background() lebih dulu", style = MaterialTheme.typography.labelMedium)
        KotakPaddingDemo(urutanAsli = false)
        KotakPenjelasan(
            judul = "Yang diamati",
            isi = "Pada versi asli ada jarak transparan 16dp di luar kotak kuning, lalu " +
                "teks menjauh 8dp dari tepi dalam warna. Pada pembanding, warna menempel " +
                "ke tepi kotak abu-abu karena tidak ada padding di depannya.",
        )
    }
}
