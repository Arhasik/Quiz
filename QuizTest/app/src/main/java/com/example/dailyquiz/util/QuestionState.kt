package com.example.dailyquiz.util

import com.example.dailyquiz.domain.model.Question

sealed interface QuestionState {
    data class Empty(val message: String) : QuestionState
    data class Error(val message: String) : QuestionState
    data class Content(val data: List<Question>) : QuestionState
}
