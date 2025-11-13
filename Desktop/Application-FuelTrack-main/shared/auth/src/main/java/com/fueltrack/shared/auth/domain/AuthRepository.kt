package com.fueltrack.shared.auth.domain
enum class AppRole { CLIENT, SUPPLIER }
data class UserSession(val token:String, val role:AppRole)
interface AuthRepository { suspend fun login(email:String, password:String): UserSession }
