package com.example.healthwithfitness.features_nutrition.data.remote

import com.example.healthwithfitness.features_nutrition.data.data.NutritionDto
import retrofit2.http.GET

interface NutritionApi {
    @GET("nutrition")
    suspend fun getNutritionData(): List<NutritionDto>
}