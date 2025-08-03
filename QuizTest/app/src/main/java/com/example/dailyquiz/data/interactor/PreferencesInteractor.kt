package com.example.dailyquiz.data.interactor

interface PreferencesInteractor {
    suspend fun saveFilterCategory(category: String)
    suspend fun saveFilterComplexity( complexity: String)
    suspend fun getFilterCategory(): String?
    suspend fun getFilterComplexity(): String?
    suspend fun clearFilter()
}