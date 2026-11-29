package kamal.allahveranli.presentation.di

import kamal.allahveranli.presentation.screens.HomeViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel {
        HomeViewModel(get(), get())
    }
}