package com.example.wisetoday.data.api

import com.example.wisetoday.data.model.AdviceResponse
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("advice")
    suspend fun getAdvice() : Response<AdviceResponse>
}