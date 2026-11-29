package az.edu.bhos.todoapp.data

import az.edu.bhos.todoapp.data.remote.TodoRemoteData
import az.edu.bhos.todoapp.entities.TodoEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

interface TodoRepository {
    suspend fun saveTodo(data: TodoEntity)
    suspend fun getTodos(): List<TodoEntity>
}

class TodoRepositoryImpl(
    private val remoteData: TodoRemoteData
) : TodoRepository {

    override suspend fun saveTodo(data: TodoEntity) {
        val dateFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
        val todoDto = az.edu.bhos.todoapp.data.dto.TodoRemoteDto(
            id = data.id,
            title = data.title,
            completed = data.completed,
            weekday = data.weekday,
            createdAt = dateFormat.format(data.date)
        )
        remoteData.addTodo(todoDto)
    }

    override suspend fun getTodos(): List<TodoEntity> {
        return remoteData.getTodos().map {
            TodoEntity(it.id, it.title, it.completed, it.weekday, Date())
        }
    }
}
