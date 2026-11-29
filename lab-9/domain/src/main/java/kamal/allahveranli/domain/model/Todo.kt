package kamal.allahveranli.domain.model

import java.time.Instant

data class Todo(
    val id: Int,
    val title: String,
    val isCompleted: Boolean,
    val createdAt: Instant,
    val weekDay: String
)