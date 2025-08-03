package com.example.dailyquiz.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyquiz.data.interactor.QuestionInteractor
import com.example.dailyquiz.domain.model.Question
import com.example.dailyquiz.util.QuestionState
import com.example.dailyquiz.util.Resource
import kotlinx.coroutines.launch

class QuestionViewModel(
    val questionInteractor: QuestionInteractor
): ViewModel() {

    private val state = MutableLiveData<QuestionState>()
    fun getState(): LiveData<QuestionState> = state

    fun getQuestion() {
        viewModelScope.launch {
            questionInteractor
                .getQuestion()
                .collect { resource ->
                    when (resource) {
                        is Resource.Success -> {
                            processResult(resource.data)
                        }

                        is Resource.Error -> {
                            processError(resource.message.toString())
                        }
                    }
                }
        }
    }
    private fun processResult(data: List<Question>?) {
        if (data == null) {
            state.postValue(QuestionState.Error("Получены пустые данные"))
        } else {
            state.postValue(QuestionState.Content(data))
        }
    }

    private fun processError(message: String) {
        state.postValue(QuestionState.Error(message))
    }

}