package kamal.allahveranli.domain.repository

import kotlinx.coroutines.flow.Flow
import kamal.allahveranli.domain.model.Todo

interface TodoRepository {

    fun observeTodos(): Flow<List<Todo>>

    suspend fun syncTodos()

    suspend fun addTodo(todo: Todo)

}