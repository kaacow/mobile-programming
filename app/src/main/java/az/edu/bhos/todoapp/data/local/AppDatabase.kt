package az.edu.bhos.todoapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import az.edu.bhos.todoapp.data.dto.TodoLocalDto

@Database(entities = [TodoLocalDto::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun todoDao(): TodoDao
}