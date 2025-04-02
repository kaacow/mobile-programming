package kamal.allahveranli.domain.useCases

import kamal.allahveranli.domain.model.Todo
import kamal.allahveranli.domain.repository.TodoRepository

class AddTodoUseCase(
    private val repository: TodoRepository
) {

    suspend fun addTodo(todo: Todo) {
        repository.addTodo(todo)
    }

}