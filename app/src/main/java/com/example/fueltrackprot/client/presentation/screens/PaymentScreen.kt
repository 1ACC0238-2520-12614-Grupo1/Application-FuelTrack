package com.example.fueltrackprot.client.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.fueltrackprot.di.CreditCard
import com.example.fueltrackprot.di.FakeRepos
import java.util.Locale

@Composable
fun PaymentScreen(repo: FakeRepos) {
    // estado base
    val saved = remember { repo.getCard() }
    var holder by remember { mutableStateOf(saved?.holder ?: "") }
    var numberRaw by remember { mutableStateOf(saved?.number?.filter(Char::isDigit) ?: "") } // solo dígitos
    var exp by remember { mutableStateOf(saved?.exp ?: "") }
    var cvv by remember { mutableStateOf(saved?.cvv ?: "") }
    var rememberCard by remember { mutableStateOf(true) }
    var feedback by remember { mutableStateOf<String?>(null) } // mensaje local

    // validaciones
    val brand = remember(numberRaw) { detectBrand(numberRaw) }
    val numberError = remember(numberRaw) {
        numberRaw.isNotEmpty() &&
                (numberRaw.length !in brand.minLen..brand.maxLen || !luhnOkIfComplete(numberRaw, brand))
    }
    val expError = remember(exp) { exp.isNotEmpty() && !expValid(exp) }
    val cvvError = remember(cvv, brand) { cvv.isNotEmpty() && !cvvValid(cvv, brand) }
    val canSave = holder.isNotBlank() && !numberError && !expError && !cvvError && numberRaw.isNotEmpty()

    // SIN AppScaffold: el app bar lo pone el ClientShell
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {

        // Mock de tarjeta
        CardMock(
            holder = holder.ifBlank { "NOMBRE APELLIDO" }.uppercase(),
            number = formatCardForDisplay(numberRaw, brand),
            exp = exp.ifBlank { "MM/AA" },
            brand = brand
        )

        OutlinedTextField(
            value = holder,
            onValueChange = { holder = it },
            label = { Text("Titular") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        // Número (value crudo, formato visual con VisualTransformation)
        OutlinedTextField(
            value = numberRaw,
            onValueChange = { input -> numberRaw = input.filter(Char::isDigit).take(brand.maxLen) },
            label = { Text("Tarjeta") },
            placeholder = { Text("#### #### #### ####") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            isError = numberError,
            supportingText = {
                val msg = when {
                    numberRaw.isEmpty() -> "Solo números. Validación Luhn."
                    numberError -> "Número inválido para ${brand.label}"
                    else -> brand.label
                }
                Text(msg)
            },
            visualTransformation = CardNumberVisualTransformation(brand),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = exp,
                onValueChange = { exp = it.filter { ch -> ch.isDigit() || ch == '/' }.take(5) },
                label = { Text("Venc. (MM/AA)") },
                placeholder = { Text("MM/AA") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = expError,
                supportingText = { if (expError) Text("Fecha inválida") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = cvv,
                onValueChange = { cvv = it.filter(Char::isDigit).take(brand.cvvLen) },
                label = { Text("CVV") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = cvvError,
                supportingText = { Text("Longitud: ${brand.cvvLen}") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = rememberCard, onCheckedChange = { rememberCard = it })
            Text("Recordar esta tarjeta para próximos pagos")
        }

        Button(
            onClick = {
                if (rememberCard) repo.saveCard(CreditCard(holder, numberRaw, exp, cvv))
                feedback = "Tarjeta guardada correctamente"
            },
            enabled = canSave,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Guardar tarjeta") }

        if (!saved?.number.isNullOrBlank()) {
            OutlinedButton(
                onClick = {
                    repo.saveCard(CreditCard("", "", "", ""))
                    holder = ""; numberRaw = ""; exp = ""; cvv = ""
                    feedback = "Tarjeta eliminada"
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Eliminar tarjeta guardada") }
        }

        feedback?.let {
            Text(
                it,
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

/* ---------- UI Helpers ---------- */

@Composable
private fun CardMock(holder: String, number: String, exp: String, brand: CardBrand) {
    val gradient = Brush.linearGradient(
        listOf(
            MaterialTheme.colorScheme.primary.copy(alpha = 0.85f),
            MaterialTheme.colorScheme.secondary.copy(alpha = 0.85f)
        )
    )
    Surface(
        shape = RoundedCornerShape(20.dp),
        tonalElevation = 4.dp,
        modifier = Modifier
            .fillMaxWidth()
            .height(170.dp)
    ) {
        Box(
            Modifier
                .background(gradient)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Text(
                brand.label.uppercase(Locale.getDefault()),
                style = MaterialTheme.typography.labelLarge,
                color = Color.White.copy(alpha = 0.9f),
                modifier = Modifier.align(Alignment.TopEnd)
            )
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.align(Alignment.CenterStart)
            ) {
                Text(number, style = MaterialTheme.typography.titleLarge, color = Color.White)
                Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                    Text(holder, style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.9f))
                    Text("Vence $exp", style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.9f))
                }
            }
        }
    }
}

/* ---------- Card domain utils ---------- */

private data class CardBrand(
    val label: String,
    val minLen: Int,
    val maxLen: Int,
    val cvvLen: Int,
    val groupPattern: IntArray
)

private fun detectBrand(digits: String): CardBrand {
    val d = digits
    return when {
        d.startsWith("4") -> CardBrand("Visa", 13, 19, 3, intArrayOf(4,4,4,4,3))
        d.startsWith("34") || d.startsWith("37") -> CardBrand("Amex", 15, 15, 4, intArrayOf(4,6,5))
        d.take(2).toIntOrNull() in 51..55 || d.take(4).toIntOrNull() in 2221..2720 ->
            CardBrand("Mastercard", 16, 16, 3, intArrayOf(4,4,4,4))
        else -> CardBrand("Tarjeta", 12, 19, 3, intArrayOf(4,4,4,4,3))
    }
}

private fun luhnOkIfComplete(digits: String, brand: CardBrand): Boolean {
    if (digits.length < brand.minLen) return false
    return luhnCheck(digits)
}

private fun luhnCheck(number: String): Boolean {
    var sum = 0
    var alt = false
    for (i in number.length - 1 downTo 0) {
        var n = number[i] - '0'
        if (alt) {
            n *= 2
            if (n > 9) n -= 9
        }
        sum += n
        alt = !alt
    }
    return sum % 10 == 0
}

private fun expValid(exp: String): Boolean {
    if (exp.length != 5 || exp[2] != '/') return false
    val mm = exp.substring(0, 2).toIntOrNull() ?: return false
    val aa = exp.substring(3).toIntOrNull() ?: return false
    if (mm !in 1..12) return false
    return aa in 0..99
}

private fun cvvValid(cvv: String, brand: CardBrand): Boolean = cvv.length == brand.cvvLen

private fun formatCardForDisplay(digits: String, brand: CardBrand): String =
    formatByPattern(digits.padEnd(brand.maxLen.coerceAtMost(16), '•'), brand.groupPattern)

private fun formatByPattern(digits: String, pattern: IntArray): String {
    val groups = mutableListOf<String>()
    var idx = 0
    for (g in pattern) {
        if (idx >= digits.length) break
        val end = (idx + g).coerceAtMost(digits.length)
        groups += digits.substring(idx, end)
        idx = end
    }
    if (idx < digits.length) groups += digits.substring(idx)
    return groups.filter { it.isNotEmpty() }.joinToString(" ")
}

/** Agrega espacios visuales, manteniendo `value` crudo. */
private class CardNumberVisualTransformation(
    private val brand: CardBrand
) : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val raw = text.text.filter(Char::isDigit)
        val formatted = formatByPattern(raw, brand.groupPattern)
        val offsetMap = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int {
                var remaining = offset
                var result = 0
                for (g in brand.groupPattern) {
                    if (remaining <= 0) break
                    val take = minOf(g, remaining)
                    result += take
                    remaining -= take
                    if (remaining > 0) result += 1 // espacio
                }
                return result
            }
            override fun transformedToOriginal(offset: Int): Int {
                var remaining = offset
                var result = 0
                for (g in brand.groupPattern) {
                    if (remaining <= 0) break
                    val take = minOf(g, remaining)
                    result += take
                    remaining -= take
                    if (remaining > 0) remaining -= 1 // quitar espacio
                }
                return result
            }
        }
        return TransformedText(AnnotatedString(formatted), offsetMap)
    }
}
