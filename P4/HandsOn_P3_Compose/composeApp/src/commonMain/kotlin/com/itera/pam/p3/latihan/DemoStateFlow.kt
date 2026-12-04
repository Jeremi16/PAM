package com.itera.pam.p3.latihan

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

/** Contoh urutan alternatif untuk ditempel dan dijalankan di Kotlin Playground. */
fun main() = runBlocking {
    val state = MutableStateFlow("")
    val ui = launch { state.collect { println("UI menggambar: '$it'") } }
    delay(100); state.value = "AC"
    delay(100); state.value = "AC mati"
    delay(100); state.value = "AC"
    delay(100); state.value = "AC"
    delay(100); ui.cancel()
}
