package az.edu.bhos.todoapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import az.edu.bhos.todoapp.data.dto.TodoLocalDto
import kotlinx.coroutines.flow.Flow

@Dao
interface TodoDao {

    @Insert (onConflict = OnConflictStrategy.REPLACE)
    suspend fun save(todo: TodoLocalDto)

    @Query("SELECT * FROM todos")
    fun observeItems() : Flow<List<TodoLocalDto>>

}