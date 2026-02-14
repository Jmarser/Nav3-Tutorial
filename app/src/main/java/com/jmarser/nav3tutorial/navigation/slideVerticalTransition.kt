package com.jmarser.nav3tutorial.navigation

import androidx.compose.animation.ContentTransform
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith

/**
 * Project: Nav3Tutorial
 * File: slideVerticalTransition.kt
 * Author: Tu Jmarser <aenur32@gmail.com>
 * Created: 13/02/2026
 */

fun slideVerticalTransition(
    reverse: Boolean = false
): ContentTransform {
    val duration = 700
    // Si es reverse (pop), sale hacia abajo. Si no, entra desde abajo.
    val targetOffset = if (reverse) { height: Int -> height } else { height: Int -> -height }
    val initialOffset = if (reverse) { height: Int -> -height } else { height: Int -> height }

    val enter = slideInVertically(
        initialOffsetY = initialOffset,
        animationSpec = tween(duration)
    ) + fadeIn(animationSpec = tween(duration))

    val exit = slideOutVertically(
        targetOffsetY = targetOffset,
        animationSpec = tween(duration)
    ) + fadeOut(animationSpec = tween(duration))

    return enter togetherWith exit
}