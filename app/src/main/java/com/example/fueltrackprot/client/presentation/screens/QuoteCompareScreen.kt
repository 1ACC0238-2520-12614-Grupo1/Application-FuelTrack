package com.example.fueltrackprot.client.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.fueltrackprot.client.presentation.QuoteVM
import com.example.fueltrackprot.common.ui.components.AppScaffold
import com.example.fueltrackprot.common.ui.components.QuoteCard
import com.example.fueltrackprot.di.FakeRepos

private enum class QuoteSort { PRICE, ETA }

@Composable
fun QuoteCompareScreen(
    repo: FakeRepos,
    onOrderCreated: () -> Unit,
    onRequirePayment: () -> Unit = {}   // ⬅️ callback cuando falta tarjeta
) {
    val vm = remember { QuoteVM(repo) }

    val ventanaPresets = listOf("8-12", "12-16", "16-20")
    var volumeField by remember { mutableStateOf(vm.state.volumeLiters.toString()) }
    var volumeSlider by remember { mutableIntStateOf(vm.state.volumeLiters.coerceIn(1000, 20000)) }
    var sort by remember { mutableStateOf(QuoteSort.PRICE) }
    var selectedSuppliers by remember { mutableStateOf<Set<String>>(emptySet()) }

    LaunchedEffect(Unit) { vm.requestQuotes() }

    val processedQuotes by remember(vm.state.quotes, selectedSuppliers, sort) {
        derivedStateOf {
            var list = vm.state.quotes
            if (selectedSuppliers.isNotEmpty()) {
                list = list.filter { it.supplierName in selectedSuppliers }
            }
            when (sort) {
                QuoteSort.PRICE -> list.sortedBy { it.totalPriceCents }
                QuoteSort.ETA   -> list.sortedBy { it.etaMinutes }
            }
        }
    }

    AppScaffold(title = "Comparar proveedores") { p ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(p),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            /* ======= Parámetros: Volumen ======= */
            item {
                Text("Parámetros de cotización", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = volumeField,
                        onValueChange = { txt ->
                            val onlyDigits = txt.filter { it.isDigit() }.take(5)
                            volumeField = onlyDigits
                            onlyDigits.toIntOrNull()?.let {
                                volumeSlider = it.coerceIn(1000, 20000)
                                vm.changeVolume(volumeSlider)
                            }
                        },
                        label = { Text("Volumen (L)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f)
                    )
                    TextButton(onClick = {
                        volumeSlider = 5000
                        volumeField = "5000"
                        vm.changeVolume(5000)
                    }) { Text("5,000 L") }
                }
                Slider(
                    value = volumeSlider.toFloat(),
                    onValueChange = { v ->
                        val liters = v.toInt().coerceIn(1000, 20000)
                        volumeSlider = liters
                        volumeField = liters.toString()
                        vm.changeVolume(liters)
                    },
                    valueRange = 1000f..20000f,
                    steps = ((20000 - 1000) / 500) - 1
                )
            }

            /* ======= Ventana horaria ======= */
            item {
                Text("Ventana horaria", style = MaterialTheme.typography.titleSmall)
                Spacer(Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(ventanaPresets) { w ->
                        val selected = vm.state.window == w
                        FilterChip(
                            selected = selected,
                            onClick = { vm.changeWindow(w) },
                            label = { Text(w) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer
                            )
                        )
                    }
                    item {
                        FilterChip(
                            selected = ventanaPresets.none { it == vm.state.window },
                            onClick = { /* editable en el campo siguiente */ },
                            label = { Text("Personalizada") }
                        )
                    }
                }
                Spacer(Modifier.height(6.dp))
                OutlinedTextField(
                    value = vm.state.window,
                    onValueChange = vm::changeWindow,
                    label = { Text("Ventana (ej. 8-12)") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            /* ======= Ordenar por ======= */
            item {
                Text("Ordenar por", style = MaterialTheme.typography.titleSmall)
                Spacer(Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = sort == QuoteSort.PRICE,
                        onClick = { sort = QuoteSort.PRICE },
                        label = { Text("Precio") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer
                        )
                    )
                    FilterChip(
                        selected = sort == QuoteSort.ETA,
                        onClick = { sort = QuoteSort.ETA },
                        label = { Text("ETA") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer
                        )
                    )
                }
            }

            /* ======= Acciones ======= */
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = { vm.requestQuotes(); selectedSuppliers = emptySet() }) { Text("Buscar") }
                    TextButton(onClick = {
                        vm.changeWindow("8-12")
                        vm.changeVolume(5000)
                        volumeSlider = 5000
                        volumeField = "5000"
                        sort = QuoteSort.PRICE
                        selectedSuppliers = emptySet()
                    }) { Text("Reset") }
                }
                Spacer(Modifier.height(8.dp))
                Divider()
            }

            /* ======= Loading / Data ======= */
            if (vm.state.loading) {
                item { LinearProgressIndicator(Modifier.fillMaxWidth()) }
            } else {

                // Filtro por proveedor visible y scrollable
                val suppliers = vm.state.quotes.map { it.supplierName }.distinct()
                if (suppliers.isNotEmpty()) {
                    item {
                        Text("Filtrar por proveedor", style = MaterialTheme.typography.titleSmall)
                        Spacer(Modifier.height(6.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            item {
                                FilterChip(
                                    selected = selectedSuppliers.isEmpty(),
                                    onClick = { selectedSuppliers = emptySet() },
                                    label = { Text("Todos") },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer
                                    )
                                )
                            }
                            items(suppliers) { name ->
                                val sel = name in selectedSuppliers
                                FilterChip(
                                    selected = sel,
                                    onClick = {
                                        selectedSuppliers =
                                            if (sel) selectedSuppliers - name else selectedSuppliers + name
                                    },
                                    label = { Text(name) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer
                                    )
                                )
                            }
                        }
                    }
                }

                // Resultados
                if (processedQuotes.isEmpty()) {
                    item {
                        ElevatedCard {
                            Column(Modifier.padding(16.dp)) {
                                Text("Sin resultados", style = MaterialTheme.typography.titleMedium)
                                Spacer(Modifier.height(6.dp))
                                Text(
                                    "Ajusta filtros o cambia la ventana horaria.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                } else {
                    itemsIndexed(processedQuotes) { idx, q ->
                        QuoteCard(q, onSelect = {
                            val hasCard = !repo.getCard()?.number.isNullOrBlank()
                            if (!hasCard) {
                                onRequirePayment()          // ⬅️ manda a Pago
                            } else {
                                vm.selectQuoteCreateOrder(idx)
                                onOrderCreated()            // ⬅️ navega a Órdenes
                            }
                        })
                    }
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
