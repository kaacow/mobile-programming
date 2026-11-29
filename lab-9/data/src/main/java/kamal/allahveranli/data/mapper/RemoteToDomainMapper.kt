package kamal.allahveranli.data.mapper

import kamal.allahveranli.data.remote.model.GetTodosResponseDto
import kamal.allahveranli.domain.model.Todo
import java.time.Instant

fun GetTodosResponseDto.toDomain() = Todo(
    id = id.toInt(),
    title = title,
    isCompleted = completed,
    createdAt = Instant.parse(createdAt),
    weekDay = weekday
)