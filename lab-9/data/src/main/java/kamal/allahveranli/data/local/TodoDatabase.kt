package kamal.allahveranli.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import kamal.allahveranli.data.local.model.TodoEntityDto

@Database(entities = [TodoEntityDto::class], version = 1)
abstract class TodoDatabase : RoomDatabase() {

    abstract fun todoDao(): TodoDao

}