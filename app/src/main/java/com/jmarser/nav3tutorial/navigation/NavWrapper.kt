package com.jmarser.nav3tutorial.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import androidx.navigation3.ui.defaultPopTransitionSpec
import com.jmarser.nav3tutorial.screen.DetailScreen
import com.jmarser.nav3tutorial.screen.HomeScreen

/**
 * Project: Nav3Tutorial
 * File: NavWrapper
 * Author: Tu Jmarser <aenur32@gmail.com>
 * Created: 08/12/2025
 */
 
@Composable
fun NavWrapper() {

    val backStack: NavBackStack<NavKey> = rememberNavBackStack(Routes.Home)
    val DURATION_MILLIS = 700

    NavDisplay(
        backStack = backStack,
        onBack = {
            backStack.removeLastOrNull()
        },
        entryProvider = entryProvider {
            entry <Routes.Home> {
                HomeScreen(){id ->
                    backStack.add(Routes.Detail(id))
                }
            }
            entry <Routes.Detail> {key ->
                DetailScreen(id = key.id){
                    backStack.removeLastOrNull()
                }
            }
        },
        transitionSpec = {
            val enterTransition = slideInHorizontally(
                initialOffsetX = {it},
                animationSpec = tween(DURATION_MILLIS)
            ) + scaleIn(
                initialScale = .7f,
                animationSpec = tween(DURATION_MILLIS)
            )

            val exitTransition = slideOutHorizontally(
                targetOffsetX = { -it },
                animationSpec = tween(DURATION_MILLIS)
            ) + scaleOut(
                targetScale = .7f,
                animationSpec = tween(DURATION_MILLIS)
            )
            enterTransition togetherWith exitTransition
        },
        popTransitionSpec = {
            val enterTransition = slideInHorizontally(
                initialOffsetX = {-it},
                animationSpec = tween(DURATION_MILLIS)
            ) + scaleIn(
                initialScale = .7f,
                animationSpec = tween(DURATION_MILLIS)
            )

            val exitTransition = slideOutHorizontally(
                targetOffsetX = { it },
                animationSpec = tween(DURATION_MILLIS)
            ) + scaleOut(
                targetScale = .7f,
                animationSpec = tween(DURATION_MILLIS)
            )
            enterTransition togetherWith exitTransition
        },
        predictivePopTransitionSpec = {
            val enterTransition = slideInHorizontally(
                initialOffsetX = {-it},
                animationSpec = tween(DURATION_MILLIS)
            ) + scaleIn(
                initialScale = .7f,
                animationSpec = tween(DURATION_MILLIS)
            )

            val exitTransition = slideOutHorizontally(
                targetOffsetX = { it },
                animationSpec = tween(DURATION_MILLIS)
            ) + scaleOut(
                targetScale = .7f,
                animationSpec = tween(DURATION_MILLIS)
            )
            enterTransition togetherWith exitTransition
        }
    )
}