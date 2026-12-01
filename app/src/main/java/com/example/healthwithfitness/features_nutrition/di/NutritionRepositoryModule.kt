package com.example.healthwithfitness.features_nutrition.di

import com.example.healthwithfitness.features_nutrition.data.repository.NutritionRepositoryImpl
import com.example.healthwithfitness.features_nutrition.domain.repository.NutritionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
@Module
@InstallIn(SingletonComponent::class)
abstract  class NutritionRepositoryModule {
    @Binds
    @Singleton
    abstract fun bindNutritionRepository(nutritionRepositoryImpl: NutritionRepositoryImpl): NutritionRepository
}