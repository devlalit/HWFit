package com.example.healthwithfitness.features_nutrition.presention.state

import android.os.Message
import com.example.healthwithfitness.features_nutrition.domain.data.NutritionData

sealed interface NutritionUIState {
    data object Loading:NutritionUIState

    data class Success(val nutritionList: List<NutritionData>): NutritionUIState

    data class Error(val message: String): NutritionUIState
}