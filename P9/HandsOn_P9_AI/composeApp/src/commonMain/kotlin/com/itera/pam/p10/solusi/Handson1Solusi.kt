package com.itera.pam.p10.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p10.AiRepository
import com.itera.pam.p10.GEMINI_BASE_URL
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

// Hands-on 1: RealAiRepository memanggil Gemini generateContent.
// Nama model dicocokkan dengan dokumentasi ai.google.dev.
const val MODEL_GEMINI = "gemini-2.0-flash"

@Serializable data class GeminiPart(val text: String)
@Serializable data class GeminiContent(val parts: List<GeminiPart>)
@Serializable data class GenerationConfig(val responseMimeType: String)
@Serializable data class GeminiRequest(
    val contents: List<GeminiContent>,
    val generationConfig: GenerationConfig
)
@Serializable data class GeminiCandidate(val content: GeminiContent? = null)
@Serializable data class GeminiResponse(val candidates: List<GeminiCandidate>? = null)

class RealAiRepository(
    private val kunci: String = kunciGemini(),
    private val client: HttpClient = HttpClient {
        expectSuccess = true   // 4xx/5xx menjadi exception -> Result.failure
        install(ContentNegotiation) { json(Json { ignoreUnknownKeys = true }) }
        install(HttpTimeout) { requestTimeoutMillis = 15_000 }
    }
) : AiRepository {

    override suspend fun ask(prompt: String): Result<String> = try {
        val badan = GeminiRequest(
            contents = listOf(GeminiContent(listOf(GeminiPart(prompt)))),
            generationConfig = GenerationConfig(responseMimeType = "text/plain")
        )
        val jawab: GeminiResponse = client.post("$GEMINI_BASE_URL/$MODEL_GEMINI:generateContent") {
            parameter("key", kunci)
            contentType(ContentType.Application.Json)
            setBody(badan)
        }.body()
        val teks = jawab.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
            ?: error("Tidak ada jawaban dari Gemini (mungkin kena safety filter)")
        Result.success(teks)
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }
}

@Composable
fun Handson1ScreenSolusi() {
    var input by remember { mutableStateOf("Apa itu Kotlin Multiplatform? Jawab singkat.") }
    var result by remember { mutableStateOf("(belum ada jawaban)") }
    val scope = rememberCoroutineScope()
    val repository = remember { RealAiRepository() }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 1: Panggil Gemini API")
        Text("Kunci diambil dari local.properties (GEMINI_API_KEY).")
        OutlinedTextField(value = input, onValueChange = { input = it }, label = { Text("Pertanyaan") })
        Button(onClick = {
            scope.launch {
                result = repository.ask(input).fold(
                    onSuccess = { it },
                    onFailure = { "Error: ${it.message}" }
                )
            }
        }) { Text("Tanya AI (Real)") }
        Text(result)
    }
}
