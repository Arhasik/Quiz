package com.example.dailyquiz.data.network

import com.example.dailyquiz.data.dto.TriviaResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiClient {
    @GET("api.php")
    suspend fun getTriviaQuestions(
        @Query("amount") amount: Int = 5,
        @Query("type") type: String = "multiple",
        @Query("category") category: Int? = null,
        @Query("difficulty") difficulty: String? = null
    ): retrofit2.Response<TriviaResponse>
}