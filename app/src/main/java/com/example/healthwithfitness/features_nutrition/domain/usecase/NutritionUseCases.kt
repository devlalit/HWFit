package com.example.healthwithfitness.features_nutrition.domain.usecase

import com.example.healthwithfitness.features_nutrition.domain.data.NutritionData
import com.example.healthwithfitness.features_nutrition.domain.repository.NutritionRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class NutritionUseCases  @Inject constructor(private  val repository: NutritionRepository){
    suspend  operator fun invoke() : Flow<List<NutritionData>>{
        return  repository.getNutritionData()
    }
}