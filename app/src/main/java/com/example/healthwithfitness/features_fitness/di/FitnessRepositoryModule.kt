package com.example.healthwithfitness.features_fitness.di

import com.example.healthwithfitness.features_fitness.data.repository.FitnessRepositoryImp
import com.example.healthwithfitness.features_fitness.domain.repository.FitnessRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
@Module
@InstallIn(SingletonComponent::class)
abstract class FitnessRepositoryModule {
    @Binds
    @Singleton
    abstract fun bindNutritionRepository(
        implementation: FitnessRepositoryImp
    ): FitnessRepository
}