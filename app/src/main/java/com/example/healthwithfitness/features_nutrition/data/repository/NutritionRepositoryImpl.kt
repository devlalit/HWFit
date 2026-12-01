package com.example.healthwithfitness.features_nutrition.data.repository

import android.system.Os.close
import android.util.Log
import com.example.healthwithfitness.features_fitness.domain.data.FitnessData
import com.example.healthwithfitness.features_nutrition.domain.data.NutritionData
import com.example.healthwithfitness.features_nutrition.domain.repository.NutritionRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject

class NutritionRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
): NutritionRepository {
    override suspend fun getNutritionData(): Flow<List<NutritionData>> = callbackFlow {
        val listener = firestore
            .collection("nutrition")
            .addSnapshotListener { snapshot, error ->

                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }

                val fitnessList = snapshot?.documents?.mapNotNull { document ->

                    document.toObject(NutritionData::class.java)
                        ?.copy(id = document.id)

                } ?: emptyList()


                Log.e(
                    "FitnessRepository",
                    "Fitness list size: ${fitnessList.size}"
                )

                trySend(fitnessList)
            }

        awaitClose {
            listener.remove()
        }
    }
    }

