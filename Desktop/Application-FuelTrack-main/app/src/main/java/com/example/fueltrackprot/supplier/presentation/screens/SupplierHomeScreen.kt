package com.example.fueltrackprot.supplier.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AssignmentTurnedIn
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.LocalGasStation
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SupplierHomeScreen(
    onGoToPending: () -> Unit,
    onGoToTariffs: () -> Unit,
    onBackToLogin: () -> Unit // ← sigue existiendo por compatibilidad, pero NO se usa aquí
) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero / resumen (SIN botón "Salir")
        ElevatedCard {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Outlined.LocalGasStation,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("Panel de proveedor", style = MaterialTheme.typography.titleMedium)
                    Text(
                        "Gestiona órdenes, asignaciones y tus tarifas en un solo lugar.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Accesos rápidos
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            QuickTile(
                icon = Icons.Outlined.AssignmentTurnedIn,
                title = "Órdenes",
                subtitle = "Gestionar estados",
                onClick = onGoToPending,
                modifier = Modifier.weight(1f)
            )
            QuickTile(
                icon = Icons.Outlined.Settings,
                title = "Tarifas",
                subtitle = "Zonas y ventanas",
                onClick = onGoToTariffs,
                modifier = Modifier.weight(1f)
            )
        }

        AssistChip(
            onClick = onGoToTariffs,
            label = { Text("Tip: mantén tus tarifas actualizadas para ganar más cotizaciones") }
        )

        // espacio final para respiración visual
        Spacer(Modifier.weight(1f))
    }
}

@Composable
private fun QuickTile(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    ElevatedCard(onClick = onClick, modifier = modifier) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall)
                Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            // En lugar de "Abrir" como TextButton, usamos un chevron limpio
            Icon(Icons.Outlined.ChevronRight, contentDescription = null)
        }
    }
}
