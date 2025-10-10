package com.example.fueltrackprot.client.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.ListAlt
import androidx.compose.ui.graphics.vector.ImageVector

object ClientRoutes {
    const val Home = "client/home"
    const val Orders = "client/orders"
    const val Payment = "client/payment"
    const val Profile = "client/profile"
    const val Quote = "client/quote" // fuera de la bottom bar

    fun titleFor(route: String?) = when (route) {
        Home -> "Inicio"
        Orders -> "Mis órdenes"
        Payment -> "Pago"
        Profile -> "Perfil"
        Quote -> "Cotizar"
        else -> "Cliente"
    }

    data class BottomItem(
        val route: String,
        val label: String,
        val icon: ImageVector
    )

    val bottomItems = listOf(
        BottomItem(Home, "Inicio", Icons.Outlined.Home),
        BottomItem(Orders, "Órdenes", Icons.Outlined.ListAlt),
        BottomItem(Payment, "Pago", Icons.Outlined.AccountBalance),
        BottomItem(Profile, "Perfil", Icons.Outlined.AccountCircle),
    )

    val startDestination = Home
}
