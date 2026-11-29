package az.edu.bhos.todoapp.data.remote

import az.edu.bhos.todoapp.data.dto.TodoRemoteDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface TodoAPI {
    @GET("notes")
    suspend fun getTodos(): List<TodoRemoteDto>

    @POST("notes")
    suspend fun addTodo(@Body todo: TodoRemoteDto): TodoRemoteDto
}
