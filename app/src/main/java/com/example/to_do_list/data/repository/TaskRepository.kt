package com.example.to_do_list.data.repository

import com.example.to_do_list.data.dao.TaskDao
import com.example.to_do_list.data.model.Task
import kotlinx.coroutines.flow.Flow

class TaskRepository(private val taskDao: TaskDao) {
    fun getAllTasks(): Flow<List<Task>> {
        return taskDao.getAllTasks()
    }
    suspend fun insertTask(task: Task) {
        taskDao.insert(task)
    }
    suspend fun updateTask(task: Task) {
        taskDao.updateTask(task)
        }
}