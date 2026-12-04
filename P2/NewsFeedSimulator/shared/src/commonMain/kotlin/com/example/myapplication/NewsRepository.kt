package com.example.myapplication

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

data class News(
    val id: Int,
    val title: String,
    val category: String
)

// Versi yang sudah ditampilkan: judul sudah diberi label kategori.
data class NewsDisplay(
    val id: Int,
    val displayTitle: String,
    val category: String
)

object NewsRepository {
    val categories = listOf("Teknologi", "Olahraga", "Politik")

    // 1. Flow yang mensimulasikan berita baru masuk setiap 2 detik.
    fun newsFeed(): Flow<News> = flow {
        var i = 1
        while (true) {
            val cat = categories[(i - 1) % categories.size]
            emit(News(id = i, title = "Berita #$i seputar $cat", category = cat))
            i++
            delay(2000)
        }
    }

    // 5. Coroutines: mengambil detail berita secara async.
    suspend fun fetchDetail(news: News): String {
        delay(800) // simulasi panggilan jaringan
        return "Detail ${news.title}\nKategori: ${news.category}\nIni isi lengkap berita, diambil secara async."
    }
}
