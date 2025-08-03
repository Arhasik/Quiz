package com.example.dailyquiz.ui

import android.content.SharedPreferences
import androidx.lifecycle.ViewModel
import com.example.dailyquiz.domain.model.DetailQuestionResult
import com.example.dailyquiz.domain.model.QuestionResult
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class DetailHistoryViewModel(val sharedPreferences: SharedPreferences) : ViewModel() {
    companion object {
        const val KEY_QUIZ_PREFIX = "detail_quiz_key"
        const val MODEL_KEY = "model_key_"
    }
    fun getDetailQuizResults(quizName: String): List<DetailQuestionResult> {
        val detailKey = "$KEY_QUIZ_PREFIX$quizName"
        val savedDetailJson = sharedPreferences.getString(detailKey, null)
        val gson = Gson()
        val type = object : TypeToken<MutableList<DetailQuestionResult>>() {}.type
        return if (savedDetailJson != null) {
            gson.fromJson(savedDetailJson, type)
        } else {
            emptyList()
        }
    }
    fun getQuizResults(quizName: String): Int {
        val gson = Gson()
        val type = object : TypeToken<List<QuestionResult>>() {}.type
        val savedJson = sharedPreferences.getString("$MODEL_KEY$quizName", null)
        if (savedJson != null) {
            val list: List<QuestionResult> = gson.fromJson(savedJson, type)
            val quiz = list.find { it.name == quizName }
            return quiz?.countCorrectAnswer ?: 0
        }
        return 0
    }
}