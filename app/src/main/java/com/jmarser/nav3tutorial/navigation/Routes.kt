package com.jmarser.nav3tutorial.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

/**
 * Project: Nav3Tutorial
 * File: Routes
 * Author: Tu Jmarser <aenur32@gmail.com>
 * Created: 08/12/2025
 */
 
sealed interface Routes: NavKey {

    @Serializable
    data object Home: Routes

    @Serializable
    data class Detail(val id: String): Routes

}