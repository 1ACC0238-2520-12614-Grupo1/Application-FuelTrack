// app/src/main/java/com/example/fueltrackprot/supplier/presentation/screens/SupplierShell.kt
package com.example.fueltrackprot.supplier.presentation.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.*
import com.example.fueltrackprot.supplier.presentation.navigation.SupplierRoutes
import com.example.fueltrackprot.di.FakeRepos

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupplierShell(repos: FakeRepos, onLogout: () -> Unit) {
    val nav = rememberNavController()
    val backStack by nav.currentBackStackEntryAsState()
    val currentDest = backStack?.destination
    val currentRoute = currentDest?.route

    val scroll = TopAppBarDefaults.pinnedScrollBehavior()
    val snackbar = remember { SnackbarHostState() }

    Scaffold(
        modifier = Modifier.nestedScroll(scroll.nestedScrollConnection),
        topBar = {
            TopAppBar(
                title = { Text(SupplierRoutes.titleFor(currentRoute)) },
                actions = { TextButton(onClick = onLogout) { Text("Salir") } },
                scrollBehavior = scroll
            )
        },
        snackbarHost = { SnackbarHost(snackbar) },
        bottomBar = {
            NavigationBar {
                SupplierRoutes.bottomItems.forEach { item ->
                    val selected = currentDest?.hierarchy?.any { it.route == item.route } == true
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            nav.navigate(item.route) {
                                popUpTo(nav.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = nav,
            startDestination = SupplierRoutes.startDestination,
            modifier = Modifier.padding(padding)
        ) {
            composable(SupplierRoutes.Dashboard) {
                SupplierHomeScreen(
                    onGoToPending = { nav.navigate(SupplierRoutes.Orders) },
                    onGoToTariffs = { nav.navigate(SupplierRoutes.Tariffs) },
                    onBackToLogin = onLogout
                )
            }
            composable(SupplierRoutes.Orders) {
                OrdersManageScreen(repo = repos)
            }
            composable(SupplierRoutes.Tariffs) {
                TariffsScreen(repo = repos)
            }
            composable(SupplierRoutes.Assign) {
                AssignScreen(repo = repos, orderId = null, onAssigned = { /* no-op */ })
            }
        }
    }
}
