package com.example.dailyquiz.di

import com.example.dailyquiz.data.interactor.PreferencesInteractor
import com.example.dailyquiz.data.interactor.QuestionInteractor
import com.example.dailyquiz.domain.interactor.PreferencesInteractorImpl
import com.example.dailyquiz.domain.interactor.QuestionInteractorImpl
import org.koin.dsl.module

val interctorModule = module {
    single<PreferencesInteractor> {
        PreferencesInteractorImpl(get())
    }
    single<QuestionInteractor> {
        QuestionInteractorImpl(get())
    }
}