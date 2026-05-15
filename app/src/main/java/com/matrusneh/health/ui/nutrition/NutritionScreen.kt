package com.matrusneh.health.ui.nutrition

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.matrusneh.health.R
import com.matrusneh.health.prefs.NutritionPrefs
import kotlinx.coroutines.launch

@Composable
fun NutritionCard(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    // Stable IDs for persistence (not resource ids, so future translations don't break storage).
    val items = listOf(
        "ragi" to R.string.food_ragi,
        "greens" to R.string.food_greens,
        "pulses" to R.string.food_pulses,
        "milk" to R.string.food_milk,
        "fruits" to R.string.food_fruits,
        "eggs" to R.string.food_eggs,
        "nuts" to R.string.food_nuts,
        "water" to R.string.food_water,
    )

    val checkedIds by NutritionPrefs.observeCheckedForToday(context).collectAsState(initial = emptySet())
    var localChecked by remember { mutableStateOf(checkedIds) }

    LaunchedEffect(checkedIds) {
        localChecked = checkedIds
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = stringResource(R.string.nutrition_intro),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            items.forEach { (key, resId) ->
                val isChecked = localChecked.contains(key)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Checkbox(
                        checked = isChecked,
                        onCheckedChange = { v ->
                            val next = localChecked.toMutableSet().apply {
                                if (v) add(key) else remove(key)
                            }.toSet()
                            localChecked = next
                            scope.launch {
                                NutritionPrefs.setCheckedForToday(context, next)
                            }
                        },
                        colors = CheckboxDefaults.colors(
                            checkedColor = MaterialTheme.colorScheme.primary,
                            uncheckedColor = MaterialTheme.colorScheme.outline,
                        ),
                    )
                    Text(
                        text = stringResource(resId),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(top = 10.dp),
                    )
                }
            }
        }
    }
}
