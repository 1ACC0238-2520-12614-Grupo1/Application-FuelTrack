package com.example.fueltrackprot.common.ui.components

import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.fueltrackprot.di.OrderStatus

@Composable
fun StatusBadge(status: OrderStatus) {
    val color = when (status) {
        OrderStatus.SCHEDULED -> MaterialTheme.colorScheme.primary
        OrderStatus.ASSIGNED  -> MaterialTheme.colorScheme.secondary
        OrderStatus.EN_ROUTE  -> MaterialTheme.colorScheme.tertiary
        OrderStatus.ON_SITE   -> MaterialTheme.colorScheme.secondary
        OrderStatus.DELIVERED -> MaterialTheme.colorScheme.primary
        OrderStatus.RECONCILED-> MaterialTheme.colorScheme.primary
        OrderStatus.DRAFT     -> MaterialTheme.colorScheme.outline
        OrderStatus.CANCELLED -> MaterialTheme.colorScheme.error
    }
    AssistChip(
        onClick = {},
        label = { Text(status.name.replace('_',' ')) },
        colors = AssistChipDefaults.assistChipColors(
            labelColor = color,
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    )
}
