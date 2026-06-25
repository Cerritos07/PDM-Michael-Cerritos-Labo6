package com.example.laboratorio6.data.remote

import com.example.laboratorio6.data.model.User
import retrofit2.http.GET

data class MealResponse(
    val meals: List<User>
)

interface ApiService {

    @GET("search.php?s=")
    suspend fun getMeals(): MealResponse
}