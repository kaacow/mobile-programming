package kamal.allahveranli.data.mapper

import kamal.allahveranli.data.remote.model.AddTodoRequestDto
import kamal.allahveranli.domain.model.Todo
import java.time.ZoneId

fun Todo.toRemote() = AddTodoRequestDto(
    completed = isCompleted,
    createdAt = createdAt.toString(),
    id = id.toString(),
    title = title,
    weekday = weekDay
)