package com.itera.pam.p3.viewmodel

import androidx.lifecycle.ViewModel
import com.itera.pam.p3.data.Laporan
import com.itera.pam.p3.data.PenyimpananLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val sedangMengirim: Boolean = false,
    val pesanGalat: String? = null,
) {
    val bisaKirim: Boolean
        get() = judul.trim().length >= 3 && lokasi.isNotBlank() && deskripsi.isNotBlank() && !sedangMengirim
}

class FormLaporanViewModel(private val penyimpanan: PenyimpananLaporan) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    fun ubahJudul(nilai: String) = _uiState.update {
        it.copy(
            judul = nilai,
            pesanGalat = if (nilai.isNotBlank() && nilai.trim().length < 3) {
                "Judul harus berisi minimal 3 huruf."
            } else null,
        )
    }
    fun ubahLokasi(nilai: String) = _uiState.update { it.copy(lokasi = nilai, pesanGalat = null) }
    fun ubahDeskripsi(nilai: String) = _uiState.update { it.copy(deskripsi = nilai, pesanGalat = null) }
    fun kosongkan() { _uiState.value = FormLaporanUiState() }

    fun kirim(): Boolean {
        val state = _uiState.value
        if (!state.bisaKirim) {
            val pesan = if (state.judul.trim().length < 3) {
                "Judul harus berisi minimal 3 huruf."
            } else {
                "Lengkapi lokasi dan deskripsi laporan."
            }
            _uiState.update { it.copy(pesanGalat = pesan) }
            return false
        }
        penyimpanan.simpan(
            Laporan(
                id = penyimpanan.laporan.value.maxOfOrNull { it.id }?.plus(1) ?: 1,
                judul = state.judul.trim(),
                lokasi = state.lokasi.trim(),
                fotoUrl = null,
                deskripsi = state.deskripsi.trim(),
            ),
        )
        kosongkan()
        return true
    }
}
