package com.example.fueltrackprot.client.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.LocalGasStation
import androidx.compose.material.icons.outlined.Logout
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.fueltrackprot.di.FakeRepos

@Composable
fun ProfileScreen(
    repo: FakeRepos,
    onLogout: () -> Unit,
    onGoToPayment: () -> Unit = {}
) {
    var notifEnabled by remember { mutableStateOf(true) }
    var defaultZone by remember { mutableStateOf("Lima") }
    var volumePref by remember { mutableStateOf(5000f) }

    // OJO: esta pantalla NO usa AppScaffold porque el app bar lo dibuja ClientShell
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        // Header centrado
        Surface(
            tonalElevation = 2.dp,
            shape = MaterialTheme.shapes.large
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                MaterialTheme.colorScheme.primary.copy(alpha = .15f),
                                MaterialTheme.colorScheme.surface
                            )
                        )
                    )
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    Icons.Outlined.AccountCircle, null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                )
                Text("Bryan Espejo", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text("cliente@demo.com", color = MaterialTheme.colorScheme.onSurfaceVariant)

                OutlinedButton(
                    onClick = onGoToPayment,
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    Icon(Icons.Outlined.CreditCard, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Método de pago")
                }
            }
        }

        // Empresa
        ElevatedCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Empresa", style = MaterialTheme.typography.titleSmall)
                Text("FuelTrack Demo S.A.C.")
                Text("RUC: 20123456789", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }

        // Preferencias
        ElevatedCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(8.dp)) {
                ListItem(
                    headlineContent = { Text("Notificaciones") },
                    supportingContent = { Text(if (notifEnabled) "Activadas" else "Desactivadas") },
                    leadingContent = { Icon(Icons.Outlined.NotificationsActive, null) },
                    trailingContent = { Switch(checked = notifEnabled, onCheckedChange = { notifEnabled = it }) }
                )
                Divider()
                ListItem(
                    headlineContent = { Text("Zona predeterminada") },
                    supportingContent = { Text(defaultZone) },
                    leadingContent = { Icon(Icons.Outlined.Place, null) },
                    trailingContent = {
                        OutlinedButton(onClick = {
                            defaultZone = if (defaultZone == "Lima") "Callao" else "Lima"
                        }) { Text("Cambiar") }
                    }
                )
                Divider()
                ListItem(
                    headlineContent = { Text("Volumen favorito (L)") },
                    supportingContent = { Text(volumePref.toInt().toString()) },
                    leadingContent = { Icon(Icons.Outlined.LocalGasStation, null) }
                )
                Slider(
                    value = volumePref,
                    onValueChange = { volumePref = it.coerceIn(1000f, 20000f) },
                    valueRange = 1000f..20000f,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                )
            }
        }

        // Ayuda
        ElevatedCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(8.dp)) {
                ListItem(
                    headlineContent = { Text("Centro de ayuda") },
                    supportingContent = { Text("Preguntas frecuentes y contacto") },
                    leadingContent = { Icon(Icons.Outlined.HelpOutline, null) }
                )
                Divider()
                ListItem(
                    headlineContent = { Text("Versión") },
                    supportingContent = { Text("FuelTrack 0.1.0 (demo)") }
                )
            }
        }

        Spacer(Modifier.weight(1f))
        OutlinedButton(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Outlined.Logout, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Cerrar sesión")
        }
    }
}
