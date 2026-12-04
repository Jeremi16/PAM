package com.itera.pam.p7.data
import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.itera.pam.p7.db.AppDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

data class CatatanItem(val id: Long, val judul: String, val isi: String, val dibuatPada: String)
class CatatanRepository(private val db: AppDatabase) {
    fun getAll() = db.catatanQueries.selectAll().asFlow().mapToList(Dispatchers.Default).map { rows -> rows.map { CatatanItem(it.id, it.judul, it.isi, it.dibuat_pada) } }
    suspend fun tambah(judul: String, isi: String) = withContext(Dispatchers.Default) { db.catatanQueries.insert(judul, isi, System.currentTimeMillis().toString()) }
    suspend fun hapus(id: Long) = withContext(Dispatchers.Default) { db.catatanQueries.delete(id) }
    suspend fun jumlah(): Long = withContext(Dispatchers.Default) { db.catatanQueries.count().executeAsOne() }
}
class PreferensiRepository(private val db: AppDatabase) {
    fun baca(kunci: String, default: String = "0"): String = db.preferensiQueries.selectNilai(kunci).executeAsOneOrNull() ?: default
    fun simpan(kunci: String, nilai: String) { db.preferensiQueries.simpan(kunci, nilai) }
}
