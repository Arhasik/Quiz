package com.example.dailyquiz.data.repository

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.example.dailyquiz.domain.repository.PreferencesRepository

class PreferencesRepositoryImpl(val sharedPreferences: SharedPreferences): PreferencesRepository {
    companion object {
        private const val KEY_CATEGORY = "KEY_CATEGORY"
        private const val KEY_COMPLEXITY = "KEY_COMPLEXITY"
    }

    override suspend fun saveFilterCategory(category: String) {
        sharedPreferences.edit {
            putString(KEY_CATEGORY, category)
        }
    }
    override suspend fun saveFilterComplexity(complexity: String) {
        sharedPreferences.edit {
            putString(KEY_COMPLEXITY, complexity)
        }
    }

    override suspend fun getFilterCategory(): String? {
        val filter = sharedPreferences.getString(KEY_CATEGORY, null)
        return filter
    }
    override suspend fun getFilterComplexity(): String? {
        val filter = sharedPreferences.getString(KEY_COMPLEXITY, null)
        return filter
    }

    override suspend fun clearFilter() {
        sharedPreferences.edit { clear() }
    }
}