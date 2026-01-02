package com.example.to_do_list.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.to_do_list.data.model.Task
import com.example.to_do_list.data.viewmodel.TaskViewModel

@Composable
fun TodoScreen(
    viewModel: TaskViewModel = viewModel()
) {
    val tasks by viewModel.tasks.collectAsState(initial = emptyList())

    var taskToEdit: Task? by remember { mutableStateOf(null) }
    var showTaskDialog by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    taskToEdit = null
                    showTaskDialog = true
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add task"
                )
            }
        }
    ) { padding ->
        if (tasks.isEmpty()) {
            EmptyTaskScreen {
                taskToEdit = null
                showTaskDialog = true
            }
        } else {
            TaskList(
                tasks = tasks,
                onTaskClick = { task ->
                    taskToEdit = task
                    showTaskDialog = true
                },
                onTaskCheckedChange = { task ->
                    viewModel.updateTask(task)
                },
                modifier = Modifier.padding(padding)
            )
        }

        if (showTaskDialog) {
            TaskDialog(
                task = taskToEdit,
                onSave = { title, description, isDone ->
                    val newTask = Task(
                        id = taskToEdit?.id ?: 0L,
                        title = title,
                        description = description,
                        isDone = isDone
                    )
                    if (taskToEdit == null) {
                        viewModel.addTask(newTask)
                    } else {
                        viewModel.updateTask(newTask)
                    }
                    taskToEdit = null
                    showTaskDialog = false
                },
                onDismiss = {
                    taskToEdit = null
                    showTaskDialog = false
                }
            )
        }
    }
}