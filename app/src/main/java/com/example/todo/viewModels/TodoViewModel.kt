package com.example.todo.viewModels

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class TodoViewModel : ViewModel() {
    // _task is private - only this class can modify it
    // This is a Compose-aware mutable list that holds all current task
    private val _tasks = mutableStateListOf<Task>()

    // tasks is public - the UI reads from the list but cannot modify it directly
    val tasks: List<Task> get() = _tasks

    // Counter used to generate unique IDs for new tasks
    private var _nextId = 1

    // Adds a new task to the list
    // Does nothing if the title is blank(empty or only spaces)
    fun addTask(title: String) {
        if (title.isBlank()) {
            return
        }

        _tasks.add(Task(id = _nextId, title = title.trim()))
        _nextId++
    }

    // Removes a task from the list by its id
    fun removeTask(id: Int) {
        _tasks.removeAll { it.id == id }
    }

    // get total number of tasks
    fun getTaskCount(): Int {
        return _tasks.size
    }

    // returns True if a task with the given title exists in the list
    fun containsTask(title: String): Boolean {
        return _tasks.any { it.title == title }
    }
}