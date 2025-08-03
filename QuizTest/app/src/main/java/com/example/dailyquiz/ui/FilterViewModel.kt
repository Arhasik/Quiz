package com.example.dailyquiz.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyquiz.data.interactor.PreferencesInteractor
import kotlinx.coroutines.launch

class FilterViewModel(val preferencesInteractor: PreferencesInteractor): ViewModel() {
    private var category:String =""
    private var complexity:String =""

     fun saveFilter(category:String, complexity:String) {
        viewModelScope.launch {
            preferencesInteractor.saveFilterCategory(category)
            preferencesInteractor.saveFilterComplexity(complexity)
        }
    }
     fun gateFilterCategory(): String {
        viewModelScope.launch {
            category = preferencesInteractor.getFilterCategory() ?:""
        }
        return category
    }
     fun gateFilterComplexity(): String {
        viewModelScope.launch {
            complexity = preferencesInteractor.getFilterComplexity()?:""
        }
        return complexity
    }
}