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
            TabRoute.PlanetTab -> Routes.Planet
            TabRoute.PersonTab -> Routes.Person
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
            entry<Routes.Planet> {
                PlanetScreen() { id ->
                    tabBackStack.navigateTo(Routes.PlanetDetail(id))
                }
            }
            entry<Routes.PlanetDetail> { key ->
                PlanetDetailScreen(id = key.id) {
                    tabBackStack.navigateBack()
                }
            }
            entry<Routes.Person> {
                PersonScreen(){id ->
                    tabBackStack.navigateTo(Routes.PersonDetail(id))
                }
            }
            entry<Routes.PersonDetail> { key ->
                PersonDetailScreen(id = key.id) {
                    tabBackStack.navigateBack()
                }
            }
            entry<Routes.Profile> {
                ProfileScreen()
            }

        },
        transitionSpec = { myTransitionScreen() },
        popTransitionSpec = {myTransitionScreen(true)},
        predictivePopTransitionSpec = {myTransitionScreen(true)}
    )
}

