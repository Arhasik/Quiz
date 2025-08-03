package com.example.dailyquiz.di

import com.example.dailyquiz.ui.DetailHistoryViewModel
import com.example.dailyquiz.ui.DifferentQuestionViewModel
import com.example.dailyquiz.ui.FilterViewModel
import com.example.dailyquiz.ui.HistoryViewModel
import com.example.dailyquiz.ui.QuestionViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel { FilterViewModel(get()) }
    viewModel { QuestionViewModel(get()) }
    viewModel { DifferentQuestionViewModel(get()) }
    viewModel { HistoryViewModel(get()) }
    viewModel { DetailHistoryViewModel(get()) }
}