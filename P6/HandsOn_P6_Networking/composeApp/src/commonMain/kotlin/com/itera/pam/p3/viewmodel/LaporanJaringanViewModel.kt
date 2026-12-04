package com.itera.pam.p3.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itera.pam.p3.data.Laporan
import com.itera.pam.p3.data.LaporanBaruDto
import com.itera.pam.p3.data.LaporanUiState
import com.itera.pam.p3.data.SumberLaporanJaringan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LaporanJaringanViewModel(
    private val sumber: SumberLaporanJaringan = SumberLaporanJaringan(),
) : ViewModel() {
    private val _state = MutableStateFlow<LaporanUiState>(LaporanUiState.Loading)
    val state: StateFlow<LaporanUiState> = _state.asStateFlow()

    fun muat() {
        viewModelScope.launch { _state.value = sumber.muat() }
    }

    fun kirim(judul: String, lokasi: String, deskripsi: String, selesai: (Result<Laporan>) -> Unit) {
        viewModelScope.launch {
            val hasil = sumber.kirim(LaporanBaruDto(title = judul, body = "$lokasi\n$deskripsi"))
            hasil.onSuccess { laporan ->
                val daftarLama = (_state.value as? LaporanUiState.Success)?.laporan.orEmpty()
                _state.value = LaporanUiState.Success(listOf(laporan) + daftarLama)
            }
            selesai(hasil)
        }
    }

}
