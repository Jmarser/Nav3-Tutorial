package com.jmarser.nav3tutorial.navigation

import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey

/**
 * Project: Nav3Tutorial
 * File: NavEx
 * Author: Tu Jmarser <aenur32@gmail.com>
 * Created: 08/12/2025
 */

/*fun NavBackStack<NavKey>.navigateTo(screen: NavKey){
    add(screen)
}

fun NavBackStack<NavKey>.navigateBack(){
    if (isEmpty()) return
    removeLastOrNull()
}

fun NavBackStack<NavKey>.navigateBackTo(screen: NavKey){
    // Comprobamos que la pila no este vacía
    if (isEmpty()) return

    // Comprobamos que la pantalla a la que queremos volver se encuentra en la pila
    if (screen !in this) return

    // Recorremos la pila eliminando las pantallas almacenadas hasta encontrar la que buscamos
    while (isNotEmpty() && last() != screen){
        removeLastOrNull()
    }
}*/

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