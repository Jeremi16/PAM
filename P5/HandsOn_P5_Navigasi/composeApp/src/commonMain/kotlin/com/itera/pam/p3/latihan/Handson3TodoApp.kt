package com.itera.pam.p3.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.itera.pam.p3.viewmodel.TodoViewModel

@Composable
fun Handson3TodoApp(vm: TodoViewModel = viewModel()) {
    val state by vm.uiState.collectAsState()
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(value = state.input, onValueChange = vm::onInputChange, label = { Text("Todo baru") }, modifier = Modifier.fillMaxWidth())
        Button(onClick = vm::addTodo, enabled = state.input.isNotBlank()) { Text("Tambah Todo") }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            items(state.daftar, key = { it.id }) { todo ->
                Row(Modifier.fillMaxWidth().padding(4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(if (todo.selesai) "✓ ${todo.teks}" else todo.teks)
                    Checkbox(checked = todo.selesai, onCheckedChange = { vm.toggleTodo(todo.id) })
                }
            }
        }
    }
}
