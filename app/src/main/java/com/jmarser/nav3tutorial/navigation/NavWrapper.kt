package com.jmarser.nav3tutorial.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.jmarser.nav3tutorial.screen.LoginScreen
import com.jmarser.nav3tutorial.screen.MainScreen
import com.jmarser.nav3tutorial.screen.RegisterScreen

/**
 * Project: Nav3Tutorial
 * File: NavWrapper
 * Author: Tu Jmarser <aenur32@gmail.com>
 * Created: 08/12/2025
 */
 
@Composable
fun NavWrapper() {

    val rootBackStack : NavBackStack<NavKey> = rememberNavBackStack(Routes.Login)

    NavDisplay(
        backStack = rootBackStack,
        onBack = {rootBackStack.navigateBack()},
        entryProvider = entryProvider {
            entry<Routes.Login> {
                LoginScreen(
                    onLoginSuccess = {
                        rootBackStack.setAll(Routes.MainDashboard)
                    },
                    onNavigateToRegister = {
                        rootBackStack.navigateTo(Routes.Register)
                    }
                )
            }

            entry<Routes.Register> {
                RegisterScreen(
                    onBack = {
                        rootBackStack.navigateBack()
                    }
                )
            }

            entry<Routes.MainDashboard>{
                MainScreen()
            }
        },
        // Aquí personalizamos la animación según el destino
        transitionSpec = {
            val destination = rootBackStack.currentRoute
            when(destination){
                is Routes.MainDashboard -> slideVerticalTransition(false)
                is Routes.Register -> myTransitionScreen(false)
                else -> fadeIn(animationSpec = tween(500)) togetherWith fadeOut(animationSpec = tween(500))
            }
        },
        popTransitionSpec = {
            val destination = rootBackStack.currentRoute
            when(destination){
                is Routes.MainDashboard -> slideVerticalTransition(false)
                else -> myTransitionScreen(true)
            }
        },
        predictivePopTransitionSpec = {
            val destination = rootBackStack.currentRoute
            when(destination){
                is Routes.MainDashboard -> slideVerticalTransition(false)
                else -> myTransitionScreen(true)
            }
        }
    )
}