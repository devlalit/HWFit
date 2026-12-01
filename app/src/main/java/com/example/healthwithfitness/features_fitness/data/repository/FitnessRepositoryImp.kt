package com.example.healthwithfitness.features_fitness.data.repository

import android.util.Log
import com.example.healthwithfitness.features_fitness.data.remote.FitnessApi
import com.example.healthwithfitness.features_fitness.domain.data.FitnessData
import com.example.healthwithfitness.features_fitness.domain.repository.FitnessRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class FitnessRepositoryImp @Inject constructor(
    private val firestore: FirebaseFirestore
) : FitnessRepository {
    override suspend fun getData(): Flow<List<FitnessData>> = callbackFlow {
        val listener = firestore
            .collection("fitness")
            .addSnapshotListener { snapshot, error ->

                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }

                val fitnessList = snapshot?.documents?.mapNotNull { document ->

                    document.toObject(FitnessData::class.java)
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