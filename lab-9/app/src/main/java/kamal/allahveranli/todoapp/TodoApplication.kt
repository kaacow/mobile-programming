package kamal.allahveranli.todoapp

import android.app.Application
import kamal.allahveranli.data.di.dataModule
import kamal.allahveranli.data.di.localModule
import kamal.allahveranli.data.di.remoteModule
import kamal.allahveranli.domain.di.useCaseModule
import kamal.allahveranli.presentation.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class TodoApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@TodoApplication)
            modules(
                localModule,
                remoteModule,
                dataModule,
                useCaseModule,
                viewModelModule
            )
        }
    }

}