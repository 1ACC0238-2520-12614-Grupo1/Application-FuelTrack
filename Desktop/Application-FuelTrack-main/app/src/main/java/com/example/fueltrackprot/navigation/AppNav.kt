package com.example.fueltrackprot.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.fueltrackprot.di.FakeRepos
import com.example.fueltrackprot.login.presentation.screens.LoginScreen
import com.example.fueltrackprot.client.presentation.screens.ClientShell
import com.example.fueltrackprot.supplier.presentation.screens.SupplierShell

object RootRoutes {
    const val LOGIN = "login_root"
    const val CLIENT_SHELL = "client_shell"
    const val SUPPLIER_SHELL = "supplier_shell"
}

@Composable
fun AppNav() {
    val nav = rememberNavController()
    val repos = remember { FakeRepos }

    NavHost(navController = nav, startDestination = RootRoutes.LOGIN) {
        composable(RootRoutes.LOGIN) {
            LoginScreen(
                onLoggedAsClient = { nav.navigate(RootRoutes.CLIENT_SHELL) { popUpTo(0) } },
                onLoggedAsSupplier = { nav.navigate(RootRoutes.SUPPLIER_SHELL) { popUpTo(0) } }
            )
        }
        composable(RootRoutes.CLIENT_SHELL) { ClientShell(repos) { nav.navigate(RootRoutes.LOGIN) { popUpTo(0) } } }
        composable(RootRoutes.SUPPLIER_SHELL) { SupplierShell(repos) { nav.navigate(RootRoutes.LOGIN) { popUpTo(0) } } }
    }
}
