package com.example.education.ui.screen

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.education.data.Params
import com.example.education.ui.theme.EducationTheme
import kotlinx.coroutines.delay

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CityPagerScreen(
    cities: List<String>,
    initialCityIndex: Int,
    currentLifecycleEvent: String,
    lifecycleHistory: List<String>,
    onResultButtonClick: (String, Params) -> Unit,
    modifier: Modifier = Modifier
) {
    val safeCities = if (cities.isNotEmpty()) cities else listOf("Нет доступных городов")
    val pagerState = rememberPagerState(
        initialPage = initialCityIndex.coerceIn(0, safeCities.lastIndex),
        pageCount = { safeCities.size }
    )

    var selectedParam by remember { mutableStateOf(Params.TODAY) }
    var showLifecycle by remember { mutableStateOf(true) }
    LaunchedEffect(currentLifecycleEvent) {
        showLifecycle = true
        delay(1000)
        showLifecycle = false
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(Modifier.padding(30.dp)) {
            Text("Период прогноза", style = MaterialTheme.typography.titleMedium)
            ParamsPanel(
                selected = selectedParam,
                onSelected = { selectedParam = it }
            )

            ResultButton(
                onClick = {
                    onResultButtonClick(safeCities[pagerState.currentPage], selectedParam)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
            )


            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f)
            ) { page ->
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = safeCities[page],
                        style = MaterialTheme.typography.headlineMedium,
                        textAlign = TextAlign.Center
                    )
                }
            }

        }

        if (showLifecycle) {
            LifecyclePanel(
                currentLifecycleEvent = currentLifecycleEvent,
                lifecycleHistory = lifecycleHistory,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(top = 48.dp, end = 16.dp, bottom = 100.dp)
                    .widthIn(max = 220.dp)
            )
        }

        Text(
            text = "Свайп влево/вправо • ${pagerState.currentPage + 1}/${safeCities.size}",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 40.dp)
        )
    }
}


@Composable
private fun ResultButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
    ) {
        Text("Запуск", fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun ParamsPanel(
    selected : Params,
    onSelected: (Params) -> Unit,
    modifier: Modifier = Modifier
) {
    val allParams = Params.entries

    Column(modifier) {
        allParams.forEach { param ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelected(param) }
                    .padding(vertical = 3.dp)
                    .background(Color.LightGray),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = (param == selected),
                    onClick = { onSelected(param) }
                )
                Spacer(Modifier.width(2.dp))
                Text(param.title, style = MaterialTheme.typography.bodyLarge)
            }
        }
    }


}


@Composable
private fun LifecyclePanel(
    currentLifecycleEvent: String,
    lifecycleHistory: List<String>,
    modifier: Modifier = Modifier
) {
    val visited = lifecycleHistory.distinct().reversed().joinToString(" → ")

    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
        tonalElevation = 3.dp,
        shadowElevation = 3.dp
    ) {
        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)) {
            Text(
                text = "Activity state: $currentLifecycleEvent",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Visited: $visited",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CityPagerScreenPreview() {
    EducationTheme {
        CityPagerScreen(
            cities = listOf("Нижний Новгород", "Москва", "Санкт-Петербург"),
            initialCityIndex = 1,
            currentLifecycleEvent = "onResume",
            lifecycleHistory = listOf("onResume", "onStart", "onCreate"),
            onResultButtonClick = { _, _ -> }
        )
    }
}
