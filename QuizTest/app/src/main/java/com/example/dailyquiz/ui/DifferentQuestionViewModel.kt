package com.example.dailyquiz.ui

import android.content.SharedPreferences
import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.dailyquiz.domain.model.DetailQuestionResult
import com.example.dailyquiz.domain.model.QuestionResult
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DifferentQuestionViewModel(
    val sharedPreferences: SharedPreferences
) : ViewModel() {
    companion object {
        const val KEY_QUIZ_NUMBER = "quiz_number"
        const val KEY_QUIZ_PREFIX = "detail_quiz_key"
    }

    private var currentNumber: Int = 0
    private var newNumber: Int = 0
    private var countAnswer: Int = 0
    private var option = mutableListOf<String>()
    private var question: String = ""
    private var select: String = ""
    private var quizName: String = ""
    private val currentQuizDetailList = mutableListOf<DetailQuestionResult>()
    private var correctAnswer: String = ""
    private var questionNumber: Int = 0


    fun setQuestionResult(correctAnswer: Int) {
        countAnswer = correctAnswer
        currentNumber = sharedPreferences.getInt(KEY_QUIZ_NUMBER, 0)
        newNumber = currentNumber + 1
        quizName = "Quiz $newNumber"
        sharedPreferences.edit().putInt(KEY_QUIZ_NUMBER, newNumber).apply()
        saveQuiz()
        saveQuizByQuizName()
    }

    fun saveQuiz() {
        val sdf = SimpleDateFormat("d MMMM", Locale("ru"))
        val dateStr = sdf.format(Date())
        val result =
            dateStr.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale("ru")) else it.toString() }
        val currentDate = result
        val currentTime = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
        val history = QuestionResult(
            name = quizName,
            date = currentDate,
            countCorrectAnswer = countAnswer,
            time = currentTime
        )
        val savedJson = sharedPreferences.getString("model_key", null)
        val gson = Gson()
        val type = object : TypeToken<MutableList<QuestionResult>>() {}.type

        val currentList: MutableList<QuestionResult> = if (savedJson != null) {
            gson.fromJson(savedJson, type)
        } else {
            mutableListOf()
        }
        currentList.addAll(mutableListOf(history))

        val jsonString = gson.toJson(currentList)

        with(sharedPreferences.edit()) {
            putString("model_key", jsonString)
            apply()
        }
    }

    fun saveDetailQuiz(
        option: MutableList<String>,
        question: String,
        correctAnswer: String,
        questionNumber: Int
    ) {
        this.option = option
        this.question = question
        this.correctAnswer = correctAnswer
        this.questionNumber = questionNumber
    }
    fun saveSelectAnswer(select: String){
        this.select = select
    }

    fun saveDetailSp() {
        if (quizName.isEmpty()) {
            quizName = "Quiz $newNumber"
        }
        val detail = DetailQuestionResult(
            name = quizName,
            question = question,
            answer = option.toList(),
            correctAnswer = correctAnswer,
            answerUser = select,
            questionNumber = questionNumber
        )
        currentQuizDetailList.add(detail)
    }
    fun saveAllDetailsToSp() {
        if (quizName.isEmpty()) return

        val detailKey = "$KEY_QUIZ_PREFIX$quizName"
        val gson = Gson()
        val jsonString = gson.toJson(currentQuizDetailList)

        with(sharedPreferences.edit()) {
            putString(detailKey, jsonString)
            apply()
        }
        Log.e("detail", "Saved all questions: ${getDetailQuizResults(quizName)}")

        currentQuizDetailList.clear()
    }
    fun initQuizName() {
        currentNumber = sharedPreferences.getInt(KEY_QUIZ_NUMBER, 0)
        newNumber = currentNumber + 1
        quizName = "Quiz $newNumber"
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
    private fun saveQuizByQuizName() {
        val sdf = SimpleDateFormat("d MMMM", Locale("ru"))
        val dateStr = sdf.format(Date())
        val result =
            dateStr.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale("ru")) else it.toString() }
        val currentDate = result
        val currentTime = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())

        val history = QuestionResult(
            name = quizName,
            date = currentDate,
            countCorrectAnswer = countAnswer,
            time = currentTime
        )

        val gson = Gson()
        val type = object : TypeToken<MutableList<QuestionResult>>() {}.type

        val individualKey = "model_key_$quizName"

        val savedJson = sharedPreferences.getString(individualKey, null)
        val currentList: MutableList<QuestionResult> = if (savedJson != null) {
            gson.fromJson(savedJson, type)
        } else {
            mutableListOf()
        }
        currentList.add(history)

        val jsonString = gson.toJson(currentList)

        with(sharedPreferences.edit()) {
            putString(individualKey, jsonString)
            apply()
        }
    }
}