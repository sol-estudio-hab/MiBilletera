package com.solestudio.mibilletera.domain.model

import java.time.Instant
import java.time.LocalDate

/**
 * A single recorded expense, normally produced by parsing a voice utterance
 * such as "veinte mil mercado" or "cincuenta mil gasolina ayer".
 */
data class Expense(
    val id: String,
    val amount: Money,
    val subcategoryId: String,
    val categoryId: String,
    val date: LocalDate,
    val note: String? = null,
    val createdAt: Instant,
    val updatedAt: Instant,
    val syncStatus: SyncStatus = SyncStatus.PENDING,
)

enum class SyncStatus { PENDING, SYNCED, FAILED }
