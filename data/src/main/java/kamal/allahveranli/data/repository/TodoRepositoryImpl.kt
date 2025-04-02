package kamal.allahveranli.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kamal.allahveranli.data.local.TodoLocalDataSource
import kamal.allahveranli.data.mapper.toDomain
import kamal.allahveranli.data.mapper.toLocal
import kamal.allahveranli.data.mapper.toRemote
import kamal.allahveranli.data.remote.TodoApiService
import kamal.allahveranli.domain.model.Todo
import kamal.allahveranli.domain.repository.TodoRepository

class TodoRepositoryImpl(
    private val api: TodoApiService,
    private val todoLocalDataSource: TodoLocalDataSource
) : TodoRepository {

    override fun observeTodos(): Flow<List<Todo>> {
        val todos = todoLocalDataSource.observeTodos()

        return todos.map { list ->
            list.map {
                it.toDomain()
            }
        }
    }

    override suspend fun syncTodos() {
        val remoteTodos = api.getTodos()
        val localTodos = remoteTodos.map { it.toLocal() }
        todoLocalDataSource.insertTodos(localTodos)
    }

    override suspend fun addTodo(todo: Todo) {
        todoLocalDataSource.addTodo(todo.toLocal())
        api.addTodo(todo.toRemote())
    }
}