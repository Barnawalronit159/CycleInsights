package com.ronit.cycleinsights.ui.screen.insights

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ronit.cycleinsights.ui.components.CustomBottomBar
import com.ronit.cycleinsights.ui.components.CycleChart
import com.ronit.cycleinsights.ui.components.InsightsTopBar
import com.ronit.cycleinsights.ui.components.LifestyleGrid
import com.ronit.cycleinsights.ui.components.StabilitySummaryCard
import com.ronit.cycleinsights.ui.components.SymptomDonut
import com.ronit.cycleinsights.ui.components.WeightChart

@Composable
fun InsightsScreen() {
    Scaffold(
        bottomBar = {
            CustomBottomBar()
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding), // VERY IMPORTANT
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 16.dp,
                bottom = 90.dp // 👈 increase bottom padding
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { InsightsTopBar() }

            item {
                SectionTitle("Stability Summary")
            }
            item { StabilitySummaryCard() }

            item {
                SectionTitle("Cycle Trends")
            }
            item { CycleChart() }

            item {
                SectionTitle("Body & Metabolic Trends")
            }
            item { WeightChart() }

            item {
                SectionTitle("Body Signals")
            }
            item { SymptomDonut() }

            item {
                SectionTitle("Lifecycle Impact")
            }
            item { LifestyleGrid() }
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.SemiBold
    )
}