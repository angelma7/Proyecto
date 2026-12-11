package com.example.firebase_angelma67.api

import retrofit2.http.GET
import retrofit2.http.Query

interface MealApiService {

    @GET("search.php")
    suspend fun buscarRecetas(
        @Query("s") nombre: String
    ): MealResponse
}