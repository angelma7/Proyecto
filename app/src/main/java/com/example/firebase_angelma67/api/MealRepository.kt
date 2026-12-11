package com.example.firebase_angelma67.api

class MealRepository(
    private val api: MealApiService = RetrofitClient.api
) {

    suspend fun buscarRecetas(nombre: String): List<MealDto> {
        val respuesta = api.buscarRecetas(nombre)
        return respuesta.meals ?: emptyList()
    }
}