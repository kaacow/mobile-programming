package az.edu.bhos.todoapp.entities

import java.util.Date

data class TodoEntity(
    val id: String,
    val title: String,
    val completed: Boolean,
    val weekday: String,
    val date: Date
)