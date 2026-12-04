package com.itera.pam.p3.viewmodel

import androidx.lifecycle.ViewModel
import com.itera.pam.p3.data.Laporan
import com.itera.pam.p3.data.SumberLaporanJaringan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope

sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data class Ada(val laporan: Laporan) : DetailUiState
    data object TidakDitemukan : DetailUiState
}

class DetailViewModel(
    id: Int,
    private val sumber: SumberLaporanJaringan,
) : ViewModel() {
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Memuat)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            _uiState.value = sumber.satu(id)?.let(DetailUiState::Ada) ?: DetailUiState.TidakDitemukan
        }
    }
}
