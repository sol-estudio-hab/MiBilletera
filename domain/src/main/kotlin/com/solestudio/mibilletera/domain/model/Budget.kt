package com.solestudio.mibilletera.domain.model

import java.time.YearMonth

/**
 * Monthly spending limit for a category. [BudgetAlertThreshold] mirrors the
 * spec's notification thresholds (70/80/90/100/110%).
 */
data class Budget(
    val id: String,
    val categoryId: String,
    val month: YearMonth,
    val limit: Money,
)

enum class BudgetAlertThreshold(val percentage: Int) {
    SEVENTY(70),
    EIGHTY(80),
    NINETY(90),
    ONE_HUNDRED(100),
    ONE_HUNDRED_TEN(110),
}
