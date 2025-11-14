package com.example.fueltrackprot.client.presentation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FilterList
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.example.fueltrackprot.R
import com.example.fueltrackprot.client.presentation.OrdersVM
import com.example.fueltrackprot.common.ui.components.OrderProgressStepper
import com.example.fueltrackprot.common.ui.components.StatusBadge
import com.example.fueltrackprot.di.FakeRepos
import com.example.fueltrackprot.di.OrderStatus
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.TextFieldDefaults

@Composable
fun OrdersScreen(
    repo: FakeRepos,
    onBack: () -> Unit,
    onGoToQuote: () -> Unit = {}
) {
    val vm = remember { OrdersVM(repo) }
    LaunchedEffect(Unit) { vm.load() }

    // --- UI state ---
    var query by remember { mutableStateOf(TextFieldValue("")) }
    var selectedStatus by remember { mutableStateOf<OrderStatus?>(null) }
    var selectedSupplier by remember { mutableStateOf<String?>(null) }
    var sortExpanded by remember { mutableStateOf(false) }
    var sort by remember { mutableStateOf(SortOption.DATE_DESC) }
    val vinoColor = Color(0xFF4E3C3C)


    // Derivados
    val items = vm.state.items
    val suppliers = remember(items) { items.map { it.supplierName }.distinct() }
    val countByStatus = remember(items) { items.groupingBy { it.status }.eachCount() }

    val filtered = remember(items, query.text, selectedStatus, selectedSupplier, sort) {
        items
            .asSequence()
            .filter { o ->
                val q = query.text.trim().lowercase()
                if (q.isEmpty()) true
                else o.id.lowercase().contains(q) || o.supplierName.lowercase().contains(q)
            }
            .filter { o -> selectedStatus?.let { o.status == it } ?: true }
            .filter { o -> selectedSupplier?.let { o.supplierName == it } ?: true }
            .let { seq ->
                when (sort) {
                    SortOption.DATE_DESC -> seq.toList()
                    SortOption.PRICE_ASC -> seq.sortedBy { it.estimatedPriceCents }.toList()
                    SortOption.STATUS -> seq.sortedBy { it.status.ordinal }.toList()
                }
            }
    }

    // ======= CONTENIDO (sin AppScaffold) =======
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.home_background),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header con buscador + botón de orden
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    Box {
                        IconButton(onClick = { sortExpanded = true }) {
                            Icon(Icons.Outlined.FilterList, contentDescription = "Ordenar")
                        }
                        DropdownMenu(
                            expanded = sortExpanded,
                            onDismissRequest = { sortExpanded = false }) {
                            DropdownMenuItem(
                                text = { Text("Más recientes") },
                                onClick = { sort = SortOption.DATE_DESC; sortExpanded = false })
                            DropdownMenuItem(
                                text = { Text("Por precio (↑)") },
                                onClick = { sort = SortOption.PRICE_ASC; sortExpanded = false })
                            DropdownMenuItem(
                                text = { Text("Por estado") },
                                onClick = { sort = SortOption.STATUS; sortExpanded = false })
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                        value = query,
                        onValueChange = { query = it },
                        label = { Text("Buscar por ID o proveedor") },
                        modifier = Modifier.fillMaxWidth()
                    )
            }

            // ======= ESTADOS (CHIPS SCROLLABLE) =======
            item {
                Spacer(Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        StatusFilterChip(
                            label = "Todos",
                            selected = selectedStatus == null,
                            count = items.size,
                            onClick = { selectedStatus = null }
                        )
                    }
                    items(OrderStatus.values()) { st ->
                        StatusFilterChip(
                            label = st.name.replace('_', ' '),
                            selected = selectedStatus == st,
                            count = countByStatus[st] ?: 0,
                            onClick = { selectedStatus = st }
                        )
                    }
                }
            }

            // ======= PROVEEDOR (CHIPS SCROLLABLE) =======
            if (suppliers.isNotEmpty()) {
                item {
                    Text("Filtrar por proveedor", style = MaterialTheme.typography.titleSmall)
                    Spacer(Modifier.height(6.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = selectedSupplier == null,
                                onClick = { selectedSupplier = null },
                                label = { Text("Todos") },
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = Color(0xFF4E3C3C),
                                    labelColor = Color.White,
                                    selectedLabelColor = Color.White,
                                    selectedContainerColor = Color(0xFF4E3C3C)
                                )
                            )
                        }
                        items(suppliers) { name ->
                            FilterChip(
                                selected = selectedSupplier == name,
                                onClick = { selectedSupplier = name },
                                label = { Text(name) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer
                                )
                            )
                        }
                    }
                }
            }

            // Separador visual
            item {
                Spacer(Modifier.height(8.dp))
                Divider()
            }

            // ======= EMPTY STATE =======
            if (items.isEmpty()) {
                item {
                    ElevatedCard {
                        Column(Modifier.padding(20.dp)) {
                            Text(
                                "Aún no tienes órdenes",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                "Crea tu primera orden cotizando con los distribuidores disponibles.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.height(12.dp))
                            Button(onClick = onGoToQuote, modifier = Modifier.fillMaxWidth()) {
                                Text("Cotizar ahora")
                            }
                        }
                    }
                }
            }

            // ======= LISTA =======
            items(filtered) { o ->
                ElevatedCard {
                    Column(Modifier.padding(16.dp)) {
                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(o.id, style = MaterialTheme.typography.titleMedium)
                            // lugar para futuros badges
                            BadgedBox(badge = { Badge { /* demo */ } }) { }
                        }
                        Spacer(Modifier.height(2.dp))
                        Text("Proveedor: ${o.supplierName}")
                        Spacer(Modifier.height(6.dp))
                        StatusBadge(o.status)
                        Spacer(Modifier.height(12.dp))
                        OrderProgressStepper(o.status)
                        Spacer(Modifier.height(8.dp))
                        Text("Total estimado: S/. ${o.estimatedPriceCents / 100.0}")
                        o.scheduledWindow?.let {
                            Text("Ventana: $it", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
private enum class SortOption { DATE_DESC, PRICE_ASC, STATUS }

/* ---- Chip reusable con contador ---- */
@Composable
private fun StatusFilterChip(
    label: String,
    selected: Boolean,
    count: Int,
    onClick: () -> Unit
) {
    val colors = FilterChipDefaults.filterChipColors(
        containerColor = Color(0xFF4E3C3C),
        labelColor = Color.White,
        selectedContainerColor = Color(0xFF4E3C3C),
        selectedLabelColor = Color.White
    )
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text("$label${if (count > 0) " ($count)" else ""}") },
        colors = colors
    )
}
