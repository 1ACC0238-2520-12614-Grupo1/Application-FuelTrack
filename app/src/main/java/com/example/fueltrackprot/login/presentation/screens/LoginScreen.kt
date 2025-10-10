package com.example.fueltrackprot.login.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.LocalGasStation
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Divider
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.fueltrackprot.common.ui.components.PrimaryButton
import com.example.fueltrackprot.di.FakeRepos
import com.example.fueltrackprot.login.presentation.LoginViewModel
import com.example.fueltrackprot.router.AppRole

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LoginScreen(
    onLoggedAsClient: () -> Unit,
    onLoggedAsSupplier: () -> Unit
) {
    val vm = remember { LoginViewModel() }
    val s = vm.state
    var showPassword by remember { mutableStateOf(false) }
    var rememberMe by remember { mutableStateOf(true) }

    // Redirección según rol
    LaunchedEffect(s.resolvedRole) {
        when (s.resolvedRole) {
            AppRole.CLIENT   -> { FakeRepos.currentRole = AppRole.CLIENT; onLoggedAsClient() }
            AppRole.SUPPLIER -> { FakeRepos.currentRole = AppRole.SUPPLIER; onLoggedAsSupplier() }
            null -> {}
        }
    }

    // Fondo con gradiente verde
    val gradient = Brush.verticalGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
            MaterialTheme.colorScheme.background
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .imePadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.size(24.dp))

            // Branding
            Surface(
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                shape = CircleShape
            ) {
                Icon(
                    Icons.Outlined.LocalGasStation,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(56.dp).padding(10.dp)
                )
            }
            Spacer(Modifier.size(12.dp))
            Text("Bienvenido a FuelTrack", style = MaterialTheme.typography.headlineSmall)
            Text(
                "Gestiona combustible como un pro",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(Modifier.size(20.dp))

            // Card del formulario
            ElevatedCard(
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .fillMaxWidth()
            ) {
                Column(Modifier.padding(20.dp)) {

                    OutlinedTextField(
                        value = s.email,
                        onValueChange = vm::onEmailChange,
                        label = { Text("Correo") },
                        leadingIcon = { Icon(Icons.Outlined.Email, null) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.size(12.dp))

                    OutlinedTextField(
                        value = s.password,
                        onValueChange = vm::onPasswordChange,
                        label = { Text("Contraseña") },
                        leadingIcon = { Icon(Icons.Outlined.Lock, null) },
                        trailingIcon = {
                            IconButton(onClick = { showPassword = !showPassword }) {
                                Icon(
                                    imageVector = if (showPassword) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                                    contentDescription = if (showPassword) "Ocultar" else "Mostrar"
                                )
                            }
                        },
                        singleLine = true,
                        visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.size(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = rememberMe, onCheckedChange = { rememberMe = it })
                            Text("Recuérdame", style = MaterialTheme.typography.bodyMedium)
                        }
                        TextButton(onClick = { /* TODO: recuperar contraseña */ }) { Text("¿Olvidaste tu contraseña?") }
                    }

                    Spacer(Modifier.size(4.dp))

                    PrimaryButton(
                        text = if (s.loading) "Validando…" else "Entrar",
                        onClick = vm::submit,
                        enabled = !s.loading && s.email.isNotBlank() && s.password.isNotBlank(),
                        modifier = Modifier.fillMaxWidth()
                    )

                    s.error?.let {
                        Spacer(Modifier.size(8.dp))
                        Text(it, color = MaterialTheme.colorScheme.error)
                    }

                    Spacer(Modifier.size(12.dp))
                    Divider()
                    Spacer(Modifier.size(12.dp))

                    // Datos demo con chips: autocompletan email/clave
                    Text("Accesos demo", style = MaterialTheme.typography.labelLarge)
                    Spacer(Modifier.size(8.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        SuggestionChip(
                            onClick = {
                                vm.onEmailChange("cliente@demo.com"); vm.onPasswordChange("123456")
                            },
                            label = { Text("Cliente demo") }
                        )
                        SuggestionChip(
                            onClick = {
                                vm.onEmailChange("prov@demo.com"); vm.onPasswordChange("123456")
                            },
                            label = { Text("Proveedor demo") }
                        )
                        SuggestionChip(
                            onClick = {
                                vm.onEmailChange("bryan@empresa.com"); vm.onPasswordChange("123456")
                            },
                            label = { Text("Tu correo corporativo") }
                        )
                    }

                    Spacer(Modifier.size(4.dp))
                    Text(
                        "Tip: cualquier correo que contenga “prov” entra como Proveedor.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(Modifier.size(16.dp))

            // Footer legal / marca
            Text(
                "© FuelTrack – Transparencia, trazabilidad y control",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 12.dp, start = 16.dp, end = 16.dp)
            )
        }
    }
}
