package kamal.allahveranli.data.di

import kamal.allahveranli.data.repository.TodoRepositoryImpl
import kamal.allahveranli.domain.repository.TodoRepository
import org.koin.dsl.module

val dataModule = module {
    single<TodoRepository> {
        TodoRepositoryImpl(get(), get())
    }
}