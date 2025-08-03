package com.example.dailyquiz.data.network

import com.example.dailyquiz.data.dto.TriviaResponse

interface NetworkClient {
    suspend fun doRequest(): retrofit2.Response<TriviaResponse>
}