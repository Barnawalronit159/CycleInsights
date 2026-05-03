package com.ronit.cycleinsights.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt

class TooltipShape : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val path = Path().apply {
            val cornerRadius = with(density) { 8.dp.toPx() }
            val triangleHeight = with(density) { 8.dp.toPx() }
            val triangleWidth = with(density) { 16.dp.toPx() }
            
            val rectHeight = size.height - triangleHeight
            
            moveTo(cornerRadius, 0f)
            lineTo(size.width - cornerRadius, 0f)
            quadraticBezierTo(size.width, 0f, size.width, cornerRadius)
            lineTo(size.width, rectHeight - cornerRadius)
            quadraticBezierTo(size.width, rectHeight, size.width - cornerRadius, rectHeight)
            
            val center = size.width / 2f
            lineTo(center + triangleWidth / 2f, rectHeight)
            lineTo(center, size.height)
            lineTo(center - triangleWidth / 2f, rectHeight)
            
            lineTo(cornerRadius, rectHeight)
            quadraticBezierTo(0f, rectHeight, 0f, rectHeight - cornerRadius)
            lineTo(0f, cornerRadius)
            quadraticBezierTo(0f, 0f, cornerRadius, 0f)
            close()
        }
        return Outline.Generic(path)
    }
}

@Composable
fun StabilityGraph() {
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .height(280.dp)
    ) {
        val density = LocalDensity.current
        val widthPx = constraints.maxWidth.toFloat()
        val graphTopPadding = 80.dp
        val graphBottomPadding = 40.dp
        
        // Marker X position based on SpaceAround distribution for 4 items
        // Items are at 1/8, 3/8, 5/8, 7/8. "Mar" is the 3rd item, so 5/8.
        val markerXPx = widthPx * 0.625f
        
        // Title and Value
        Column(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(start = 16.dp, top = 16.dp)
        ) {
            Text("Stability Score", fontSize = 16.sp, color = Color.Black)
            Text("78%", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        }

        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = graphTopPadding, bottom = graphBottomPadding)
        ) {
            val baseY = size.height * 0.85f
            val startX = size.width * 0.125f

            // Light background curve (upper)
            val path1 = Path().apply {
                moveTo(startX, baseY)
                cubicTo(size.width * 0.4f, baseY, size.width * 0.6f, baseY * 0.7f, size.width, size.height * 0.1f)
                lineTo(size.width, baseY)
                close()
            }
            drawPath(path1, Color(0xFFEFE8FA))

            // Darker middle curve
            val path2 = Path().apply {
                moveTo(startX, baseY)
                cubicTo(size.width * 0.4f, baseY, size.width * 0.6f, baseY * 0.85f, size.width, size.height * 0.45f)
                lineTo(size.width, baseY)
                close()
            }
            drawPath(path2, Color(0xFFB5A1D9))

            // Bottom lightest curve
            val path3 = Path().apply {
                moveTo(startX, baseY)
                cubicTo(size.width * 0.4f, baseY, size.width * 0.6f, baseY * 0.95f, size.width, size.height * 0.7f)
                lineTo(size.width, baseY)
                close()
            }
            drawPath(path3, Color(0xFFE4D7F5))

            val y = baseY * 0.45f // dot position on the middle curve

            // DASHED LINE
            drawLine(
                color = Color(0xFF819F95),
                start = Offset(markerXPx, y),
                end = Offset(markerXPx, size.height + 20f),
                strokeWidth = 3f,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f))
            )

            // DOT
            drawCircle(
                color = Color(0xFF819F95),
                radius = 12f,
                center = Offset(markerXPx, y)
            )
        }

        // Y-Axis Labels
        Column(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(start = 16.dp, top = 100.dp)
                .height(120.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text("32d", fontSize = 12.sp, color = Color.DarkGray)
            Text("28d", fontSize = 12.sp, color = Color.DarkGray)
            Text("24d", fontSize = 12.sp, color = Color.DarkGray)
        }

        // X-Axis Labels
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            listOf("Jan", "Feb", "Mar", "Apr").forEach {
                Text(
                    it,
                    fontSize = 12.sp,
                    color = if (it == "Mar") Color.Black else Color.Gray,
                    fontWeight = if (it == "Mar") FontWeight.Bold else FontWeight.Normal
                )
            }
        }

        // TOOLTIP
        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .layout { measurable, childConstraints ->
                    val placeable = measurable.measure(childConstraints)
                    val x = markerXPx.roundToInt() - placeable.width / 2
                    
                    val canvasTopPx = graphTopPadding.toPx()
                    val canvasHeightPx = constraints.maxHeight - (graphTopPadding.toPx() + graphBottomPadding.toPx())
                    val baseY = canvasHeightPx * 0.85f
                    val dotY = baseY * 0.45f
                    val y = (canvasTopPx + dotY - placeable.height - 8.dp.toPx()).roundToInt()
                    
                    layout(placeable.width, placeable.height) {
                        placeable.placeRelative(x, y)
                    }
                }
                .background(Color.Black, TooltipShape())
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .padding(bottom = 8.dp) // extra padding for the pointer
        ) {
            Text(
                "Stability\nImproving",
                color = Color.White,
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                lineHeight = 16.sp
            )
        }
    }
}