package com.example.hw1

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetProperties
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

private val onboardingImages = listOf(
    R.drawable.onboarding_1,
    R.drawable.onboarding_2,
    R.drawable.onboarding_3,
    R.drawable.onboarding_4,
    R.drawable.onboarding_5
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingBottomSheet(onFinish: () -> Unit) {
    var currentPage by rememberSaveable { mutableIntStateOf(0) }
    val lastPage = onboardingImages.lastIndex
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val coroutineScope = rememberCoroutineScope()

    ModalBottomSheet(
        onDismissRequest = {},
        sheetState = sheetState,
        sheetGesturesEnabled = false,
        dragHandle = null,
        properties = ModalBottomSheetProperties(
            shouldDismissOnBackPress = false,
            shouldDismissOnClickOutside = false
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(top = 16.dp, bottom = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AnimatedContent(
                targetState = currentPage,
                transitionSpec = {
                    val duration = 350
                    if (targetState > initialState) {
                        slideInHorizontally(tween(duration)) { width -> width } togetherWith
                            slideOutHorizontally(tween(duration)) { width -> -width }
                    } else {
                        slideInHorizontally(tween(duration)) { width -> -width } togetherWith
                            slideOutHorizontally(tween(duration)) { width -> width }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center,
                label = "onboarding slide"
            ) { page ->
                Image(
                    painter = painterResource(onboardingImages[page]),
                    contentDescription = stringResource(
                        R.string.onboarding_image_description,
                        page + 1
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(4f / 3f),
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            OnboardingDots(
                count = onboardingImages.size,
                selectedIndex = currentPage
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = { if (currentPage > 0) currentPage-- },
                    enabled = currentPage > 0,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(stringResource(R.string.back))
                }

                Button(
                    onClick = {
                        if (currentPage < lastPage) {
                            currentPage++
                        } else {
                            coroutineScope.launch {
                                sheetState.hide()
                            }.invokeOnCompletion {
                                if (!sheetState.isVisible) {
                                    onFinish()
                                }
                            }
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        stringResource(
                            if (currentPage == lastPage) R.string.finish else R.string.next
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun OnboardingDots(
    count: Int,
    selectedIndex: Int
) {
    Row(
        modifier = Modifier.height(20.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(count) { index ->
            val selected = index == selectedIndex
            val dotSize by animateDpAsState(
                targetValue = if (selected) 14.dp else 10.dp,
                animationSpec = tween(200),
                label = "dot size"
            )

            Box(
                modifier = Modifier
                    .size(dotSize)
                    .clip(CircleShape)
                    .background(
                        if (selected) colorResource(R.color.dot_active)
                        else MaterialTheme.colorScheme.surface
                    )
                    .border(
                        width = 1.dp,
                        color = if (selected) colorResource(R.color.dot_active)
                        else MaterialTheme.colorScheme.outlineVariant,
                        shape = CircleShape
                    )
            )
        }
    }
}
