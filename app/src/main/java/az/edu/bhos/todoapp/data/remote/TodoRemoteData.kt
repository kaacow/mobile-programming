package az.edu.bhos.todoapp.data.remote

import az.edu.bhos.todoapp.data.dto.TodoRemoteDto

interface TodoRemoteData {
    suspend fun getTodos(): List<TodoRemoteDto>
    suspend fun addTodo(todo: TodoRemoteDto): TodoRemoteDto
}

class TodoRemoteDataImpl(
    private val api: TodoAPI
) : TodoRemoteData {

    override suspend fun getTodos(): List<TodoRemoteDto> {
        return api.getTodos()
    }

    override suspend fun addTodo(todo: TodoRemoteDto): TodoRemoteDto {
        return api.addTodo(todo)
    }
}
