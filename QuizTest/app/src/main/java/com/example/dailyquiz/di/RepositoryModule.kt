package com.example.dailyquiz.di


import android.content.Context
import android.content.SharedPreferences
import com.example.dailyquiz.data.repository.PreferencesRepositoryImpl
import com.example.dailyquiz.data.repository.QuestionRepositoryImpl
import com.example.dailyquiz.domain.repository.PreferencesRepository
import com.example.dailyquiz.domain.repository.QuestionRepository
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val repositoryModule = module {
    single<SharedPreferences> {
        androidContext().getSharedPreferences("my_prefs", Context.MODE_PRIVATE)
    }

    single<PreferencesRepository> {
        PreferencesRepositoryImpl(get())
    }
    single<QuestionRepository> {
        QuestionRepositoryImpl(get(),get())
    }
}