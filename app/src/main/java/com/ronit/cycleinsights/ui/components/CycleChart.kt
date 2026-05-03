package com.ronit.cycleinsights.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.cos
import kotlin.math.sin

data class CycleData(
    val month: String,
    val length: Int,
    val periodLength: Int = 6,
    val fertileStartDay: Int = 11,
    val fertileLength: Int = 6
)

@Composable
fun CycleChart() {
    val data = listOf(
        CycleData("Jan", 28),
        CycleData("Feb", 30),
        CycleData("Mar", 28),
        CycleData("Apr", 32),
        CycleData("May", 28),
        CycleData("Jun", 28)
    )

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ){
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left Arrow
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(Color.White, CircleShape)
                    .border(1.5.dp, Color(0xFFC7B1E6), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowLeft,
                    contentDescription = "Previous",
                    tint = Color(0xFFC7B1E6),
                    modifier = Modifier.size(20.dp)
                )
            }

            // Chart Box
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(300.dp)
                    .padding(horizontal = 12.dp)
            ) {
                // a visual height for 28 days
                val dayHeight = 170.dp / 28f

                // Grid lines
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val bottomOffset = 36.dp.toPx()
                    val yBottom = size.height - bottomOffset
                    val yTop28 = yBottom - (170.dp.toPx())
                    val yMiddle = (yBottom + yTop28) / 2f

                    val dash = PathEffect.dashPathEffect(floatArrayOf(12f, 12f))
                    val color = Color(0xFFEEEEEE)

                    drawLine(color, start = Offset(0f, yTop28), end = Offset(size.width, yTop28), strokeWidth = 3f, pathEffect = dash)
                    drawLine(color, start = Offset(0f, yMiddle), end = Offset(size.width, yMiddle), strokeWidth = 3f, pathEffect = dash)
                    drawLine(color, start = Offset(0f, yBottom), end = Offset(size.width, yBottom), strokeWidth = 3f, pathEffect = dash)
                }

                // Bars
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    data.forEach { cycle ->
                        CycleBar(cycle = cycle, dayHeight = dayHeight)
                    }
                }
            }

            // Right Arrow
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(Color.White, CircleShape)
                    .border(1.5.dp, Color(0xFFC7B1E6), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowRight,
                    contentDescription = "Next",
                    tint = Color(0xFFC7B1E6),
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
fun CycleBar(cycle: CycleData, dayHeight: Dp) {
    val barHeight = dayHeight * cycle.length
    val periodHeight = dayHeight * cycle.periodLength
    val fertileHeight = dayHeight * cycle.fertileLength
    val fertileOffset = dayHeight * cycle.fertileStartDay

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom
    ) {
        Text(
            text = "${cycle.length}",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = Color.Black,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Box(
            modifier = Modifier
                .width(20.dp)
                .height(barHeight)
        ) {
            // Main Purple Bar
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFB5A1D9), RoundedCornerShape(10.dp))
            )

            // Period Pink Bar
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .height(periodHeight)
                    .background(Color(0xFFF19798), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                // Teardrop Icon
                Canvas(modifier = Modifier.size(8.dp).offset(y = 2.dp)) {
                    val path = Path().apply {
                        moveTo(size.width / 2f, 0f)
                        cubicTo(
                            size.width, size.height * 0.4f,
                            size.width, size.height,
                            size.width / 2f, size.height
                        )
                        cubicTo(
                            0f, size.height,
                            0f, size.height * 0.4f,
                            size.width / 2f, 0f
                        )
                        close()
                    }
                    drawPath(path, Color.White, style = Stroke(width = 2f))
                }
            }

            // Fertile Green Bar
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .offset(y = -fertileOffset)
                    .fillMaxWidth()
                    .height(fertileHeight)
                    .background(Color(0xFF7D9C8E), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                // Virus Icon
                Canvas(modifier = Modifier.size(10.dp)) {
                    val center = Offset(size.width / 2f, size.height / 2f)
                    val radius = size.width / 2f
                    drawCircle(Color.White, radius = radius * 0.4f, center = center, style = Stroke(width = 2f))
                    for (i in 0 until 8) {
                        val angle = i * Math.PI / 4
                        val startX = center.x + (radius * 0.55f) * cos(angle).toFloat()
                        val startY = center.y + (radius * 0.55f) * sin(angle).toFloat()
                        val endX = center.x + (radius * 0.9f) * cos(angle).toFloat()
                        val endY = center.y + (radius * 0.9f) * sin(angle).toFloat()
                        drawLine(Color.White, start = Offset(startX, startY), end = Offset(endX, endY), strokeWidth = 2f, cap = StrokeCap.Round)
                    }
                }
            }
        }
        
        // Month Label Container
        Box(
            modifier = Modifier.height(36.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            Text(
                text = cycle.month,
                fontSize = 12.sp,
                color = Color.Black,
                modifier = Modifier.padding(top = 12.dp)
            )
        }
    }
}
