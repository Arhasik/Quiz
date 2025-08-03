package com.example.dailyquiz.domain.repository

import com.example.dailyquiz.domain.model.Question
import com.example.dailyquiz.util.Resource
import kotlinx.coroutines.flow.Flow

interface QuestionRepository {
    fun getQuestion(): Flow<Resource<List<Question>>>
}