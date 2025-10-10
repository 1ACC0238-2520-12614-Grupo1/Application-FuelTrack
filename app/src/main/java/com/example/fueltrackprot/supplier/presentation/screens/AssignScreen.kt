package com.example.fueltrackprot.supplier.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fueltrackprot.common.ui.components.PrimaryButton
import com.example.fueltrackprot.supplier.presentation.AssignVM

@Composable
fun AssignScreen(
    repo: com.example.fueltrackprot.di.FakeRepos,
    orderId: String?,
    onAssigned: () -> Unit
) {
    val vm = remember { AssignVM(repo) }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(vm.state.tankerId, vm::onTanker, label = { Text("ID Cisterna") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(vm.state.operatorId, vm::onOperator, label = { Text("ID Operador") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))
        PrimaryButton(
            text = if (vm.state.submitting) "Asignando…" else "Asignar",
            onClick = { vm.submit(orderId, onAssigned) },
            enabled = !vm.state.submitting,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
