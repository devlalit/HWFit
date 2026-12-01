package com.example.healthwithfitness.features_fitness.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.healthwithfitness.features_fitness.domain.usecase.FitnessUseCases
import com.example.healthwithfitness.features_fitness.presentation.state.FitnessUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class FitnessViewModel @Inject constructor(private val fitnessUseCases: FitnessUseCases): ViewModel() {


    private val _uiState =
        MutableStateFlow<FitnessUIState>(FitnessUIState.Loading)

    val uiState: StateFlow<FitnessUIState> =
        _uiState.asStateFlow()

    init {
        Log.d("FitnessViewModel", "ViewModel initialized")
        loadNutrition()
    }
    fun loadNutrition() {
        Log.e("FitnessViewModel", "getFitnessData() called")
      viewModelScope.launch {
          Log.e("FitnessViewModel", "getFitnessData() viewmodel scope called")
            _uiState.value = FitnessUIState.Loading

          fitnessUseCases()
              .onStart {
                  Log.e("FITNESS_DEBUG", "4. Flow started")
              }
                .catch { exception ->
                    Log.e("FitnessViewModel", "getFitnessData() exceptiion ")
                    _uiState.value = FitnessUIState.Error(
                        exception.message ?: "Something went wrong"
                    )
                }
                .collect { nutritionList ->
                    Log.e("FitnessViewModel", "getFitnessData() called $nutritionList")
                    _uiState.value = FitnessUIState.Success(
                        nutritionList

                    )
                }
        }
    }
}