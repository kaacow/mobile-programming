package az.edu.bhos.todoapp.data

import android.content.Context
import az.edu.bhos.todoapp.data.local.TodoLocalData
import az.edu.bhos.todoapp.data.local.TodoLocalDataImpl
import az.edu.bhos.todoapp.data.remote.TodoAPI
import az.edu.bhos.todoapp.data.remote.TodoRemoteData
import az.edu.bhos.todoapp.data.remote.TodoRemoteDataImpl
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object DataResolver {

    private var todoRemoteDataInstance: TodoRemoteData? = null

    private fun createTodoAPI(): TodoAPI {
        return Retrofit.Builder()
            .baseUrl("https://67d875c200348dd3e2a7842e.mockapi.io/api/v1/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TodoAPI::class.java)
    }

    private fun getOrCreateTodoRemoteDataSource(): TodoRemoteData {
        if (todoRemoteDataInstance == null) {
            val api = createTodoAPI()
            todoRemoteDataInstance = TodoRemoteDataImpl(api)
        }
        return todoRemoteDataInstance!!
    }

    fun getTodoRepository(): TodoRepository {
        return TodoRepositoryImpl(getOrCreateTodoRemoteDataSource())
    }
}
