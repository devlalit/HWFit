import android.graphics.Paint
import android.graphics.PathDashPathEffect
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

import com.example.healthwithfitness.features_dashboard.presentation.component.DashboardGridItem
import com.example.healthwithfitness.features_dashboard.presentation.component.DashboardSearchBar

import com.example.healthwithfitness.features_dashboard.presentation.viewmodel.DashboardViewModel


@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel = hiltViewModel(),
    onFitnessClick: () -> Unit,
    onTechnologyClick: () -> Unit
) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F8FA))
            .padding(16.dp)
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        // Welcome Section
        Text(
            text = "Hello, Welcome! 👋",
            fontSize = 16.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Be Happy, Stay Healthy",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF172B4D)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Small Time. Big Wisdom.",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Search Bar
        DashboardSearchBar(
            query = uiState.value.searchQuery,
            onQueryChange = viewModel::onSearchQueryChange
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Section Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Explore Categories",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF172B4D)
            )

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "${uiState.value.filteredItems.size} Topics",
                fontSize = 12.sp,
                color = Color.Gray
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Dashboard Grid
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            contentPadding = PaddingValues(bottom = 20.dp)
        ) {
            items(uiState.value.filteredItems.size) { index ->

                val item = uiState.value.filteredItems[index]

                DashboardGridItem(
                    items = item,
                    onClick = {
                        when (item.title) {
                            "Fitness" -> onFitnessClick()
                            "Nutrition" -> onTechnologyClick()
                        }
                    }
                )
            }
        }
    }
}
