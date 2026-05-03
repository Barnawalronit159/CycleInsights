package com.ronit.cycleinsights.ui.components

import android.graphics.BlurMaskFilter
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt

@Composable
fun WeightChart() {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            // Header row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text("Your weight", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                    Text("in kg", fontSize = 14.sp, color = Color.Gray)
                }
                
                // Toggle
                Row(
                    modifier = Modifier
                        .background(Color(0xFFF5F5F5), RoundedCornerShape(12.dp))
                        .padding(4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .background(Color.Black, RoundedCornerShape(10.dp))
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text("Monthly", color = Color.White, fontSize = 12.sp)
                    }
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text("Weekly", color = Color.Gray, fontSize = 12.sp)
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Chart
            WeightChartContent()
        }
    }
}

@Composable
fun WeightChartContent() {
    val values = listOf(29f, 35f, 43f, 38f, 72f, 55f, 50f)
    val labels = listOf("Jan", "Feb", "Mar", "Apr", "May") 
    val yLabels = listOf(75f, 50f, 25f)
    val minY = 25f
    val maxY = 75f

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp)
    ) {
        val width = constraints.maxWidth.toFloat()
        val height = constraints.maxHeight.toFloat()
        
        val density = LocalDensity.current
        val paddingLeft = with(density) { 32.dp.toPx() } 
        val paddingBottom = with(density) { 24.dp.toPx() } 
        val paddingTop = with(density) { 10.dp.toPx() }
        
        val chartWidth = width - paddingLeft
        val chartHeight = height - paddingBottom - paddingTop
        
        fun mapY(value: Float): Float {
            return paddingTop + chartHeight - ((value - minY) / (maxY - minY)) * chartHeight
        }
        
        val stepX = chartWidth / (values.size - 1)
        fun mapX(index: Int): Float {
            return paddingLeft + index * stepX
        }

        Canvas(modifier = Modifier.fillMaxSize()) {
            // Grid Lines
            val dash = PathEffect.dashPathEffect(floatArrayOf(15f, 15f))
            yLabels.forEach { yVal ->
                val yPx = mapY(yVal)
                drawLine(
                    color = Color(0xFFEEEEEE),
                    start = Offset(paddingLeft, yPx),
                    end = Offset(width, yPx),
                    strokeWidth = 3f,
                    pathEffect = dash
                )
            }
            
            // curve path
            val path = Path()
            path.moveTo(mapX(0), mapY(values[0]))
            
            for (i in 1 until values.size) {
                val prevX = mapX(i - 1)
                val prevY = mapY(values[i - 1])
                val curX = mapX(i)
                val curY = mapY(values[i])
                
                val controlX = (prevX + curX) / 2
                path.cubicTo(
                    controlX, prevY,
                    controlX, curY,
                    curX, curY
                )
            }
            
            // gradient fill
            val fillPath = Path().apply {
                addPath(path)
                lineTo(mapX(values.lastIndex), mapY(minY))
                lineTo(mapX(0), mapY(minY))
                close()
            }
            drawPath(
                path = fillPath,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFECA3A3).copy(alpha = 0.4f),
                        Color.Transparent
                    ),
                    startY = mapY(maxY),
                    endY = mapY(minY)
                )
            )
            
            // stroke
            drawPath(
                path = path,
                color = Color(0xFFECA3A3),
                style = Stroke(width = 2.dp.toPx())
            )
            
            // points and glows
            for (i in 1..5) {
                val cx = mapX(i)
                val cy = mapY(values[i])
                
                // Glow using native BlurMaskFilter
                drawIntoCanvas { canvas ->
                    val paint = Paint().apply { color = Color(0xFFECA3A3) }
                    paint.asFrameworkPaint().maskFilter = BlurMaskFilter(25f, BlurMaskFilter.Blur.NORMAL)
                    canvas.drawCircle(Offset(cx, cy), 10.dp.toPx(), paint)
                }
                
                // White circle
                drawCircle(color = Color.White, radius = 5.dp.toPx(), center = Offset(cx, cy))
                // Pink border
                drawCircle(color = Color(0xFFECA3A3), radius = 5.dp.toPx(), center = Offset(cx, cy), style = Stroke(width = 2.dp.toPx()))
            }
        }
        
        // Y-axis labels
        yLabels.forEach { yVal ->
            Text(
                text = yVal.toInt().toString(),
                fontSize = 10.sp,
                color = Color.DarkGray,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset { 
                        IntOffset(
                            0, 
                            (mapY(yVal) - 6.dp.toPx()).roundToInt() 
                        ) 
                    }
            )
        }
        
        // X-axis labels
        labels.forEachIndexed { index, label ->
            // Label index matches data index 1 to 5
            val dataIndex = index + 1
            Text(
                text = label,
                fontSize = 10.sp,
                color = Color.Black,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .layout { measurable, constraints ->
                        val placeable = measurable.measure(constraints)
                        val x = mapX(dataIndex).roundToInt() - placeable.width / 2
                        val y = (height - paddingBottom + 8.dp.toPx()).roundToInt()
                        layout(placeable.width, placeable.height) {
                            placeable.placeRelative(x, y)
                        }
                    }
            )
        }
    }
}
