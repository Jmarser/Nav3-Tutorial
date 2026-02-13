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
    data object MainDashboard : Routes

    // Destino si argumentos.
    @Serializable
    data object Home: Routes

    // Destino con argumentos. El argumento "id" es tipado como String
    @Serializable
    data class Detail(val id: String) : Routes

    @Serializable
    data object Search : Routes

    @Serializable
    data object Profile: Routes

}

@Serializable
@Parcelize
sealed interface TabRoute: NavKey, Parcelable{
    @Serializable
    @Parcelize
    data object HomeTab: TabRoute
    @Serializable
    @Parcelize
    data object SearchTab: TabRoute
    @Serializable
    @Parcelize
    data object ProfileTab: TabRoute
}