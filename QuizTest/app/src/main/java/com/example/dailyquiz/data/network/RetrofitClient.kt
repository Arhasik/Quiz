package com.example.dailyquiz.data.network

import com.example.dailyquiz.data.dto.TriviaResponse
import retrofit2.Response

class RetrofitClient (private val apiClient: ApiClient) : NetworkClient {
    override suspend fun doRequest(): Response<TriviaResponse> {
        return apiClient.getTriviaQuestions()
    }
}