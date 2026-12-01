package com.example.healthwithfitness.features_fitness.presentation.state

import com.example.healthwithfitness.features_fitness.domain.data.FitnessData

sealed interface FitnessUIState {
    data object Loading : FitnessUIState

    data class Success(
        val nutritionList: List<FitnessData>
    ) : FitnessUIState

    data class Error(
        val message: String
    ) : FitnessUIState
}