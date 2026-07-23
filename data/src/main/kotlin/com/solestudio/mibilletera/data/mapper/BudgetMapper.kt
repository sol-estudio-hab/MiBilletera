package com.solestudio.mibilletera.data.mapper

import com.solestudio.mibilletera.data.db.entity.BudgetEntity
import com.solestudio.mibilletera.domain.model.Budget
import com.solestudio.mibilletera.domain.model.Money
import java.time.YearMonth

fun BudgetEntity.toDomain(): Budget = Budget(
    id = id,
    categoryId = categoryId,
    month = YearMonth.parse(month),
    limit = Money(limitAmount),
)

fun Budget.toEntity(): BudgetEntity = BudgetEntity(
    id = id,
    categoryId = categoryId,
    month = month.toString(),
    limitAmount = limit.amount,
)
