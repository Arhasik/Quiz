package com.example.dailyquiz

import android.app.Application
import com.example.dailyquiz.di.dataModule
import com.example.dailyquiz.di.interctorModule
import com.example.dailyquiz.di.repositoryModule
import com.example.dailyquiz.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class App: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@App)
            modules(repositoryModule, interctorModule, viewModelModule, dataModule)
        }

    }
}