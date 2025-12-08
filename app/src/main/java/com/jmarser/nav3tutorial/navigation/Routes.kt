package com.jmarser.nav3tutorial.navigation

import androidx.navigation3.runtime.NavKey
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
sealed interface Routes: NavKey {

    // Destino si argumentos.
    @Serializable
    data object Home: Routes

    // Destino con argumentos. El argumento "id" es tipado como String
    @Serializable
    data class Detail(val id: String): Routes

}