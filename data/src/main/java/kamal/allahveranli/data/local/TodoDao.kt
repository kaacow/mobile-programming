package kamal.allahveranli.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import kamal.allahveranli.data.local.model.TodoEntityDto

@Dao
interface TodoDao {

    @Query("select * from todos")
    fun getTodos(): Flow<List<TodoEntityDto>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addTodo(todo: TodoEntityDto)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTodos(todos: List<TodoEntityDto>)

}