package com.example.fueltrackprot.router

enum class AppRole { CLIENT, SUPPLIER }

data class Session(val token: String, val role: AppRole)
