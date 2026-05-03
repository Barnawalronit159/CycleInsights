package com.ronit.cycleinsights.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LifestyleGrid() {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth()
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Correlation Strength",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                
                // Dropdown
                Row(
                    modifier = Modifier
                        .background(Color(0xFFF5F5F5), RoundedCornerShape(8.dp))
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "4 months",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = "Dropdown",
                        tint = Color.Gray,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Grid Rows
            val totalBoxes = 9
            
            GridRow(
                label = "Sleep",
                filledCount = 7,
                totalCount = totalBoxes,
                startColor = Color(0xFFD4CBEA),
                endColor = Color(0xFFAD9DCD)
            )
            Spacer(modifier = Modifier.height(14.dp))
            GridRow(
                label = "Hydrate",
                filledCount = 3,
                totalCount = totalBoxes,
                startColor = Color(0xFFEFB9B9),
                endColor = Color(0xFFE58787)
            )
            Spacer(modifier = Modifier.height(14.dp))
            GridRow(
                label = "Caffeine",
                filledCount = 5,
                totalCount = totalBoxes,
                startColor = Color(0xFFA5BDB2),
                endColor = Color(0xFF7B9B8A)
            )
            Spacer(modifier = Modifier.height(14.dp))
            GridRow(
                label = "Exercise",
                filledCount = 4,
                totalCount = totalBoxes,
                startColor = Color(0xFFF9D0D0),
                endColor = Color(0xFFF3B4B4)
            )
        }
    }
}

@Composable
fun GridRow(
    label: String,
    filledCount: Int,
    totalCount: Int,
    startColor: Color,
    endColor: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = 13.sp,
            color = Color.Black,
            modifier = Modifier.width(72.dp)
        )
        
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            for (i in 0 until totalCount) {
                val isFilled = i < filledCount
                val boxColor = if (isFilled) {
                    if (filledCount > 1) {
                        lerp(startColor, endColor, i.toFloat() / (filledCount - 1))
                    } else {
                        startColor
                    }
                } else {
                    Color(0xFFEAEAEA) // light gray for empty boxes
                }
                
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                        .background(
                            color = boxColor,
                            shape = RoundedCornerShape(6.dp)
                        )
                )
            }
        }
    }
}
