package com.example.fueltrackprot.client.presentation

import com.example.fueltrackprot.di.OrderSummary
import com.example.fueltrackprot.di.SupplierQuote

data class ClientHomeState(
    val activeOrders: Int = 0
)

data class QuoteState(
    val volumeLiters: Int = 5000,
    val window: String = "8-12",
    val loading: Boolean = false,
    val quotes: List<SupplierQuote> = emptyList()
)

data class OrdersState(
    val items: List<OrderSummary> = emptyList()
)
