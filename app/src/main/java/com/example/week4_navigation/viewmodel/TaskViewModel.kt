package com.example.week4_navigation.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import com.example.week4_navigation.model.Task
import com.example.week4_navigation.model.mockTasks


class TaskViewModel : ViewModel() {

    private val _tasks = MutableStateFlow(mockTasks)
    val tasks: StateFlow<List<Task>> = _tasks

    fun addTask(task: Task) {
        _tasks.update { it + task }
    }

    fun toggleDone(id: Int) {
        _tasks.update { list ->
            list.map { if (it.id == id) it.copy(done = !it.done) else it }
        }
    }

    fun removeTask(id: Int) {
        _tasks.update { it.filterNot { task -> task.id == id } }
    }

    fun updateTask(updatedTask: Task) {
        _tasks.update { list ->
            list.map { if (it.id == updatedTask.id) updatedTask else it }
        }
    }

    fun filterByDone(done: Boolean) {
        _tasks.update { it.filter { task -> task.done == done } }
    }

    fun sortByDueDate() {
        _tasks.update { it.sortedBy { task -> task.dueDate } }
    }

    fun resetTasks() {
        _tasks.value = mockTasks
    }
}