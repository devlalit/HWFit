package com.example.healthwithfitness.features_fitness.domain.repository

import com.example.healthwithfitness.features_fitness.domain.data.FitnessData
import kotlinx.coroutines.flow.Flow

interface FitnessRepository {
    suspend fun getData(): Flow<List<FitnessData>>
}