package kamal.allahveranli.data.di

import kamal.allahveranli.data.remote.TodoApiService
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val remoteModule = module {
    single {
        get<Retrofit>().create(TodoApiService::class.java)
    }
    single {
        Retrofit.Builder()
            .baseUrl("https://67d8512e00348dd3e2a7100d.mockapi.io")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}