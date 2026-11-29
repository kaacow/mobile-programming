package kamal.allahveranli.data.mapper

import kamal.allahveranli.data.local.model.TodoEntityDto
import kamal.allahveranli.data.remote.model.GetTodosResponseDto

fun GetTodosResponseDto.toLocal() = TodoEntityDto(
    title = title,
    weekDay = weekday,
    isCompleted = completed,
    id = id.toInt(),
    createdAt = createdAt
)