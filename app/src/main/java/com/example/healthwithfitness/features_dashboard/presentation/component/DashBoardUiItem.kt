package com.example.healthwithfitness.features_dashboard.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.healthwithfitness.features_dashboard.domain.DashboardItem



@Composable
fun DashboardGridItem(
    items: DashboardItem,
    onClick: () -> Unit
) {
    val cardColor = when (items.title) {
        "Fitness" -> Color(0xFFE8F5E9)
        "Nutrition" -> Color(0xFFFFF3E0)
        else -> Color(0xFFE3F2FD)
    }

    val icon = when (items.title) {
        "Fitness" -> "🏃"
        "Nutrition" -> "🥗"
        else -> "💡"
    }

    val subtitle = when (items.title) {
        "Fitness" -> "Stay active and strong"
        "Nutrition" -> "Eat healthy, live better"
        else -> "Learn something new"
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            // Icon Background
            Box(
                modifier = Modifier
                    .size(55.dp)
                    .background(
                        color = cardColor,
                        shape = RoundedCornerShape(16.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = icon,
                    fontSize = 29.sp
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = items.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF172B4D)
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.weight(1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowForward,
                    contentDescription = "Open ${items.title}",
                    tint = Color(0xFF546E7A)
                )
            }
        }
    }
}


