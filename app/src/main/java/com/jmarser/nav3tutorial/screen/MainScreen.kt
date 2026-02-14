package com.jmarser.nav3tutorial.screen


import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.jmarser.nav3tutorial.navigation.TabRoute

@Composable
fun MainScreen(
    modifier: Modifier = Modifier
) {

    var selectedTab by rememberSaveable {
        mutableStateOf<TabRoute>(TabRoute.PlanetTab)
    }

    val items = listOf(
        Triple(TabRoute.PlanetTab, "Planetas", Icons.Outlined.Home),
        Triple(TabRoute.PersonTab, "Personajes", Icons.Outlined.Search),
        Triple(TabRoute.ProfileTab, "Perfil", Icons.Outlined.Person)
    )

    BackHandler(enabled = selectedTab != TabRoute.PlanetTab) {
        selectedTab = TabRoute.PlanetTab
    }

    Scaffold(
        modifier = modifier,
        bottomBar = {
            NavigationBar {
                items.forEach { (tab, label, icon) ->
                    NavigationBarItem(
                        selected = selectedTab == tab,
                        onClick = {
                            if (selectedTab != tab){
                                selectedTab = tab
                            }
                        },
                        label = {
                            Text(label)
                        },
                        icon = {
                            Icon(
                                icon,
                                contentDescription = label
                            )
                        }
                    )
                }
            }
        }
    ){paddingValues ->
        Box(
            modifier = Modifier
                .padding(paddingValues)
        ){
            Crossfade(
                targetState = selectedTab,
                label = "Tab_fade"
            ) {currentTab ->
                TabContent(currentTab)
            }
        }
    }
}


