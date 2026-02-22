package domain.viikkotehtava1.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import domain.viikkotehtava1.data.model.Task
import domain.viikkotehtava1.data.repository.TaskRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class TaskViewModel(private val repository: TaskRepository) : ViewModel() {

    val allTasks: StateFlow<List<Task>> = repository.allTasks
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val pendingCount: StateFlow<Int> = allTasks.map { tasks ->
        tasks.count { !it.done }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = 0
    )

    fun addTask(title: String, description: String, priority: Int, dueDate: String) {
        viewModelScope.launch {
            val newTask = Task(
                title = title,
                description = description,
                priority = priority,
                dueDate = dueDate,
                done = false
            )
            repository.insert(newTask)
        }
    }

    fun toggleTask(task: Task) {
        viewModelScope.launch {
            repository.update(task.copy(done = !task.done))
        }
    }

    fun deleteTask(task: Task) = viewModelScope.launch {
        repository.delete(task)
    }

}