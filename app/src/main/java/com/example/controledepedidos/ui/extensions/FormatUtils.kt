package com.example.controledepedidos.ui.extensions

import java.text.SimpleDateFormat
import java.util.*

object DateFormatUtils {
    private val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale("pt", "BR"))
    private val timeFormat = SimpleDateFormat("HH:mm", Locale("pt", "BR"))
    private val dateTimeFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale("pt", "BR"))

    fun formatDate(date: Date = Date()): String = dateFormat.format(date)
    fun formatTime(date: Date = Date()): String = timeFormat.format(date)
    fun formatDateTime(date: Date = Date()): String = dateTimeFormat.format(date)

    fun parseDate(dateString: String): Date? = try {
        dateFormat.parse(dateString)
    } catch (e: Exception) {
        null
    }

    fun getCurrentDate(): String = formatDate()
    fun getCurrentTime(): String = formatTime()
}

object CurrencyFormatUtils {
    fun formatCurrency(value: Double): String {
        return String.format(Locale("pt", "BR"), "R$ %.2f", value)
    }

    fun parseCurrency(value: String): Double {
        return value.replace("R$", "").replace(",", ".").trim().toDoubleOrNull() ?: 0.0
    }
}

object StringUtils {
    fun sanitizePhone(phone: String): String = phone.filter { it.isDigit() }

    fun formatPhone(phone: String): String {
        val sanitized = sanitizePhone(phone)
        return when {
            sanitized.length == 11 -> "(${sanitized.substring(0, 2)}) ${sanitized.substring(2, 7)}-${sanitized.substring(7)}"
            sanitized.length == 10 -> "(${sanitized.substring(0, 2)}) ${sanitized.substring(2, 6)}-${sanitized.substring(6)}"
            else -> sanitized
        }
    }

    fun isNotEmpty(vararg strings: String): Boolean = strings.all { it.isNotBlank() }
}

