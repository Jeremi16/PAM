package com.itera.pam.p3.viewmodel

import androidx.lifecycle.ViewModel
import com.itera.pam.p3.data.Laporan
import com.itera.pam.p3.data.LaporanUiState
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

class FormLaporanViewModel(private val sumber: LaporanJaringanViewModel) : ViewModel() {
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

    fun kirim(selesai: (Boolean) -> Unit) {
        val state = _uiState.value
        if (!state.bisaKirim) {
            val pesan = if (state.judul.trim().length < 3) {
                "Judul harus berisi minimal 3 huruf."
            } else {
                "Lengkapi lokasi dan deskripsi laporan."
            }
            _uiState.update { it.copy(pesanGalat = pesan) }
            selesai(false)
            return
        }
        _uiState.update { it.copy(sedangMengirim = true, pesanGalat = null) }
        sumber.kirim(state.judul.trim(), state.lokasi.trim(), state.deskripsi.trim()) { hasil ->
            hasil.fold(
                onSuccess = {
                    kosongkan()
                    selesai(true)
                },
                onFailure = { error ->
                    _uiState.update { it.copy(sedangMengirim = false, pesanGalat = error.message ?: "Laporan gagal dikirim.") }
                    selesai(false)
                },
            )
        }
    }
}
