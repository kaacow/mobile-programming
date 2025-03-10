package az.edu.bhos.todoapp.data.remote

import az.edu.bhos.todoapp.data.dto.TodoRemoteDto

interface TodoRemoteData {
    suspend fun getTodos(): List<TodoRemoteDto>
}

class TodoRemoteDataImpl(
    private val api: TodoAPI
) : TodoRemoteData {

    override suspend fun getTodos(): List<TodoRemoteDto> {
        // TODO: Implement the API
        return emptyList()
    }
}