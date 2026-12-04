package com.itera.pam.p3.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

const val ALAMAT_API = "https://jsonplaceholder.typicode.com"

@Serializable
data class LaporanDto(
    val userId: Int = 1,
    val id: Int = 0,
    val title: String,
    val body: String,
)

@Serializable
data class LaporanBaruDto(
    val userId: Int = 1,
    val title: String,
    val body: String,
)

fun buatClient(ignoreUnknownKeys: Boolean = true): HttpClient = HttpClient {
    install(ContentNegotiation) {
        json(Json { this.ignoreUnknownKeys = ignoreUnknownKeys })
    }
}

class ApiLaporan(
    internal val client: HttpClient = buatClient(),
    private val baseUrl: String = ALAMAT_API,
) {
    suspend fun semua(): List<LaporanDto> = client.get("$baseUrl/posts").body()

    suspend fun satu(id: Int): LaporanDto = client.get("$baseUrl/posts/$id").body()

    suspend fun kirim(laporan: LaporanBaruDto): LaporanDto =
        client.post("$baseUrl/posts") {
            contentType(ContentType.Application.Json)
            setBody(laporan)
        }.body()

    fun close() = client.close()
}

fun pesanUntuk(error: Throwable): String = when (error) {
    is HttpRequestTimeoutException -> "Server terlalu lama menjawab. Coba lagi."
    is ClientRequestException -> if (error.response.status.value == 404) {
        "Data tidak ditemukan."
    } else {
        "Permintaan ditolak server."
    }
    is ServerResponseException -> "Server sedang bermasalah. Coba lagi nanti."
    else -> "Tidak bisa terhubung. Periksa internet."
}

fun LaporanDto.keLaporan(): Laporan = Laporan(
    id = id,
    judul = title,
    lokasi = "Kampus ITERA",
    fotoUrl = null,
    status = StatusLaporan.Baru,
    waktu = "20260101-0000",
    deskripsi = body,
)
