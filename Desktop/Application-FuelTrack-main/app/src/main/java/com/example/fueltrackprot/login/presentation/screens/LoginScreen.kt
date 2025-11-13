package com.example.fueltrackprot.login.presentation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.LocalGasStation
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.fueltrackprot.R
import com.example.fueltrackprot.di.FakeRepos
import com.example.fueltrackprot.login.presentation.LoginViewModel
import com.example.fueltrackprot.router.AppRole
import androidx.compose.ui.draw.alpha
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset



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
            AppRole.CLIENT -> {
                FakeRepos.currentRole = AppRole.CLIENT
                onLoggedAsClient()
            }
            AppRole.SUPPLIER -> {
                FakeRepos.currentRole = AppRole.SUPPLIER
                onLoggedAsSupplier()
            }
            null -> {}
        }
    }

    val gradient = Brush.verticalGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
            MaterialTheme.colorScheme.background
        )
    )

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.login_background),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize().alpha(0.9f)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Branding arriba
            Icon(
                Icons.Outlined.LocalGasStation,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(56.dp)
            )
            Text(
                "FuelTrack",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Divider(
                color = Color.White,
                thickness = 1.dp,
                modifier = Modifier
                    .width(120.dp)
                    .padding(vertical = 16.dp)
            )

            // Campo Correo
            OutlinedTextField(
                value = s.email,
                onValueChange = vm::onEmailChange,
                label = {
                    Text(
                        "Correo",
                        style = TextStyle(color = Color.White, fontWeight = FontWeight.Bold)
                    )
                },
                leadingIcon = {
                    Icon(Icons.Outlined.Email, contentDescription = null, tint = Color.White)
                },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Transparent)
                    .drawBehind {
                        drawLine(
                            color = Color.White,
                            start = Offset(0f, size.height),
                            end = Offset(size.width, size.height),
                            strokeWidth = 2.dp.toPx()
                        )
                    },
                textStyle = TextStyle(color = Color.White),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    errorContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent,
                    errorIndicatorColor = Color.Transparent
                )
            )

            Spacer(Modifier.height(16.dp))

            // Campo Contraseña
            OutlinedTextField(
                value = s.password,
                onValueChange = vm::onPasswordChange,
                label = {
                    Text(
                        "Contraseña",
                        style = TextStyle(color = Color.White, fontWeight = FontWeight.Bold)
                    )
                },
                leadingIcon = {
                    Icon(Icons.Outlined.Lock, contentDescription = null, tint = Color.White)
                },
                trailingIcon = {
                    IconButton(onClick = { showPassword = !showPassword }) {
                        Icon(
                            imageVector = if (showPassword) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                            contentDescription = null,
                            tint = Color.White
                        )
                    }
                },
                singleLine = true,
                visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Transparent)
                    .drawBehind {
                        drawLine(
                            color = Color.White,
                            start = Offset(0f, size.height),
                            end = Offset(size.width, size.height),
                            strokeWidth = 2.dp.toPx()
                        )
                    },
                textStyle = TextStyle(color = Color.White),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    errorContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent,
                    errorIndicatorColor = Color.Transparent
                )
            )

            Spacer(Modifier.height(24.dp))

            // Botón Entrar con redirección
            Button(
                onClick = vm::submit,
                enabled = !s.loading && s.email.isNotBlank() && s.password.isNotBlank(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2E7D32),
                    contentColor = Color.White
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (s.loading) "Validando…" else "Entrar")
            }

            Spacer(Modifier.height(16.dp))

            // Recuerdame y Olvidaste tu contraseña
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = rememberMe, onCheckedChange = { rememberMe = it })
                    Text("Recuérdame", color = Color.White)
                }

                TextButton(onClick = { /* acción de recuperación */ }) {
                    Text("¿Olvidaste tu contraseña?", color = Color.White)
                }
            }
        }
    }
}
