package kamal.allahveranli.data.di

import androidx.room.Room
import kamal.allahveranli.data.local.TodoDatabase
import kamal.allahveranli.data.local.TodoLocalDataSource
import kamal.allahveranli.data.local.TodoLocalDataSourceImpl
import kamal.allahveranli.data.remote.TodoApiService
import kamal.allahveranli.data.repository.TodoRepositoryImpl
import kamal.allahveranli.domain.repository.TodoRepository
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit

val localModule = module {

    single<TodoLocalDataSource> {
        TodoLocalDataSourceImpl(get())
    }
    single {
        get<TodoDatabase>().todoDao()
    }
    single {
        Room.databaseBuilder(
            androidContext(),
            TodoDatabase::class.java,
            "database"
        ).build()
    }
}
