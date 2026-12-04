package com.itera.pam.p7.data
import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.itera.pam.p7.db.AppDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

data class LaporanOffline(val id: Long, val judul: String, val deskripsi: String, val lokasi: String, val status: String, val dibuatPada: Long)
class SumberLaporanOffline(private val db: AppDatabase) {
    fun pantauSemua(): Flow<List<LaporanOffline>> = db.laporanQueries.semua().asFlow().mapToList(Dispatchers.Default).map { rows -> rows.map { LaporanOffline(it.id, it.judul, it.deskripsi, it.lokasi, it.status, it.dibuat_pada) } }
    suspend fun segarkan(laporan: List<LaporanOffline>) = withContext(Dispatchers.Default) {
        db.transaction {
            db.laporanQueries.hapusSemua()
            laporan.forEach { db.laporanQueries.simpan(it.id, it.judul, it.deskripsi, it.lokasi, it.status, it.dibuatPada) }
        }
    }
    suspend fun cari(id: Long): LaporanOffline? = withContext(Dispatchers.Default) { db.laporanQueries.byId(id).executeAsOneOrNull()?.let { LaporanOffline(it.id,it.judul,it.deskripsi,it.lokasi,it.status,it.dibuat_pada) } }
}
data class DrafLaporan(val judul:String, val deskripsi:String, val lokasi:String)
class DrafRepository(private val db: AppDatabase) {
    fun ambil(kunci:String="form-laporan"): DrafLaporan? = db.drafQueries.ambilDraf(kunci).executeAsOneOrNull()?.let { DrafLaporan(it.judul,it.deskripsi,it.lokasi) }
    fun simpan(draf:DrafLaporan,kunci:String="form-laporan") { db.drafQueries.simpanDraf(kunci,draf.judul,draf.deskripsi,draf.lokasi,System.currentTimeMillis()) }
    fun hapus(kunci:String="form-laporan") { db.drafQueries.hapusDraf(kunci) }
}
