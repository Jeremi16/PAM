package com.itera.pam.p3.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/** Penyimpanan in-memory bersama untuk form dan layar daftar. */
class PenyimpananLaporan(
    laporanAwal: List<Laporan> = contohLaporanP3,
) {
    private val _laporan = MutableStateFlow(laporanAwal)
    val laporan: StateFlow<List<Laporan>> = _laporan.asStateFlow()

    fun simpan(laporan: Laporan) {
        _laporan.update { daftar -> listOf(laporan) + daftar }
    }

    fun ambil(id: Int): Laporan? = _laporan.value.firstOrNull { it.id == id }
}
