package com.jmarser.nav3tutorial.navigation

import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey

/**
 * Project: Nav3Tutorial
 * File: NavEx
 * Author: Tu Jmarser <aenur32@gmail.com>
 * Created: 08/12/2025
 */

fun NavBackStack<NavKey>.navigateTo(screen: NavKey){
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
}