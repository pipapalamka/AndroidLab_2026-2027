package com.example.hw1

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext

@Composable
fun LibraryApp() {
    val context = LocalContext.current
    val preferences = remember(context) { AppPreferences(context) }
    val heroes = remember(context) { loadSampleHeroes(context) }

    var onboardingCompleted by remember {
        mutableStateOf(preferences.onboardingCompleted)
    }
    var sortType by remember {
        mutableStateOf(preferences.sortType)
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            HomeScreen(
                heroes = heroes,
                sortType = sortType,
                onSortTypeChange = { newSortType ->
                    sortType = newSortType
                    preferences.sortType = newSortType
                }
            )

            if (!onboardingCompleted) {
                OnboardingBottomSheet(
                    onFinish = {
                        preferences.onboardingCompleted = true
                        onboardingCompleted = true
                    }
                )
            }
        }
    }
}
