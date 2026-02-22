package domain.viikkotehtava1.data.repository

import domain.viikkotehtava1.data.local.TaskDao
import domain.viikkotehtava1.data.model.Task

class TaskRepository(private val taskDao: TaskDao) {

    val allTasks = taskDao.getAllTasks()

    suspend fun insert(task: Task): Long = taskDao.insert(task)

    suspend fun update(task: Task) = taskDao.update(task)

    suspend fun delete(task: Task) = taskDao.delete(task)

    }
