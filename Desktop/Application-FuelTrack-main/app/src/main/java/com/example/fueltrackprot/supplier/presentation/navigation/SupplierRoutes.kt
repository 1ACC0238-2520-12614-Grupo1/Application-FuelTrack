// app/src/main/java/com/example/fueltrackprot/supplier/presentation/navigation/SupplierRoutes.kt
package com.example.fueltrackprot.supplier.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.ListAlt
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.ui.graphics.vector.ImageVector

object SupplierRoutes {
    const val Dashboard = "supplier/dashboard"
    const val Orders    = "supplier/orders"
    const val Tariffs   = "supplier/tariffs"
    const val Assign    = "supplier/assign"

    data class BottomItem(
        val route: String,
        val icon: ImageVector,
        val label: String
    )

    val bottomItems = listOf(
        BottomItem(Dashboard, Icons.Outlined.Home,   "Inicio"),
        BottomItem(Orders,    Icons.Outlined.ListAlt,"Órdenes"),
        BottomItem(Tariffs,   Icons.Outlined.Settings,"Tarifas")
    )

    fun titleFor(route: String?): String = when (route) {
        Dashboard -> "Proveedor"
        Orders    -> "Gestionar estados"
        Tariffs   -> "Tarifas y ventanas"
        Assign    -> "Asignar cisterna"
        else      -> "Proveedor"
    }

    // Ruta inicial de la pestaña
    const val startDestination = Dashboard
}
