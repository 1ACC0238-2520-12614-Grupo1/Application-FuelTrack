package com.example.fueltrackprot.common.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fueltrackprot.di.PendingOrder

@Composable
fun PendingOrderCard(po: PendingOrder, onAssign: () -> Unit, modifier: Modifier = Modifier) {
    ElevatedCard(modifier) {
        Column(Modifier.padding(16.dp)) {
            Text(po.id, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            Text("${po.clientName} • ${po.volumeLiters} L")
            Text(po.address)
            Text("Ventana ${po.window}")
            Spacer(Modifier.height(10.dp))
            PrimaryButton("Asignar cisterna", onClick = onAssign, modifier = Modifier.fillMaxWidth())
        }
    }
}
