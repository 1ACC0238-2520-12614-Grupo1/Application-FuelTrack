// app/src/main/java/com/example/fueltrackprot/di/RepositoriesModule.kt
package com.example.fueltrackprot.di

import android.content.Context
import android.content.SharedPreferences
import com.example.fueltrackprot.router.AppRole
import java.util.UUID
import kotlin.random.Random

data class SupplierQuote(
    val supplierId: String,
    val supplierName: String,
    val totalPriceCents: Long,
    val etaMinutes: Int,
    val window: String
)
enum class OrderStatus { DRAFT, SCHEDULED, ASSIGNED, EN_ROUTE, ON_SITE, DELIVERED, RECONCILED, CANCELLED }
data class OrderSummary(
    val id: String,
    val supplierName: String,
    val scheduledWindow: String?,
    val status: OrderStatus,
    val estimatedPriceCents: Long
)
data class PendingOrder(
    val id: String,
    val clientName: String,
    val volumeLiters: Int,
    val address: String,
    val window: String
)
data class Tariff(
    val id: String,
    val zone: String,
    val priceCents: Long,
    val freightCents: Long,
    val windows: List<String>
)
data class CreditCard(val holder:String, val number:String, val exp:String, val cvv:String)

object FakeRepos {
    // ===== Persistencia (SharedPreferences) =====
    private const val PREF = "fueltrack_data"
    private const val K_ORDERS  = "orders"
    private const val K_PENDING = "pending"
    private const val K_TARIFFS = "tariffs"
    private const val K_CARD    = "card"

    private var prefs: SharedPreferences? = null
    fun init(context: Context) {
        if (prefs == null) {
            prefs = context.applicationContext.getSharedPreferences(PREF, Context.MODE_PRIVATE)
            loadAll()
        }
    }

    // ===== Estado en memoria =====
    var currentRole: AppRole? = null

    // Cliente
    private val orders  = mutableListOf<OrderSummary>()
    private var card: CreditCard? = null

    // Proveedor
    private val pending = mutableListOf<PendingOrder>()
    private val tariffs = mutableListOf<Tariff>()

    // ===== CLIENTE =====

    fun getQuotes(volumeLiters: Int, window: String): List<SupplierQuote> =
        listOf("Primax","Repsol","Petroperú").map { name ->
            val price = (volumeLiters * (400 + Random.nextInt(10, 30))).toLong() + 150_00L
            SupplierQuote(UUID.randomUUID().toString(), name, price, 40 + Random.nextInt(0, 30), window)
        }.sortedBy { it.totalPriceCents }

    /**
     * Crea la orden del cliente y la publica como "pendiente" para proveedor.
     * Mantengo la firma original para no romper pantallas.
     */
    fun createOrderFromQuote(q: SupplierQuote): String {
        val id = "FT-" + UUID.randomUUID().toString().take(8)
        orders += OrderSummary(id, q.supplierName, q.window, OrderStatus.SCHEDULED, q.totalPriceCents)

        // aparece en pendientes del proveedor (datos demo)
        pending += PendingOrder(
            id = id,
            clientName = "Cliente Demo",
            volumeLiters = 5000,
            address = "Dirección demo",
            window = q.window
        )
        persistAll()
        return id
    }

    fun getMyOrders(): List<OrderSummary> = orders.toList()

    fun getCard(): CreditCard? = card
    fun saveCard(c: CreditCard) {
        card = c
        persistCard()
    }

    // ===== PROVEEDOR =====

    fun listPending(): List<PendingOrder> = pending.toList()

    /** Asignar: quita de pendientes y marca ASSIGNED en la orden del cliente. */
    fun assign(orderId: String, tankerId: String, operatorId: String): Boolean {
        val removed = pending.removeAll { it.id == orderId }
        val idx = orders.indexOfFirst { it.id == orderId }
        if (idx >= 0) orders[idx] = orders[idx].copy(status = OrderStatus.ASSIGNED)
        if (removed || idx >= 0) { persistAll(); return true }
        return false
    }

    /** Cambiar estado y reflejar en cliente. */
    fun updateStatus(orderId: String, status: OrderStatus) {
        val idx = orders.indexOfFirst { it.id == orderId }
        if (idx >= 0) {
            orders[idx] = orders[idx].copy(status = status)
            if (status == OrderStatus.RECONCILED || status == OrderStatus.CANCELLED) {
                pending.removeAll { it.id == orderId }
            }
            persistAll()
        }
    }

    fun listTariffs(): List<Tariff> = tariffs.toList()

    fun upsertTariff(t: Tariff) {
        val idx = tariffs.indexOfFirst { it.id == t.id }
        if (idx >= 0) tariffs[idx] = t else tariffs += t
        persistTariffs()
    }

    fun deleteTariffById(id: String) {
        val idx = tariffs.indexOfFirst { it.id == id }
        if (idx >= 0) {
            tariffs.removeAt(idx)
            persistTariffs()
        }
    }

    // ===== Carga inicial por defecto (si no hay nada persistido) =====
    private fun ensureSeedIfEmpty() {
        if (pending.isEmpty()) {
            pending += PendingOrder("FT-0001","Constructora A",5000,"Obra A - Lima","8-12")
            pending += PendingOrder("FT-0002","Logística B",4000,"Depósito Callao","12-16")
        }
        if (tariffs.isEmpty()) {
            tariffs += Tariff(UUID.randomUUID().toString(),"Lima Norte",420_00,180_00,listOf("8-12","12-16"))
            tariffs += Tariff(UUID.randomUUID().toString(),"Callao",415_00,200_00,listOf("8-12","16-20"))
        }
    }

    // ===== Persistencia =====
    private fun loadAll() {
        prefs?.let { p ->
            // orders
            orders.clear()
            p.getString(K_ORDERS, "")?.takeIf { it.isNotBlank() }?.split("||")?.forEach { row ->
                val f = row.split("|")
                if (f.size >= 5) {
                    orders += OrderSummary(
                        id = f[0],
                        supplierName = f[1],
                        scheduledWindow = f[2].ifBlank { null },
                        status = runCatching { OrderStatus.valueOf(f[3]) }.getOrElse { OrderStatus.DRAFT },
                        estimatedPriceCents = f[4].toLongOrNull() ?: 0L
                    )
                }
            }
            // pending
            pending.clear()
            p.getString(K_PENDING, "")?.takeIf { it.isNotBlank() }?.split("||")?.forEach { row ->
                val f = row.split("|")
                if (f.size >= 5) {
                    pending += PendingOrder(
                        id = f[0],
                        clientName = f[1],
                        volumeLiters = f[2].toIntOrNull() ?: 0,
                        address = f[3],
                        window = f[4]
                    )
                }
            }
            // tariffs
            tariffs.clear()
            p.getString(K_TARIFFS, "")?.takeIf { it.isNotBlank() }?.split("||")?.forEach { row ->
                val f = row.split("|")
                if (f.size >= 5) {
                    tariffs += Tariff(
                        id = f[0],
                        zone = f[1],
                        priceCents = f[2].toLongOrNull() ?: 0L,
                        freightCents = f[3].toLongOrNull() ?: 0L,
                        windows = f[4].split(",").map { it.trim() }.filter { it.isNotEmpty() }
                    )
                }
            }
            // card
            p.getString(K_CARD, "")?.takeIf { it.isNotBlank() }?.split("|")?.let { f ->
                if (f.size >= 4) card = CreditCard(f[0], f[1], f[2], f[3])
            }
            ensureSeedIfEmpty()
        }
    }

    private fun persistAll() {
        persistOrders(); persistPending(); persistTariffs(); persistCard()
    }
    private fun persistOrders() {
        val s = orders.joinToString("||") {
            listOf(
                it.id,
                it.supplierName,
                (it.scheduledWindow ?: ""),
                it.status.name,
                it.estimatedPriceCents.toString()
            ).joinToString("|")
        }
        prefs?.edit()?.putString(K_ORDERS, s)?.apply()
    }
    private fun persistPending() {
        val s = pending.joinToString("||") {
            listOf(it.id, it.clientName, it.volumeLiters.toString(), it.address, it.window).joinToString("|")
        }
        prefs?.edit()?.putString(K_PENDING, s)?.apply()
    }
    private fun persistTariffs() {
        val s = tariffs.joinToString("||") {
            listOf(
                it.id, it.zone,
                it.priceCents.toString(),
                it.freightCents.toString(),
                it.windows.joinToString(",")
            ).joinToString("|")
        }
        prefs?.edit()?.putString(K_TARIFFS, s)?.apply()
    }
    private fun persistCard() {
        val s = card?.let { listOf(it.holder, it.number, it.exp, it.cvv).joinToString("|") } ?: ""
        prefs?.edit()?.putString(K_CARD, s)?.apply()
    }
}
