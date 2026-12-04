package com.jeremi.laporkampus.profil

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ProfileUiState(
    val nama: String = "Jeremi Pison Efrat Sianturi",
    val subjudul: String = "PAM RA - Compose Multiplatform",
    val bio: String = "Mahasiswa Teknik Informatika Institut Teknologi Sumatera.",
    val namaEdit: String = "Jeremi Pison Efrat Sianturi",
    val bioEdit: String = "Mahasiswa Teknik Informatika Institut Teknologi Sumatera.",
    val sedangEdit: Boolean = false,
    val darkMode: Boolean = false,
)

class ProfileViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun mulaiEdit() = _uiState.update { it.copy(sedangEdit = true, namaEdit = it.nama, bioEdit = it.bio) }
    fun ubahNama(nilai: String) = _uiState.update { it.copy(namaEdit = nilai) }
    fun ubahBio(nilai: String) = _uiState.update { it.copy(bioEdit = nilai) }
    fun simpanEdit() = _uiState.update { it.copy(nama = it.namaEdit, bio = it.bioEdit, sedangEdit = false) }
    fun batalEdit() = _uiState.update { it.copy(namaEdit = it.nama, bioEdit = it.bio, sedangEdit = false) }
    fun ubahDarkMode(aktif: Boolean) = _uiState.update { it.copy(darkMode = aktif) }
}
