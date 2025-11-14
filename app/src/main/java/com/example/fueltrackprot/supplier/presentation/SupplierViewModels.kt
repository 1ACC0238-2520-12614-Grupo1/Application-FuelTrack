package com.example.fueltrackprot.supplier.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.fueltrackprot.di.FakeRepos
import com.example.fueltrackprot.di.Tariff
import java.util.UUID

class PendingVM(private val repo: FakeRepos = FakeRepos) {
    var state by mutableStateOf(PendingState())
        private set
    fun load() { state = PendingState(items = repo.listPending()) }
}

class AssignVM(private val repo: FakeRepos = FakeRepos) {
    var state by mutableStateOf(AssignState())
        private set
    fun onTanker(v: String) { state = state.copy(tankerId = v) }
    fun onOperator(v: String) { state = state.copy(operatorId = v) }
    fun submit(orderId: String?, onDone: () -> Unit) {
        if (orderId == null) return
        state = state.copy(submitting = true)
        repo.assign(orderId, state.tankerId, state.operatorId)
        state = state.copy(submitting = false)
        onDone()
    }
}

class TariffsVM(private val repo: FakeRepos = FakeRepos) {
    var state by mutableStateOf(TariffsState())
        private set
    fun load() { state = state.copy(items = repo.listTariffs()) }
    fun onZone(v: String) { state = state.copy(zone = v) }
    fun onPrice(v: String) { state = state.copy(priceCents = v) }
    fun onFreight(v: String) { state = state.copy(freightCents = v) }
    fun onWindows(v: String) { state = state.copy(windows = v) }
    fun save() {
        val t = Tariff(
            id = UUID.randomUUID().toString(),
            zone = state.zone,
            priceCents = state.priceCents.toLongOrNull() ?: 0L,
            freightCents = state.freightCents.toLongOrNull() ?: 0L,
            windows = state.windows.split(",").map { it.trim() }.filter { it.isNotEmpty() }
        )
        repo.upsertTariff(t)
        state = TariffsState(items = repo.listTariffs())
    }
    fun delete(id: String) {
        repo.deleteTariffById(id)
        state = state.copy(items = repo.listTariffs())
    }

}
