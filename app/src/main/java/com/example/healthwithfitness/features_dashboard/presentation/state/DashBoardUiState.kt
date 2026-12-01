package com.example.healthwithfitness.features_dashboard.presentation.state

import com.example.healthwithfitness.features_dashboard.domain.DashboardItem

data class DashBoardUiState(
    val searchQuery: String = "",
    val items: List<DashboardItem> = emptyList(),
    val filteredItems: List<DashboardItem> = emptyList()
)