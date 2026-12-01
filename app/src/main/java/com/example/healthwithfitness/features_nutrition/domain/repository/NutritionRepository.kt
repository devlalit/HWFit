package com.example.healthwithfitness.features_nutrition.domain.repository

import com.example.healthwithfitness.features_nutrition.domain.data.NutritionData
import kotlinx.coroutines.flow.Flow
import retrofit2.http.GET

interface NutritionRepository {
    @GET("nutrition")
    suspend fun getNutritionData():Flow<List<NutritionData>>
  }