package kamal.allahveranli.data.remote

import kamal.allahveranli.data.remote.model.AddTodoRequestDto
import kamal.allahveranli.data.remote.model.GetTodosResponseDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface TodoApiService {

    @GET("/todos")
    suspend fun getTodos() : List<GetTodosResponseDto>

    @POST("/todos")
    suspend fun addTodo(
        @Body
        requestBody: AddTodoRequestDto
    )

}