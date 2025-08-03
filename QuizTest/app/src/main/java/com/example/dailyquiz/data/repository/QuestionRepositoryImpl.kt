package com.example.dailyquiz.data.repository

import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import com.example.dailyquiz.data.dto.QuestionDto
import com.example.dailyquiz.data.network.ApiClient
import com.example.dailyquiz.data.network.NetworkClient
import com.example.dailyquiz.domain.model.Question
import com.example.dailyquiz.domain.repository.QuestionRepository
import com.example.dailyquiz.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class QuestionRepositoryImpl(
    private val apiClient: ApiClient,
    private val sharedPreferences: SharedPreferences
) : QuestionRepository {
    override fun getQuestion(): Flow<Resource<List<Question>>> = flow {
        var complexity = sharedPreferences.getString("KEY_COMPLEXITY", null)
        Log.e("complexity","$complexity")

        complexity = when (complexity?.trim()) {
            "Высокая" -> "hard"
            "Средняя" -> "medium"
            "Низкая" -> "easy"
            else -> "easy"
        }
        val safeDifficulty: String = complexity


        try {
            val response = apiClient.getTriviaQuestions(
                amount = 5,
                type = "multiple",
                category = 9,
                difficulty = safeDifficulty
            )

            if (response.isSuccessful) {
                val triviaResponse = response.body()
                if (triviaResponse != null && triviaResponse.responseCode == 0) {
                    val questions = triviaResponse.results.map { it.toQuestion() }
                    emit(Resource.Success(questions))
                } else {
                    emit(Resource.Error("Пустой или некорректный ответ от сервера"))
                }
            } else {
                val errorMsg = "Ошибка: ${response.code()} - ${response.message()}"
                emit(Resource.Error(errorMsg))
                if (response.code() == 400) {
                    Log.d("QuestionRepository", "Нет вопросов")
                }
            }
        } catch (e: Exception) {
            emit(Resource.Error("Сетевая ошибка: ${e.message}"))
        }
    }

    private fun QuestionDto.toQuestion(): Question {
        return Question(
            category = this.category,
            type = this.type,
            difficulty = this.difficulty,
            question = this.question,
            correctAnswer = this.correctAnswer,
            incorrectAnswers = this.incorrectAnswers
        )
    }
}