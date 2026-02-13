package com.jmarser.nav3tutorial.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.jmarser.nav3tutorial.screen.MainScreen

/**
 * Project: Nav3Tutorial
 * File: NavWrapper
 * Author: Tu Jmarser <aenur32@gmail.com>
 * Created: 08/12/2025
 */
 
@Composable
fun NavWrapper() {

    val rootBackStack : NavBackStack<NavKey> = rememberNavBackStack(Routes.MainDashboard)

    NavDisplay(
        backStack = rootBackStack,
        entryProvider = entryProvider {
            entry<Routes.MainDashboard>{
                MainScreen()
            }
        }
    )
}