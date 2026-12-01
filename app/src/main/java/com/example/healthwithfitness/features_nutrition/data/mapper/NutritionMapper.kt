package com.example.healthwithfitness.features_nutrition.data.mapper

import com.example.healthwithfitness.features_nutrition.data.data.NutritionDto
import com.example.healthwithfitness.features_nutrition.domain.data.NutritionData

fun NutritionDto.toNutrition(): NutritionData{
    return NutritionData(
          name = this.name
    )
}