package az.edu.bhos.todoapp.data

import az.edu.bhos.todoapp.entities.TodoEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

interface TodoRepository {
    suspend fun saveTodo(data: TodoEntity)
    fun observeTodoEntries(weekday: String?): Flow<List<TodoEntity>>
}

class TodoRepositoryImpl(
    private val localData: TodoLocalData,
) : TodoRepository {

    override suspend fun saveTodo(data: TodoEntity) {
        // TODO: Implement this method
    }

    override fun observeTodoEntries(weekday: String?): Flow<List<TodoEntity>> {
        // TODO: Implement this method
        // TODO: filter todos by weekday
        // TODO: if weekday is null, return all todos
        return flowOf(emptyList())
    }
}