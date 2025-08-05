package com.example.wisetoday.repository

import com.example.wisetoday.data.api.RetrofitClient
import com.example.wisetoday.data.model.AdviceResponse

class AdviceRepository {

    private val api = RetrofitClient.apiService

    suspend fun getAdvice() : AdviceResponse? {
        return try {
            val response = api.getAdvice()
            if (response.isSuccessful) {
                response.body()
            } else {
                null
            }
        }catch (e : Exception) {
            null
        }
    }
}