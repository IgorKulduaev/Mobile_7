package com.example.jetpack2.ui.theme

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

@Composable
fun Mobile7App() {
    var screen by remember { mutableIntStateOf(0) }

    BackHandler(enabled = screen > 0) { screen -= 1 }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        when (screen) {
            0 -> WelcomeScreen(
                onSkip = { screen = 1 },
                onSignUp = { screen = 1 }
            )

            1 -> CatalogScreen(onProductClick = { screen = 2 })

            else -> ProductScreen(onBack = { screen = 1 })
        }

        PagerArrow(
            icon = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
            enabled = screen > 0,
            onClick = { screen -= 1 },
            modifier = Modifier.align(Alignment.CenterStart)
        )

        PagerArrow(
            icon = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            enabled = screen < 2,
            onClick = { screen += 1 },
            modifier = Modifier.align(Alignment.CenterEnd)
        )
    }
}

@Composable
private fun PagerArrow(
    icon: ImageVector,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .padding(10.dp)
            .size(38.dp)
            .clip(CircleShape)
            .background(if (enabled) DeepPurple.copy(alpha = 0.72f) else DeepPurple.copy(alpha = 0.12f))
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(22.dp)
        )
    }
}
