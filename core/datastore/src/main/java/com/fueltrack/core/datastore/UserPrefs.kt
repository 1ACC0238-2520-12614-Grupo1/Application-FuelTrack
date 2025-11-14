package com.fueltrack.core.datastore
import kotlinx.coroutines.flow.Flow
enum class StoredRole { CLIENT, SUPPLIER }
interface UserPrefs {
  val roleFlow: Flow<StoredRole?>
  val tokenFlow: Flow<String?>
  suspend fun setSession(token:String, role: StoredRole)
  suspend fun clear()
}
