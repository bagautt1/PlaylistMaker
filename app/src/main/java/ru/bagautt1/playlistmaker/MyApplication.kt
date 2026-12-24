package ru.bagautt1.playlistmaker

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import ru.bagautt1.playlistmaker.data.di.repositoryModule
import ru.bagautt1.playlistmaker.ui.view_model.SearchViewModel

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        val viewModelModule = module {
            viewModel { SearchViewModel(get()) }
        }
        startKoin {
            androidContext(this@MyApplication)
            modules(repositoryModule, viewModelModule)
        }
    }
}
