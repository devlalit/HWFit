package com.example.healthwithfitness.features_fitness.domain.usecase

import com.example.healthwithfitness.features_fitness.domain.data.FitnessData
import com.example.healthwithfitness.features_fitness.domain.repository.FitnessRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FitnessUseCases @Inject constructor( private val repository: FitnessRepository) {
    suspend operator fun invoke() : Flow<List<FitnessData>>{
        return repository.getData()
    }
}