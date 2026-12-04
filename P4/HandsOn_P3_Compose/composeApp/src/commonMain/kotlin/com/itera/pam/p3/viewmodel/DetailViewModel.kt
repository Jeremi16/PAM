package com.itera.pam.p3.viewmodel

import androidx.lifecycle.ViewModel
import com.itera.pam.p3.data.Laporan
import com.itera.pam.p3.data.PenyimpananLaporan
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import androidx.lifecycle.viewModelScope

sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data class Ada(val laporan: Laporan) : DetailUiState
    data object TidakDitemukan : DetailUiState
}

class DetailViewModel(
    id: Int,
    penyimpanan: PenyimpananLaporan,
) : ViewModel() {
    val uiState: StateFlow<DetailUiState> = penyimpanan.laporan
        .map { daftar -> daftar.firstOrNull { it.id == id }?.let(DetailUiState::Ada) ?: DetailUiState.TidakDitemukan }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DetailUiState.Memuat)
}
