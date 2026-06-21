package com.example.controledepedidos.ui.components

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation

@Composable
fun PhoneTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = { newValue ->
            // Remove tudo que não é número
            val filtered = newValue.filter { it.isDigit() }
            // Limite a 11 dígitos para formato brasileiro
            if (filtered.length <= 11) {
                onValueChange(filtered)
            }
        },
        label = { Text(label) },
        modifier = modifier,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
        visualTransformation = PhoneVisualTransformation()
    )
}

class PhoneVisualTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val trimmed = text.text
        val formattedPhone = when (trimmed.length) {
            0, 1, 2 -> trimmed
            in 3..6 -> "(${trimmed.substring(0, 2)}) ${trimmed.substring(2)}"
            else -> "(${trimmed.substring(0, 2)}) ${trimmed.substring(2, 7)}-${trimmed.substring(7)}"
        }

        val phoneOffsetMapping = object : OffsetMapping {
            // Map original cursor position to transformed position
            private fun o2t(o: Int): Int {
                return when {
                    o <= 2 -> o
                    o <= 7 -> o + 4
                    else -> o + 5
                }
            }

            override fun originalToTransformed(offset: Int): Int {
                val transformed = o2t(offset)
                return transformed.coerceAtLeast(0).coerceAtMost(formattedPhone.length)
            }

            override fun transformedToOriginal(offset: Int): Int {
                // Reverse map by searching the smallest original index whose transformed index >= offset
                val origLen = trimmed.length
                for (i in 0..origLen) {
                    if (o2t(i) >= offset) return i.coerceAtLeast(0)
                }
                return origLen
            }
        }

        return TransformedText(AnnotatedString(formattedPhone), phoneOffsetMapping)
    }
}

@Composable
fun PriceTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = { newValue ->
            // Aceita apenas números e pontos (para casas decimais)
            val filtered = newValue.filter { it.isDigit() || it == '.' }
            // Evita múltiplos pontos
            val finalValue = if (filtered.count { it == '.' } <= 1) filtered else {
                val parts = filtered.split(".")
                if (parts.size > 2) {
                    parts[0] + "." + parts[1]
                } else {
                    filtered
                }
            }
            onValueChange(finalValue)
        },
        label = { Text(label) },
        modifier = modifier,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        prefix = { Text("R$ ") }
    )
}

@Composable
fun EmailTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = modifier,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
    )
}

@Composable
fun NumberTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    maxLength: Int = Int.MAX_VALUE
) {
    OutlinedTextField(
        value = value,
        onValueChange = { newValue ->
            val filtered = newValue.filter { it.isDigit() }
            if (filtered.length <= maxLength) {
                onValueChange(filtered)
            }
        },
        label = { Text(label) },
        modifier = modifier,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
    )
}

fun isValidEmail(email: String): Boolean {
    return email.isNotEmpty() && android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
}

fun isValidPhone(phone: String): Boolean {
    return phone.filter { it.isDigit() }.length >= 10
}

fun isValidPrice(price: String): Boolean {
    return try {
        price.toDouble() >= 0
    } catch (e: Exception) {
        false
    }
}

