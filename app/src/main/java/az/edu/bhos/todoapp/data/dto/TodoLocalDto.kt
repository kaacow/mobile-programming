package az.edu.bhos.todoapp.data.dto

import androidx.room.Entity
import androidx.room.PrimaryKey

// TODO: complete the entity class
@Entity(tableName = "todos")
data class TodoLocalDto(
    @PrimaryKey
    val id: String
)