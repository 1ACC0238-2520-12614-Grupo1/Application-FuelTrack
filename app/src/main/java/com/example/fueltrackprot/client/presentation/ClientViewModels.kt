package com.example.fueltrackprot.client.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.fueltrackprot.di.FakeRepos
import com.example.fueltrackprot.di.OrderStatus

class ClientHomeVM(private val repo: FakeRepos = FakeRepos) {
    var state by mutableStateOf(ClientHomeState())
        private set

    fun load() {
        val count = repo.getMyOrders().count { it.status != OrderStatus.RECONCILED && it.status != OrderStatus.CANCELLED }
        state = state.copy(activeOrders = count)
    }
}

class QuoteVM(private val repo: FakeRepos = FakeRepos) {
    var state by mutableStateOf(QuoteState())
        private set

    fun changeVolume(v: Int) { state = state.copy(volumeLiters = v) }
    fun changeWindow(w: String) { state = state.copy(window = w) }

    fun requestQuotes() {
        state = state.copy(loading = true)
        val items = repo.getQuotes(state.volumeLiters, state.window)
        state = state.copy(loading = false, quotes = items)
    }

    fun selectQuoteCreateOrder(index: Int): String? {
        val q = state.quotes.getOrNull(index) ?: return null
        return repo.createOrderFromQuote(q)
    }
}

class OrdersVM(private val repo: FakeRepos = FakeRepos) {
    var state by mutableStateOf(OrdersState())
        private set

    fun load() {
        state = OrdersState(items = repo.getMyOrders())
    }
}
