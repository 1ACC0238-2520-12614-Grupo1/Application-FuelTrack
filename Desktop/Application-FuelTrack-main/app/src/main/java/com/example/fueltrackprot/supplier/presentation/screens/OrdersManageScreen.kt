package com.example.fueltrackprot.supplier.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fueltrackprot.common.ui.components.StatusBadge
import com.example.fueltrackprot.di.FakeRepos
import com.example.fueltrackprot.di.OrderStatus

@Composable
fun OrdersManageScreen(repo: FakeRepos) {
    var orders by remember { mutableStateOf(repo.getMyOrders()) }
    var filter: OrderStatus? by remember { mutableStateOf(null) }

    val statuses = OrderStatus.values()
    val filtered = remember(orders, filter) {
        if (filter == null) orders else orders.filter { it.status == filter }
    }

    Column(Modifier.fillMaxSize()) {
        // filtros de estado
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                FilterChip(
                    selected = filter == null,
                    onClick = { filter = null },
                    label = { Text("Todos") }
                )
            }
            items(statuses) { st ->
                FilterChip(
                    selected = filter == st,
                    onClick = { filter = st },
                    label = { Text(st.name.replace('_', ' ')) }
                )
            }
        }

        Divider()

        if (filtered.isEmpty()) {
            // estado vacío elegante
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                ElevatedCard {
                    Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Sin órdenes para este filtro", style = MaterialTheme.typography.titleMedium)
                        Text(
                            "Cuando ingresen nuevas órdenes, podrás actualizarlas aquí.",
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            return@Column
        }

        LazyColumn(
            Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filtered) { o ->
                ElevatedCard {
                    Column(Modifier.padding(16.dp)) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(o.id, style = MaterialTheme.typography.titleMedium)
                            StatusBadge(o.status)
                        }
                        Spacer(Modifier.height(8.dp))

                        // acciones compactas estilo "segmentadas"
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            SmallAction("Asignar")   { repo.updateStatus(o.id, OrderStatus.ASSIGNED);   orders = repo.getMyOrders() }
                            SmallAction("En ruta")   { repo.updateStatus(o.id, OrderStatus.EN_ROUTE);   orders = repo.getMyOrders() }
                            SmallAction("En sitio")  { repo.updateStatus(o.id, OrderStatus.ON_SITE);    orders = repo.getMyOrders() }
                            SmallAction("Entregado") { repo.updateStatus(o.id, OrderStatus.DELIVERED);  orders = repo.getMyOrders() }
                            SmallAction("Conciliar") { repo.updateStatus(o.id, OrderStatus.RECONCILED); orders = repo.getMyOrders() }
                        }
                    }
                }
            }
        }
    }
}

@Composable private fun SmallAction(text: String, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
    ) { Text(text, style = MaterialTheme.typography.labelLarge) }
}
