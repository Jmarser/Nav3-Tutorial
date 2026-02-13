package com.jmarser.nav3tutorial.navigation

import androidx.compose.animation.ContentTransform
import androidx.compose.animation.core.tween
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith

/**
 * Project: Nav3Tutorial
 * File: myTransitionScreen.kt
 * Author: Tu Jmarser <aenur32@gmail.com>
 * Created: 13/02/2026
 */

fun myTransitionScreen(
    reverse: Boolean = false
): ContentTransform {

    // Duración para las animaciones
    val DURATION_MILLIS = 700
    val multiplier = if (reverse) -1 else 1

    val enter = slideInHorizontally(
        initialOffsetX = { it * multiplier },
        animationSpec = tween(DURATION_MILLIS)
    ) + scaleIn(initialScale = .7f, animationSpec = tween(DURATION_MILLIS))

    val exit = slideOutHorizontally(
        targetOffsetX = { -it * multiplier },
        animationSpec = tween(DURATION_MILLIS)
    ) + scaleOut(targetScale = .7f, animationSpec = tween(DURATION_MILLIS))

    return enter togetherWith exit
}