package kamal.allahveranli.data.mapper

import kamal.allahveranli.data.local.model.TodoEntityDto
import kamal.allahveranli.domain.model.Todo

fun Todo.toLocal() = TodoEntityDto(
    title = title,
    weekDay = weekDay,
    isCompleted = isCompleted,
    createdAt = createdAt.toString(),
    id = id
)