package az.edu.bhos.todoapp.data

import android.content.Context
import androidx.room.Room
import az.edu.bhos.todoapp.data.local.AppDatabase
import az.edu.bhos.todoapp.data.local.TodoDao
import az.edu.bhos.todoapp.data.local.TodoLocalData
import az.edu.bhos.todoapp.data.local.TodoLocalDataImpl
import az.edu.bhos.todoapp.data.remote.TodoAPI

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

    // TODO: resolve TODO API

    // TODO: resolve Todo remote data
}