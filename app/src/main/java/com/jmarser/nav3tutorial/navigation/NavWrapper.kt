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
    // Inicializamos y recordamos el estado del Back Stack, empezando en Home
    val backStack: NavBackStack<NavKey> = rememberNavBackStack(Routes.Home)

    // Duración para nuestras animaciones
    val DURATION_MILLIS = 700

    // NavDisplay: Renderiza el Composable superior del backStack
    NavDisplay(
        backStack = backStack,
        // Gestión del botón Atrás (acción declarativa sobre el estado)
        onBack = {
            // Usamos una función de extensión, podemos controlar que hacer aquí
            backStack.navigateBack()
        },
        // Mapeo de NavKey a Composable
        entryProvider = entryProvider {

            // Mapeo de la clave Home
            entry <Routes.Home> {
                HomeScreen(){id ->
                    // Navegación (PUSH): Añade la nueva clave tipada a la pila, usamos una función de extensión
                    backStack.navigateTo(Routes.Detail(id))
                }
            }

            // Mapeo de la clave Detail
            entry <Routes.Detail> {key -> // "key" es un objeto Routes.Detail(id)
                // Acceso seguro al argumento "id"
                DetailScreen(id = key.id){
                    backStack.navigateBack() // Navegamos hacia atrás usando la función de extensión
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