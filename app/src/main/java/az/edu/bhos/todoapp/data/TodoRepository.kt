package az.edu.bhos.todoapp.data

import az.edu.bhos.todoapp.data.local.TodoLocalData
import az.edu.bhos.todoapp.data.remote.TodoRemoteData
import az.edu.bhos.todoapp.entities.TodoEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

interface TodoRepository {
    suspend fun saveTodo(data: TodoEntity)
    suspend fun getTodos(): List<TodoEntity>
}

class TodoRepositoryImpl(
    private val localData: TodoLocalData
    // TODO: Add remote data
) : TodoRepository {

    override suspend fun saveTodo(data: TodoEntity) {
        // TODO: Implement this method to save the data in remote
    }

    override suspend fun getTodos(): List<TodoEntity> {
        // TODO: Implement this method to get the data from remote
        return emptyList()
    }
}