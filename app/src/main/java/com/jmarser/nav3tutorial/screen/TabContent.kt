package com.jmarser.nav3tutorial.screen


import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.jmarser.nav3tutorial.navigation.Routes
import com.jmarser.nav3tutorial.navigation.TabRoute
import com.jmarser.nav3tutorial.navigation.myTransitionScreen
import com.jmarser.nav3tutorial.navigation.navigateBack
import com.jmarser.nav3tutorial.navigation.navigateTo

@Composable
fun TabContent(tab: TabRoute) {
    val tabBackStack: NavBackStack<NavKey> = rememberNavBackStack(
        when (tab) {
            TabRoute.HomeTab -> Routes.Home
            TabRoute.SearchTab -> Routes.Search
            TabRoute.ProfileTab -> Routes.Profile
        }
    )

    NavDisplay(
        backStack = tabBackStack,
        onBack = {
            if (tabBackStack.size > 1){
                tabBackStack.navigateBack()
            }
        },
        entryProvider = entryProvider {
            entry<Routes.Home> {
                HomeScreen { id ->
                    tabBackStack.navigateTo(Routes.Detail(id))
                }
            }
            entry<Routes.Search> {
                SearchScreen()
            }
            entry<Routes.Profile> {
                ProfileScreen()
            }
            entry<Routes.Detail> { key ->
                DetailScreen(id = key.id) {
                    tabBackStack.navigateBack()
                }
            }
        },
        transitionSpec = { myTransitionScreen() },
        popTransitionSpec = {myTransitionScreen(true)},
        predictivePopTransitionSpec = {myTransitionScreen(true)}
    )
}

