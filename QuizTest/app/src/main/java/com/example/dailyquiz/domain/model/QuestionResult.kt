package com.example.dailyquiz.domain.model

data class QuestionResult(
    val name: String,
    val date: String,
    val countCorrectAnswer: Int,
    val time: String
)
