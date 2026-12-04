package com.itera.pam.p3.data

import kotlinx.coroutines.CancellationException

sealed interface LaporanUiState {
    data object Loading : LaporanUiState
    data class Success(val laporan: List<Laporan>) : LaporanUiState
    data object Kosong : LaporanUiState
    data class Error(val message: String) : LaporanUiState
}

class SumberLaporanJaringan(
    private val api: ApiLaporan = ApiLaporan(),
    private val tutupClient: Boolean = true,
) {
    suspend fun muat(): LaporanUiState = try {
        val laporan = api.semua().map(LaporanDto::keLaporan)
        if (laporan.isEmpty()) LaporanUiState.Kosong else LaporanUiState.Success(laporan)
    } catch (error: CancellationException) {
        throw error
    } catch (error: Exception) {
        LaporanUiState.Error(pesanUntuk(error))
    }

    suspend fun satu(id: Int): Laporan? = try {
        api.satu(id).keLaporan()
    } catch (error: CancellationException) {
        throw error
    } catch (_: Exception) {
        null
    }

    suspend fun kirim(laporan: LaporanBaruDto): Result<Laporan> = try {
        Result.success(api.kirim(laporan).keLaporan())
    } catch (error: CancellationException) {
        throw error
    } catch (error: Exception) {
        Result.failure(IllegalStateException(pesanUntuk(error), error))
    }

    fun tutup() {
        if (tutupClient) api.close()
    }
}
