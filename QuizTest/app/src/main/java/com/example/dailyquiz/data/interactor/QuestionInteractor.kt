package com.example.dailyquiz.data.interactor

import com.example.dailyquiz.data.dto.QuestionDto
import com.example.dailyquiz.domain.model.Question
import com.example.dailyquiz.util.Resource
import kotlinx.coroutines.flow.Flow

interface QuestionInteractor {
    fun getQuestion(): Flow<Resource<List<Question>>>
}