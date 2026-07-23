package com.solestudio.mibilletera.data.mapper

import com.solestudio.mibilletera.data.db.entity.ExpenseEntity
import com.solestudio.mibilletera.domain.model.Expense
import com.solestudio.mibilletera.domain.model.Money
import com.solestudio.mibilletera.domain.model.SyncStatus
import java.time.Instant
import java.time.LocalDate

fun ExpenseEntity.toDomain(): Expense = Expense(
    id = id,
    amount = Money(amount),
    subcategoryId = subcategoryId,
    categoryId = categoryId,
    date = LocalDate.ofEpochDay(date),
    note = note,
    createdAt = Instant.ofEpochMilli(createdAt),
    updatedAt = Instant.ofEpochMilli(updatedAt),
    syncStatus = SyncStatus.valueOf(syncStatus),
)

fun Expense.toEntity(): ExpenseEntity = ExpenseEntity(
    id = id,
    amount = amount.amount,
    subcategoryId = subcategoryId,
    categoryId = categoryId,
    date = date.toEpochDay(),
    note = note,
    createdAt = createdAt.toEpochMilli(),
    updatedAt = updatedAt.toEpochMilli(),
    syncStatus = syncStatus.name,
)
