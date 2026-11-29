package az.edu.bhos.todoapp.data

import android.content.Context
import androidx.room.Room

object DataResolver {

    private var todoLocalDataInstance: TodoLocalData? = null

    private fun getDatabase(context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java, "app-database"
        ).build()
    }

    private fun getTodoDao(context: Context): TodoDao {
        return getDatabase(context).todoDao()
    }

    private fun createTodoLocalDataSource(context: Context): TodoLocalData {
        return TodoLocalDataImpl(getTodoDao(context))
    }

    private fun getOrCreateTodoLocalDataSource(context: Context): TodoLocalData {
        todoLocalDataInstance = todoLocalDataInstance ?: createTodoLocalDataSource(context)
        return todoLocalDataInstance!!
    }

    fun getTodoRepository(context: Context): TodoRepository {
        return TodoRepositoryImpl(getOrCreateTodoLocalDataSource(context))
    }
}