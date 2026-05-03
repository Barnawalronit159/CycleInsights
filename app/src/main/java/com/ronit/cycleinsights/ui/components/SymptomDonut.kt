package com.ronit.cycleinsights.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun SymptomDonut() {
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
            Text(
                text = "Symptom Trends",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Compared to last cycle",
                fontSize = 14.sp,
                color = Color.Gray
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp),
                contentAlignment = Alignment.Center
            ) {
                // Donut Chart
                DonutChart(modifier = Modifier.size(240.dp))
                
                // Badges
                val radius = 95.0
                
                // 1. Bloating (31%), center angle ~ -34.2
                BadgeItem(
                    percentage = "31%",
                    label = "Bloating",
                    angle = -34.2,
                    radius = radius
                )
                
                // 2. Fatigue (21%), center angle ~ 59.4
                BadgeItem(
                    percentage = "21%",
                    label = "Fatigue",
                    angle = 59.4,
                    radius = radius
                )
                
                // 3. Acne (17%), center angle ~ 127.8
                BadgeItem(
                    percentage = "17%",
                    label = "Acne",
                    angle = 127.8,
                    radius = radius
                )
                
                // 4. Mood (30%), center angle ~ 212.4
                BadgeItem(
                    percentage = "30%",
                    label = "Mood",
                    angle = 212.4,
                    radius = radius
                )
            }
        }
    }
}

@Composable
fun DonutChart(modifier: Modifier = Modifier) {
    val strokeWidth = 50.dp
    
    val purple = Color(0xFFC2B6DF)
    val red = Color(0xFFECA3A3)
    val green = Color(0xFFA1BAAC)
    val pink = Color(0xFFF9E4E4)
    
    val total = 99f
    val bloatingSweep = (31f / total) * 360f
    val fatigueSweep = (21f / total) * 360f
    val acneSweep = (17f / total) * 360f
    val moodSweep = (30f / total) * 360f
    
    Canvas(modifier = modifier) {
        val stroke = Stroke(width = strokeWidth.toPx())
        
        var currentAngle = -90f
        
        // Bloating
        drawArc(
            color = purple,
            startAngle = currentAngle,
            sweepAngle = bloatingSweep,
            useCenter = false,
            style = stroke
        )
        currentAngle += bloatingSweep
        
        // Fatigue
        drawArc(
            color = red,
            startAngle = currentAngle,
            sweepAngle = fatigueSweep,
            useCenter = false,
            style = stroke
        )
        currentAngle += fatigueSweep
        
        // Acne
        drawArc(
            color = green,
            startAngle = currentAngle,
            sweepAngle = acneSweep,
            useCenter = false,
            style = stroke
        )
        currentAngle += acneSweep
        
        // Mood
        drawArc(
            color = pink,
            startAngle = currentAngle,
            sweepAngle = moodSweep,
            useCenter = false,
            style = stroke
        )
    }
}

@Composable
fun BadgeItem(percentage: String, label: String, angle: Double, radius: Double) {
    val angleRad = Math.toRadians(angle)
    val xOffset = (radius * cos(angleRad)).dp
    val yOffset = (radius * sin(angleRad)).dp
    
    Surface(
        shape = CircleShape,
        color = Color.White,
        shadowElevation = 8.dp,
        modifier = Modifier
            .offset(x = xOffset, y = yOffset)
            .size(76.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = percentage,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                fontSize = 12.sp,
                color = Color.DarkGray
            )
        }
    }
}
