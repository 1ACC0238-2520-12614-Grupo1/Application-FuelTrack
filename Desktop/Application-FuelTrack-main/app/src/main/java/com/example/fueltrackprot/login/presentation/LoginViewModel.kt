package com.example.fueltrackprot.login.presentation

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.fueltrackprot.router.AppRole

class LoginViewModel {
    var state by mutableStateOf(LoginState())
        private set

    fun onEmailChange(v: String) { state = state.copy(email = v) }
    fun onPasswordChange(v: String) { state = state.copy(password = v) }

    fun submit() {
        state = state.copy(loading = true, error = null)
        // Regla simple: si el correo contiene "prov" → Proveedor; si no, Cliente
        val role = if (state.email.contains("prov", ignoreCase = true))
            AppRole.SUPPLIER else AppRole.CLIENT
        state = state.copy(loading = false, resolvedRole = role)
    }

    fun clearRole() { state = state.copy(resolvedRole = null) }
}
