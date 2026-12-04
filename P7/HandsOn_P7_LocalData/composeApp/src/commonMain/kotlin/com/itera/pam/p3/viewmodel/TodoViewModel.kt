package com.itera.pam.p3.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class TodoItem(val id: Int, val teks: String, val selesai: Boolean = false)

data class TodoUiState(
    val input: String = "",
    val daftar: List<TodoItem> = emptyList(),
)

class TodoViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(TodoUiState())
    val uiState: StateFlow<TodoUiState> = _uiState.asStateFlow()
    private var idBerikutnya = 1

    fun onInputChange(teks: String) = _uiState.update { it.copy(input = teks) }

    fun addTodo() {
        val teks = _uiState.value.input.trim()
        if (teks.isBlank()) return
        _uiState.update { it.copy(input = "", daftar = it.daftar + TodoItem(idBerikutnya++, teks)) }
    }

    fun toggleTodo(id: Int) = _uiState.update { state ->
        state.copy(daftar = state.daftar.map { item -> if (item.id == id) item.copy(selesai = !item.selesai) else item })
    }
}
