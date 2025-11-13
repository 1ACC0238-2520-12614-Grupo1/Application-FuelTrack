package com.example.fueltrackprot.supplier.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fueltrackprot.common.ui.components.PendingOrderCard
import com.example.fueltrackprot.supplier.presentation.PendingVM

@Composable
fun PendingOrdersScreen(
    repo: com.example.fueltrackprot.di.FakeRepos,
    onAssign: (String) -> Unit,
) {
    val vm = remember { PendingVM(repo) }
    LaunchedEffect(Unit) { vm.load() }

    if (vm.state.items.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            ElevatedCard {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("No hay órdenes pendientes", style = MaterialTheme.typography.titleMedium)
                    Text("Cuando entren nuevas solicitudes, aparecerán aquí.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
        return
    }

    LazyColumn(
        Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(vm.state.items) { po ->
            PendingOrderCard(
                po,
                onAssign = { onAssign(po.id) }
            )
        }
    }
}
