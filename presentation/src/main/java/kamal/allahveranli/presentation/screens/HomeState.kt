package kamal.allahveranli.presentation.screens

import kamal.allahveranli.domain.model.Todo

data class HomeState(
    val todos: List<Todo>,
    val filteredTodos: List<Todo>,
    val newTodoText: String,
    val selectedWeekDay: WeekDay?
)