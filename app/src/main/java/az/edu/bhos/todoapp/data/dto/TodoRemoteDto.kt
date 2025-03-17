package az.edu.bhos.todoapp.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class TodoRemoteDto(
    val id: String,
    val title: String,
    val completed: Boolean,
    val weekday: String,
    val createdAt: String
)
