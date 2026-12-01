package com.example.healthwithfitness.features_dashboard.presentation.viewmodel

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Favorite
import androidx.lifecycle.ViewModel
import com.example.healthwithfitness.features_dashboard.domain.DashboardItem
import com.example.healthwithfitness.features_dashboard.presentation.state.DashBoardUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor() : ViewModel() {

    private val allItems = listOf(
        DashboardItem(1, "Fitness", Icons.Default.Favorite),
        DashboardItem(2, "Nutrition", Icons.Default.DateRange),
        )

    private val _uiState = MutableStateFlow(
        DashBoardUiState(
            items = allItems,
            filteredItems = allItems
        )
    )

    val uiState: StateFlow<DashBoardUiState> = _uiState
    fun onSearchQueryChange(query: String) {

        val filtered = allItems.filter {
            it.title.contains(
                query,
                ignoreCase = true
            )
        }

        _uiState.update {
            it.copy(
                searchQuery = query,
                filteredItems = filtered
            )
        }
    }

}