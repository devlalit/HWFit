package com.example.healthwithfitness.features_fitness.data.mapper

import com.example.healthwithfitness.features_fitness.data.data.FitnessDto
import com.example.healthwithfitness.features_fitness.domain.data.FitnessData

fun FitnessDto.toFitness(): FitnessData{
    return FitnessData(
        name = this.name
    )
}