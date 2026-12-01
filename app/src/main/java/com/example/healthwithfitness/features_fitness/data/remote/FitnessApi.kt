package com.example.healthwithfitness.features_fitness.data.remote

import com.example.healthwithfitness.features_fitness.data.data.FitnessDto
import retrofit2.http.GET

interface FitnessApi {
    @GET("fitness")
    suspend fun getGetFitnessData(): List<FitnessDto>
}