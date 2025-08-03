package com.example.dailyquiz.domain.model

data class DetailQuestionResult(
    val name: String,
    val question: String,
    val answer: List<String>,
    val correctAnswer: String,
    val answerUser: String,
    val questionNumber: Int
)
