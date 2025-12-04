package com.example.taskapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.taskapp.data.local.TaskEntity
import com.example.taskapp.data.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class TaskViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    // Backing field
    private val _tasks = MutableStateFlow<List<TaskEntity>>(emptyList())
    val tasks: StateFlow<List<TaskEntity>> = _tasks.asStateFlow()

    init {
        // Collect from repository Flow and expose as StateFlow
        viewModelScope.launch {
            repository.allTasks.collectLatest { list ->
                _tasks.value = list
            }
        }
    }

    fun addTask(title: String, description: String, amountText: String?) {
        if (title.isBlank()) return  // simple validation, UI can also handle

        val amount = amountText?.toDoubleOrNull()

        val task = TaskEntity(
            title = title.trim(),
            description = description.trim(),
            amount = amount
        )

        viewModelScope.launch {
            repository.addTask(task)
        }
    }

    fun deleteTask(task: TaskEntity) {
        viewModelScope.launch {
            repository.deleteTask(task)
        }
    }
}
