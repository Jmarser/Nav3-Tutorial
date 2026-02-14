package com.jmarser.nav3tutorial.navigation

import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey

/**
 * Project: Nav3Tutorial
 * File: NavEx
 * Author: Tu Jmarser <aenur32@gmail.com>
 * Created: 08/12/2025
 */

/**
 * Extensión genérica para navegar a una nueva pantalla (Push)
 */
fun <T : NavKey> NavBackStack<T>.navigateTo(screen: T) {
    this.add(screen)
}

/**
 * Extensión genérica para volver atrás (Pop)
 */
fun <T : NavKey> NavBackStack<T>.navigateBack() {
    if (this.isNotEmpty()) {
        this.removeLastOrNull()
    }
}

/**
 * Extensión para volver a una pantalla específica
 */
fun <T : NavKey> NavBackStack<T>.navigateBackTo(screen: T) {
    if (this.isEmpty() || screen !in this) return

    while (this.isNotEmpty() && this.last() != screen) {
        this.removeLastOrNull()
    }
}

/** Función de extensión para resetear la pila (necesaria para el requisito del botón atrás)
* Limpia toda la pila y establece una nueva raíz.
* Ideal para pasar de Login a Home.
*/
fun <T : NavKey> NavBackStack<T>.setAll(screen: T) {
    this.clear()
    this.add(screen)
}

/**
 * Devuelve la pantalla que está en la cima de la pila
 */
val <T: NavKey> NavBackStack<T>.currentRoute: T?
    get() = this.lastOrNull()