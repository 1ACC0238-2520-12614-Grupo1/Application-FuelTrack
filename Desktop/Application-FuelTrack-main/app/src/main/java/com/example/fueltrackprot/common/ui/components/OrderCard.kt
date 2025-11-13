
package com.example.fueltrackprot.common.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fueltrackprot.di.OrderSummary

@Composable
fun OrderCard(o: OrderSummary, modifier: Modifier = Modifier) {
    ElevatedCard(modifier) {
        Column(Modifier.padding(16.dp)) {
            Text(o.id, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            Text("Proveedor: ${o.supplierName}")
            Text("Ventana: ${o.scheduledWindow ?: "-"}")
            Text("Estado: ${o.status}")
            Text("Estimado: S/. ${o.estimatedPriceCents / 100.0}")
        }
    }
}
