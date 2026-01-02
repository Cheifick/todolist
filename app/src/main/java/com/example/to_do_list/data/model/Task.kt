package com.example.to_do_list.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Long  = 0L,
    val title: String,
    val description: String,
    val isDone: Boolean = false
)

