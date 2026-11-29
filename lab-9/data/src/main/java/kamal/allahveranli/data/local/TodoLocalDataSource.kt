package kamal.allahveranli.data.local

import kotlinx.coroutines.flow.Flow
import kamal.allahveranli.data.local.model.TodoEntityDto

interface TodoLocalDataSource {

    fun observeTodos(): Flow<List<TodoEntityDto>>

    suspend fun addTodo(todo: TodoEntityDto)

    suspend fun insertTodos(todos: List<TodoEntityDto>)

}