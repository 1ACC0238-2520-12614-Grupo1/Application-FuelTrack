package com.example.fueltrackprot.login.presentation

import com.example.fueltrackprot.router.AppRole

data class LoginState(
    val email: String = "",
    val password: String = "",
    val loading: Boolean = false,
    val error: String? = null,
    val resolvedRole: AppRole? = null
)
