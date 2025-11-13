package com.example.fueltrackprot.client.presentation.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.*
import com.example.fueltrackprot.client.presentation.navigation.ClientRoutes
import com.example.fueltrackprot.client.presentation.navigation.navigateBottomBar
import com.example.fueltrackprot.di.FakeRepos
import com.example.fueltrackprot.di.OrderStatus
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClientShell(repos: FakeRepos, onLogout: () -> Unit) {
    val nav = rememberNavController()
    val backStack by nav.currentBackStackEntryAsState()
    val currentDest = backStack?.destination
    val currentRoute = currentDest?.route

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()

    val activeOrders by remember {
        derivedStateOf {
            repos.getMyOrders().count {
                it.status != OrderStatus.RECONCILED && it.status != OrderStatus.CANCELLED
            }
        }
    }

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            TopAppBar(
                title = { Text(ClientRoutes.titleFor(currentRoute)) },
                actions = { TextButton(onClick = onLogout) { Text("Salir") } },
                scrollBehavior = scrollBehavior
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            if (currentRoute != ClientRoutes.Payment) {
                FloatingActionButton(onClick = { nav.navigate(ClientRoutes.Quote) { launchSingleTop = true } }) {
                    Icon(Icons.Outlined.Add, contentDescription = "Cotizar")
                }
            }
        },
        bottomBar = {
            NavigationBar {
                ClientRoutes.bottomItems.forEach { item ->
                    val selected = currentDest?.hierarchy?.any { it.route == item.route } == true
                    NavigationBarItem(
                        selected = selected,
                        onClick = { nav.navigateBottomBar(item.route) },
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        label = {
                            if (item.route == ClientRoutes.Orders && activeOrders > 0) {
                                BadgedBox(badge = { Badge { Text(activeOrders.toString()) } }) {
                                    Text(item.label)
                                }
                            } else {
                                Text(item.label)
                            }
                        }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = nav,
            startDestination = ClientRoutes.startDestination,
            modifier = Modifier.padding(padding)
        ) {
            composable(ClientRoutes.Home) {
                ClientHomeScreen(
                    repo = repos,
                    onGoToQuote = { nav.navigate(ClientRoutes.Quote) },
                    onGoToOrders = { nav.navigateBottomBar(ClientRoutes.Orders) },
                    onBackToLogin = onLogout,
                    onGoToPayment = { nav.navigateBottomBar(ClientRoutes.Payment) }
                )
            }
            composable(ClientRoutes.Orders) { OrdersScreen(repo = repos, onBack = { }) }
            composable(ClientRoutes.Payment) { PaymentScreen(repo = repos) }
            composable(ClientRoutes.Profile) { ProfileScreen(repo = repos, onLogout = onLogout) }

            // Fuera de la bottom bar
            composable(ClientRoutes.Quote) {
                QuoteCompareScreen(
                    repo = repos,
                    onOrderCreated = {
                        nav.navigateBottomBar(ClientRoutes.Orders)
                        scope.launch { snackbarHostState.showSnackbar("Orden creada exitosamente.") }
                    },
                    onRequirePayment = {
                        nav.navigateBottomBar(ClientRoutes.Payment)
                        scope.launch { snackbarHostState.showSnackbar("Agrega un método de pago para confirmar la orden.") }
                    }
                )
            }
        }
    }
}
