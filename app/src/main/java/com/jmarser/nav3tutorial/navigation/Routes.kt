package com.jmarser.nav3tutorial.navigation

import android.os.Parcelable
import androidx.navigation3.runtime.NavKey
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

/**
 * Project: Nav3Tutorial
 * File: Routes
 * Author: Tu Jmarser <aenur32@gmail.com>
 * Created: 08/12/2025
 */

/**
 * Define todas las posibles rutas de la aplicación de forma tipada.
 */
@Serializable
sealed interface Routes: NavKey {

    @Serializable
    data object Login: Routes

    @Serializable
    data object Register: Routes

    @Serializable
    data object MainDashboard : Routes

    // Rutas para los contenidos de las pestañas
    @Serializable
    data object Person: Routes

    @Serializable
    data class PersonDetail(val id: String) : Routes

    @Serializable
    data object Planet : Routes

    @Serializable
    data class PlanetDetail(val id: String) : Routes

    @Serializable
    data object Profile: Routes

}

@Serializable
@Parcelize
sealed interface TabRoute: NavKey, Parcelable{
    @Serializable
    @Parcelize
    data object PlanetTab: TabRoute
    @Serializable
    @Parcelize
    data object PersonTab: TabRoute
    @Serializable
    @Parcelize
    data object ProfileTab: TabRoute
}