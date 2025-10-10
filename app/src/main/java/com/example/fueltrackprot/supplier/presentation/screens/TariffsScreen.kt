package com.example.fueltrackprot.supplier.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.LocalGasStation
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.fueltrackprot.supplier.presentation.TariffsVM
import kotlinx.coroutines.launch
import kotlin.math.max

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TariffsScreen(
    repo: com.example.fueltrackprot.di.FakeRepos
) {
    val vm = remember { TariffsVM(repo) }
    LaunchedEffect(Unit) { vm.load() }

    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    var deletingId by remember { mutableStateOf<String?>(null) }
    var editingId by remember { mutableStateOf<String?>(null) }

    val presets = remember { listOf("8-12", "12-16", "16-20") }

    var selectedWindows by remember(vm.state.windows) {
        mutableStateOf(vm.state.windows.split(",").map { it.trim() }.filter { it.isNotEmpty() }.toMutableSet())
    }
    fun syncWindows() { vm.onWindows(selectedWindows.joinToString(",")) }

    val zoneError = vm.state.zone.isBlank()
    val priceError = (vm.state.priceCents.toLongOrNull() ?: -1L) < 0L
    val freightError = (vm.state.freightCents.toLongOrNull() ?: -1L) < 0L

    val litersExample = 5_000L
    val priceCents = vm.state.priceCents.toLongOrNull() ?: 0L
    val freightCents = vm.state.freightCents.toLongOrNull() ?: 0L
    val exampleTotal = (priceCents * litersExample + max(0L, freightCents)) / 100.0

    // ---------- SCROLLABLE ----------
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .imePadding(),                       // evita que el teclado tape campos
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Snackbar host arriba
        item { SnackbarHost(snackbar) }

        // ---------- FORM ----------
        item {
            ElevatedCard {
                Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Outlined.LocalGasStation, null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.width(8.dp))
                        Text("Nueva tarifa", style = MaterialTheme.typography.titleMedium)
                    }

                    OutlinedTextField(
                        value = vm.state.zone,
                        onValueChange = vm::onZone,
                        label = { Text("Zona") },
                        isError = zoneError,
                        supportingText = { if (zoneError) Text("Obligatorio") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedTextField(
                            value = vm.state.priceCents,
                            onValueChange = { vm.onPrice(it.filter(Char::isDigit)) },
                            label = { Text("Precio/L (céntimos)") },
                            isError = priceError,
                            supportingText = { Text("Ej: 420 = S/. 4.20 por litro") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = vm.state.freightCents,
                            onValueChange = { vm.onFreight(it.filter(Char::isDigit)) },
                            label = { Text("Flete (céntimos)") },
                            isError = freightError,
                            supportingText = { Text("Ej: 180 = S/. 1.80 (por pedido)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Text("Ventanas horarias", style = MaterialTheme.typography.titleSmall)

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        SuggestionChip(onClick = { selectedWindows.clear(); syncWindows() }, label = { Text("Limpiar") })
                        presets.forEach { w ->
                            FilterChip(
                                selected = selectedWindows.contains(w),
                                onClick = {
                                    if (selectedWindows.contains(w)) selectedWindows.remove(w) else selectedWindows.add(w)
                                    syncWindows()
                                },
                                label = { Text(w) }
                            )
                        }
                    }

                    OutlinedTextField(
                        value = vm.state.windows,
                        onValueChange = {
                            vm.onWindows(it)
                            selectedWindows = it.split(",").map { s -> s.trim() }.filter { s -> s.isNotEmpty() }.toMutableSet()
                        },
                        label = { Text("Ventanas personalizadas (separadas por coma)") },
                        placeholder = { Text("8-12, 12-16") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    ElevatedCard(colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                        Column(Modifier.padding(12.dp)) {
                            Text("Ejemplo total (5 000 L)", style = MaterialTheme.typography.labelLarge)
                            Text("≈ S/. ${"%.2f".format(exampleTotal)}",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary)
                        }
                    }

                    val canSave = !zoneError && !priceError && !freightError && vm.state.windows.isNotBlank()
                    Button(
                        onClick = {
                            vm.save()
                            editingId = null
                            scope.launch { snackbar.showSnackbar("Tarifa guardada") }
                        },
                        enabled = canSave,
                        modifier = Modifier.fillMaxWidth()
                    ) { Text(if (editingId != null) "Actualizar" else "Guardar") }
                }
            }
        }

        item { Divider() }

        // ---------- LISTA ----------
        item { Text("Tus tarifas", style = MaterialTheme.typography.titleMedium) }

        if (vm.state.items.isEmpty()) {
            item {
                ElevatedCard(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Aún no registras tarifas")
                        Text("Agrega al menos una zona para empezar a recibir cotizaciones.",
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        } else {
            items(vm.state.items, key = { it.id }) { t ->
                ElevatedCard {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(t.zone, style = MaterialTheme.typography.titleMedium)
                            Row {
                                IconButton(onClick = {
                                    editingId = t.id
                                    vm.onZone(t.zone)
                                    vm.onPrice(t.priceCents.toString())
                                    vm.onFreight(t.freightCents.toString())
                                    vm.onWindows(t.windows.joinToString(","))
                                    selectedWindows = t.windows.toMutableSet()
                                }) { Icon(Icons.Outlined.Edit, contentDescription = "Editar") }
                                IconButton(onClick = { deletingId = t.id }) {
                                    Icon(Icons.Outlined.Delete, contentDescription = "Eliminar")
                                }
                            }
                        }

                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            t.windows.forEach { w -> AssistChip(onClick = {}, label = { Text(w) }) }
                        }

                        Text(
                            "Precio/L: S/. ${"%.2f".format(t.priceCents / 100.0)}   •   Flete: S/. ${"%.2f".format(t.freightCents / 100.0)}",
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            item { Spacer(Modifier.height(8.dp)) }
        }
    }

    // Dialogo eliminar
    if (deletingId != null) {
        AlertDialog(
            onDismissRequest = { deletingId = null },
            title = { Text("Eliminar tarifa") },
            text = { Text("¿Seguro que deseas eliminar esta tarifa?") },
            confirmButton = {
                TextButton(onClick = {
                    repo.deleteTariffById(deletingId!!)
                    vm.load()
                    deletingId = null
                }) { Text("Eliminar") }
            },
            dismissButton = { TextButton(onClick = { deletingId = null }) { Text("Cancelar") } }
        )
    }
}
