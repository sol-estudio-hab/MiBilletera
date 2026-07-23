package com.solestudio.mibilletera.domain.usecase

import com.solestudio.mibilletera.domain.model.BudgetAlertThreshold
import com.solestudio.mibilletera.domain.port.BudgetRepository
import com.solestudio.mibilletera.domain.port.ExpenseRepository
import com.solestudio.mibilletera.domain.port.NotificationPort
import java.time.YearMonth

/**
 * Compares spending against the category's monthly [com.solestudio.mibilletera.domain.model.Budget]
 * and triggers a [NotificationPort] alert when a threshold
 * (70/80/90/100/110%) is crossed. TODO(fase-5): implement threshold
 * detection and de-duplication of repeated alerts.
 */
class CheckBudgetUseCase(
    private val budgetRepository: BudgetRepository,
    private val expenseRepository: ExpenseRepository,
    private val notificationPort: NotificationPort,
) {
    suspend operator fun invoke(categoryId: String, month: YearMonth): BudgetAlertThreshold? {
        TODO("fase-5: implement budget threshold check and alert dispatch")
    }
}
