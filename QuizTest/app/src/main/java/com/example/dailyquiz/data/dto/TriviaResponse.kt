package com.example.dailyquiz.data.dto

import com.google.gson.annotations.SerializedName

data class TriviaResponse(
    @SerializedName("response_code") val responseCode: Int,
    val results: List<QuestionDto>
)
