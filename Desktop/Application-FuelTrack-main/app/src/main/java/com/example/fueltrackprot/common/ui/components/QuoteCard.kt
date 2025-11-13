package com.example.fueltrackprot.common.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fueltrackprot.di.SupplierQuote

@Composable
fun QuoteCard(q: SupplierQuote, onSelect: () -> Unit, modifier: Modifier = Modifier) {
    ElevatedCard(modifier) {
        Column(Modifier.padding(16.dp)) {
            Text(q.supplierName, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(6.dp))
            Text("Precio total: S/. ${q.totalPriceCents/100.0}")
            Text("ETA: ${q.etaMinutes} min  •  Ventana: ${q.window}")
            Spacer(Modifier.height(10.dp))
            PrimaryButton("Elegir y crear orden", onClick = onSelect, modifier = Modifier.fillMaxWidth())
        }
    }
}
