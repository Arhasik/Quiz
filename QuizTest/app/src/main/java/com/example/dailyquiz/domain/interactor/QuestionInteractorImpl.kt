package com.example.dailyquiz.domain.interactor

import com.example.dailyquiz.data.dto.QuestionDto
import com.example.dailyquiz.data.interactor.QuestionInteractor
import com.example.dailyquiz.domain.model.Question
import com.example.dailyquiz.domain.repository.QuestionRepository
import com.example.dailyquiz.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class QuestionInteractorImpl(private val repository: QuestionRepository): QuestionInteractor {
    override fun getQuestion(): Flow<Resource<List<Question>>> = flow {
        repository.getQuestion().collect { result ->
            emit(result)
        }
    }
}