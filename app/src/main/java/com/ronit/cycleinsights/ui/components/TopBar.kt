package com.ronit.cycleinsights.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun InsightsTopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        // 4-dot icon (correct)
        Column {
            Row {
                Dot()
                Spacer(Modifier.width(4.dp))
                Dot()
            }
            Spacer(Modifier.height(4.dp))
            Row {
                Dot()
                Spacer(Modifier.width(4.dp))
                Dot()
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "Insights",
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.SemiBold
            )
        )

        Spacer(modifier = Modifier.weight(1f))

        Box(modifier = Modifier.size(24.dp))
    }
}

@Composable
fun Dot() {
    Box(
        modifier = Modifier
            .size(8.dp)
            .background(Color(0xFFB39DDB), CircleShape)
    )
}