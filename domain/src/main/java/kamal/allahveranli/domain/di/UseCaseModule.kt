package kamal.allahveranli.domain.di

import kamal.allahveranli.domain.useCases.AddTodoUseCase
import kamal.allahveranli.domain.useCases.ObserveTodosUseCase
import org.koin.dsl.module

val useCaseModule = module {
    factory {
        ObserveTodosUseCase(repository = get())
    }
    factory {
        AddTodoUseCase(repository = get())
    }
}