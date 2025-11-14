package com.example.fueltrackprot.client.presentation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocalGasStation
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.fueltrackprot.R
import com.example.fueltrackprot.client.presentation.ClientHomeVM
import com.example.fueltrackprot.common.ui.components.Kpi
import com.example.fueltrackprot.common.ui.components.KpiGrid
import com.example.fueltrackprot.common.ui.components.PrimaryButton
import com.example.fueltrackprot.common.ui.components.StatusBadge
import com.example.fueltrackprot.di.FakeRepos

@Composable
fun ClientHomeScreen(
    repo: FakeRepos,
    onGoToQuote: () -> Unit,
    onGoToOrders: () -> Unit,
    onBackToLogin: () -> Unit,
    onGoToPayment: () -> Unit = {}
) {
    val vm = remember { ClientHomeVM(repo) }
    LaunchedEffect(Unit) { vm.load() }

    val savedCard = repo.getCard()
    val contrastColor = Color(0xFF4E3C3C)
    val recent = remember { repo.getMyOrders().takeLast(3).reversed() }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.home_background),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize().alpha(0.9f)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("¡Hola! ⛽️", style = MaterialTheme.typography.headlineSmall, color = Color.White)
            Text(
                "Gestiona tus pedidos y cotiza combustible en minutos.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.8f)
            )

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
                        Text("¿Necesitas combustible hoy?", style = MaterialTheme.typography.titleMedium)
                        Text(
                            "Cotiza por zona/ventana y recibe precio total (litro + flete).",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Button(
                        onClick = onGoToQuote,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF2E7D32),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Cotizar", fontWeight = FontWeight.Bold)
                    }
                }
            }

            KpiGrid(
                listOf(
                    Kpi("Órdenes activas", vm.state.activeOrders.toString(), "Incluye programadas/en ruta")
                )
            )

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                QuickActionCard(
                    icon = Icons.Outlined.LocalGasStation,
                    title = "Cotizar",
                    subtitle = "Comparar proveedores",
                    onClick = onGoToQuote,
                    modifier = Modifier.weight(1f)
                )
                QuickActionCard(
                    icon = Icons.Outlined.ReceiptLong,
                    title = "Órdenes",
                    subtitle = "Estados y detalles",
                    onClick = onGoToOrders,
                    modifier = Modifier.weight(1f)
                )
            }

            QuickActionCard(
                icon = Icons.Outlined.CreditCard,
                title = "Pago",
                subtitle = if (savedCard?.number?.isNotBlank() == true) "Tarjeta guardada" else "Agrega tu tarjeta",
                onClick = onGoToPayment,
                modifier = Modifier.fillMaxWidth()
            )

            if (savedCard?.number?.isNotBlank() == true) {
                AssistChip(
                    onClick = onGoToPayment,
                    label = { Text("Tarjeta guardada • **** ${savedCard.number.takeLast(4)}") }
                )
            }

            if (recent.isNotEmpty()) {
                Text("Recientes", style = MaterialTheme.typography.titleMedium, color = Color.White)
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    recent.forEach { o ->
                        ElevatedCard(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.elevatedCardColors(containerColor = Color(0xFF4E3C3C)),
                            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 0.dp),
                            onClick = onGoToOrders
                        ) {
                            Column(Modifier.padding(16.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(o.id, style = MaterialTheme.typography.titleSmall, color = Color.White)
                                    StatusBadge(o.status)
                                }
                                Spacer(Modifier.height(4.dp))
                                Text("Proveedor: ${o.supplierName}", style = MaterialTheme.typography.bodyMedium, color = Color.White)
                                Text(
                                    "Ventana: ${o.scheduledWindow ?: "-"}  •  Estimado: S/. ${o.estimatedPriceCents / 100.0}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.7f)
                                )
                            }
                        }
                    }
                }
            } else {
                ElevatedCard {
                    Column(Modifier.padding(16.dp)) {
                        Text("Aún no tienes órdenes", style = MaterialTheme.typography.titleMedium, color = Color.Black)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "Crea tu primera orden cotizando con los distribuidores disponibles.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Black.copy(alpha = 0.7f)
                        )
                        Spacer(Modifier.height(12.dp))
                        PrimaryButton("Cotizar ahora", onClick = onGoToQuote, modifier = Modifier.fillMaxWidth())
                    }
                }
            }
        }
    }
}

@Composable
fun QuickActionCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = Color(0xFF4E3C3C)),
        modifier = modifier
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.7f))
            }
        }
    }
}

