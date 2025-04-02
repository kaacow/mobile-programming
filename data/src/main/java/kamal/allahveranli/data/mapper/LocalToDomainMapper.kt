package kamal.allahveranli.data.mapper

import kamal.allahveranli.data.local.model.TodoEntityDto
import kamal.allahveranli.domain.model.Todo
import java.time.Instant

fun TodoEntityDto.toDomain() = Todo(
    id = id,
    title = title,
    isCompleted = isCompleted,
    createdAt = Instant.parse(createdAt),
    weekDay = weekDay
)