package com.example.fueltrackprot.supplier.presentation

import com.example.fueltrackprot.di.PendingOrder
import com.example.fueltrackprot.di.Tariff

data class PendingState(val items: List<PendingOrder> = emptyList())
data class AssignState(val tankerId: String = "", val operatorId: String = "", val submitting: Boolean = false)
data class TariffsState(val items: List<Tariff> = emptyList(), val zone: String = "", val priceCents: String = "", val freightCents: String = "", val windows: String = "")
