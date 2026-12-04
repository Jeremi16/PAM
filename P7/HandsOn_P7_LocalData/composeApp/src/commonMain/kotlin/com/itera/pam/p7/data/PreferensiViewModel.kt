package com.itera.pam.p7.data
import com.itera.pam.p7.db.AppDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

data class PreferensiUiState(val jumlahBuka: Int = 0)
class PreferensiViewModel(private val repository: PreferensiRepository) {
    suspend fun buka(): Int = withContext(Dispatchers.Default) {
        val next = repository.baca("jumlah_buka", "0").toIntOrNull().orZero() + 1
        repository.simpan("jumlah_buka", next.toString())
        next
    }
    private fun Int?.orZero() = this ?: 0
}
