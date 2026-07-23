package com.solestudio.mibilletera.domain.usecase

import com.solestudio.mibilletera.domain.model.Expense
import com.solestudio.mibilletera.domain.port.ExpenseRepository
import com.solestudio.mibilletera.domain.port.ExpenseSearchQuery
import kotlinx.coroutines.flow.Flow

/**
 * Searches expenses by text, category, subcategory, date range and/or
 * amount range for the history screen.
 */
class SearchExpensesUseCase(
    private val expenseRepository: ExpenseRepository,
) {
    operator fun invoke(query: ExpenseSearchQuery): Flow<List<Expense>> =
        expenseRepository.search(query)
}
