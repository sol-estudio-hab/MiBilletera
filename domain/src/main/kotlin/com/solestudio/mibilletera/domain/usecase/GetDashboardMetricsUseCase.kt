package com.solestudio.mibilletera.domain.usecase

import com.solestudio.mibilletera.domain.model.DateRange
import com.solestudio.mibilletera.domain.model.Money
import com.solestudio.mibilletera.domain.port.ExpenseRepository
import kotlinx.coroutines.flow.Flow

/**
 * Computes dashboard indicators (totals, averages, top categories, budget
 * execution, etc.) for a given [DateRange]. TODO(fase-4): implement the
 * aggregation logic and full [DashboardMetrics] fields.
 */
class GetDashboardMetricsUseCase(
    private val expenseRepository: ExpenseRepository,
) {
    operator fun invoke(range: DateRange): Flow<DashboardMetrics> {
        TODO("fase-4: implement KPI aggregation over ExpenseRepository")
    }
}

/** TODO(fase-4): expand with averages, top categories, comparisons, trends. */
data class DashboardMetrics(
    val totalSpent: Money,
    val recordCount: Int,
)
