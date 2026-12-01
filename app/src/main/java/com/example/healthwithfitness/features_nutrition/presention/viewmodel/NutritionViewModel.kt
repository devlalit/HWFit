package com.example.healthwithfitness.features_nutrition.presention.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.healthwithfitness.features_fitness.presentation.state.FitnessUIState
import com.example.healthwithfitness.features_nutrition.domain.usecase.NutritionUseCases
import com.example.healthwithfitness.features_nutrition.presention.state.NutritionUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class NutritionViewModel @Inject constructor(private val nutritionUseCases: NutritionUseCases):
    ViewModel() {

        private val  _uiState = MutableStateFlow<NutritionUIState>(NutritionUIState.Loading)
        var  uiSate : StateFlow<NutritionUIState> = _uiState.asStateFlow()
        init {
            getNutritionData()
        }

    fun getNutritionData(){
          viewModelScope.launch {
              _uiState.value = NutritionUIState.Loading

              nutritionUseCases()
                  .onStart {
                      Log.e("FITNESS_DEBUG", "4. Flow started")
                  }
                  .catch { exception ->
                      Log.e("FitnessViewModel", "getFitnessData() exceptiion ")
                      _uiState.value = NutritionUIState.Error(
                          exception.message ?: "Something went wrong"
                      )
                  }
                  .collect { nutritionList ->
                      Log.e("FitnessViewModel", "getFitnessData() called $nutritionList")
                      _uiState.value = NutritionUIState.Success(
                          nutritionList

                      )
                  }
          }
    }
}