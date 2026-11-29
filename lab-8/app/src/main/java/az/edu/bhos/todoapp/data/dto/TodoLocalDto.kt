package az.edu.bhos.todoapp.data.dto

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "todos")
data class TodoLocalDto(
    @PrimaryKey
    val id: String,
    val title: String,
    val completed: Boolean,
    val weekday: String,
    val createdAt: String
)