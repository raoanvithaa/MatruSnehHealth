package com.matrusneh.health.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.matrusneh.health.R
import com.matrusneh.health.locale.LocaleManager
import com.matrusneh.health.ui.ai.AiAdvicePanel
import com.matrusneh.health.ui.checkups.CheckupsPanel
import com.matrusneh.health.ui.danger.DangerSignsPanel
import com.matrusneh.health.ui.kick.KickCounterCard
import com.matrusneh.health.ui.nutrition.NutritionCard
import com.matrusneh.health.ui.weekly.WeeklyKickRow
import com.matrusneh.health.ui.weekly.WeeklyKicksHeader
import com.matrusneh.health.ui.weekly.WeeklyKicksViewModel
import com.matrusneh.health.ui.weekly.rememberHourFormatter

/**
 * One scrollable screen with every feature visible — avoids nested [LazyColumn] (fixes Preview render issues).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    val ctx = LocalContext.current
    val weeklyVm: WeeklyKicksViewModel = viewModel()
    val rows by weeklyVm.observeLast7DaysByHour().collectAsState(initial = emptyList())
    val hourFormatter = rememberHourFormatter()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.app_name)) },
                actions = {
                    IconButton(onClick = { LocaleManager.toggleEnglishKannada(ctx) }) {
                        Icon(
                            imageVector = Icons.Outlined.Translate,
                            contentDescription = stringResource(R.string.action_language_toggle),
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary,
                ),
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                SectionHeader(title = stringResource(R.string.tab_kick_counter))
                KickCounterCard()
            }
            item {
                SectionHeader(title = stringResource(R.string.tab_danger_signs))
                DangerSignsPanel()
            }
            item {
                SectionHeader(title = stringResource(R.string.tab_nutrition))
                NutritionCard()
            }
            item {
                SectionHeader(title = stringResource(R.string.section_checkups))
                CheckupsPanel()
            }
            item {
                SectionHeader(title = stringResource(R.string.section_ai_advice))
                AiAdvicePanel()
            }
            item {
                SectionHeader(title = stringResource(R.string.tab_weekly_kicks))
                WeeklyKicksHeader()
            }
            items(
                items = rows,
                key = { it.hourStartMs },
            ) { row ->
                WeeklyKickRow(row = row, formatter = hourFormatter)
            }
            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
        shadowElevation = 0.dp,
        tonalElevation = 0.dp,
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
        )
    }
}
