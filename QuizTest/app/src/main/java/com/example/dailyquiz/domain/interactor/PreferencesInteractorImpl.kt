package com.example.dailyquiz.domain.interactor

import com.example.dailyquiz.data.interactor.PreferencesInteractor
import com.example.dailyquiz.domain.repository.PreferencesRepository

class PreferencesInteractorImpl(val repository: PreferencesRepository): PreferencesInteractor {
    override suspend fun saveFilterCategory(category: String) {
       return repository.saveFilterCategory(category)
    }

    override suspend fun saveFilterComplexity(complexity: String) {
        return repository.saveFilterComplexity(complexity)
    }

    override suspend fun getFilterCategory(): String? {
        return repository.getFilterCategory()
    }

    override suspend fun getFilterComplexity(): String? {
       return repository.getFilterComplexity()
    }

    override suspend fun clearFilter() {
       return repository.clearFilter()
    }
}