package com.example.firebase_angelma67.api

import com.google.gson.annotations.SerializedName

data class MealResponse(
    @SerializedName("meals")
    val meals: List<MealDto>?
)

data class MealDto(
    @SerializedName("idMeal")
    val id: String,

    @SerializedName("strMeal")
    val nombre: String,

    @SerializedName("strMealThumb")
    val imagen: String?,

    @SerializedName("strInstructions")
    val instrucciones: String?
)