package az.edu.bhos.todoapp.data

import az.edu.bhos.todoapp.data.dto.TodoLocalDto
import az.edu.bhos.todoapp.entities.TodoEntity
import az.edu.bhos.todoapp.tools.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map

interface TodoRepository {
    suspend fun saveTodo(data: TodoEntity)
    fun observeTodoEntries(weekday: String?): Flow<List<TodoEntity>>
}

class TodoRepositoryImpl(
    private val localData: TodoLocalData
) : TodoRepository {

    override suspend fun saveTodo(data: TodoEntity) {
        localData.save(
            TodoLocalDto(
                id = data.id,
                title = data.title,
                completed = data.completed,
                weekday = data.weekday,
            )
        )
    }

    override fun observeTodoEntries(weekday: String?): Flow<List<TodoEntity>> {
        return localData.observeItems()
            .map { dtos -> dtos.filter { it.weekday == weekday }.map { it.toEntity() } }
    }

}