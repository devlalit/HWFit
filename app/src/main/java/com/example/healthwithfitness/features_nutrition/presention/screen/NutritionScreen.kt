package com.example.healthwithfitness.features_nutrition.presention.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.healthwithfitness.features_fitness.domain.data.FitnessData
import com.example.healthwithfitness.features_fitness.presentation.state.FitnessUIState
import com.example.healthwithfitness.features_nutrition.domain.data.NutritionData
import com.example.healthwithfitness.features_nutrition.presention.state.NutritionUIState
import com.example.healthwithfitness.features_nutrition.presention.viewmodel.NutritionViewModel
@Composable
fun NutritionScreen(viewModel : NutritionViewModel = hiltViewModel())
{

    val uiState by viewModel.uiSate.collectAsStateWithLifecycle()

    when (val state = uiState) {

        is NutritionUIState.Loading -> {

            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                CircularProgressIndicator()

                Spacer(modifier = Modifier.height(12.dp))

                Text(text = "Loading nutrition...")
            }
        }

        is NutritionUIState.Success -> {

            if (state.nutritionList.isEmpty()) {

                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(text = "No food data available")
                }

            } else {

                NutritionList(
                    nutritionList = state.nutritionList
                )
            }
        }

        is NutritionUIState.Error -> {

            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(text = state.message)

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                      //  viewModel.loadNutrition()
                    }
                ) {
                    Text(text = "Retry")
                }
            }
        }


    }
}

@Composable
fun NutritionList(
    nutritionList: List<NutritionData>
) {
    Spacer(modifier = Modifier.height(40.dp))
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),

        contentPadding = PaddingValues(
            top = 40.dp,
            bottom = 60.dp
        ),

        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        items(
            items = nutritionList,
            key = { food -> food.id }
        ) { food ->

            NutritionItem(food = food)
        }
    }
}


@Composable
fun NutritionItem(
    food: NutritionData
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            // Food name and quantity
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .background(
                            Color(0xFFFFF3E0),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "🍲",
                        fontSize = 27.sp
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = food.name,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF222222)
                    )

                    Text(
                        text = food.quantity,
                        fontSize = 13.sp,
                        color = Color.Gray
                    )
                }

                // Calories
                Column(
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        text = "${food.calories}",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFFF8A00)
                    )

                    Text(
                        text = "kcal",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            HorizontalDivider(
                color = Color(0xFFEEEEEE)
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Nutrition details
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                NutritionValue(
                    label = "Protein",
                    value = "${food.protein} g",
                    color = Color(0xFF2E7D32)
                )

                NutritionValue(
                    label = "Carbs",
                    value = "${food.carbs} g",
                    color = Color(0xFF1976D2)
                )

                NutritionValue(
                    label = "Fat",
                    value = "${food.fat} g",
                    color = Color(0xFFE65100)
                )
            }
        }
    }
}

@Composable
fun NutritionValue(
    label: String,
    value: String,
    color: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = color
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = label,
            fontSize = 12.sp,
            color = Color.Gray
        )
    }
}