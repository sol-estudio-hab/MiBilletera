package com.solestudio.mibilletera.domain.port

import com.solestudio.mibilletera.domain.common.Result
import com.solestudio.mibilletera.domain.model.DateRange
import com.solestudio.mibilletera.domain.model.Expense
import kotlinx.coroutines.flow.Flow

/**
 * Persistence port for expenses. Implemented by
 * `data/repository/ExpenseRepositoryImpl` on top of Room.
 */
interface ExpenseRepository {
    suspend fun save(expense: Expense): Result<Unit>
    suspend fun update(expense: Expense): Result<Unit>
    suspend fun delete(expenseId: String): Result<Unit>
    suspend fun getById(expenseId: String): Result<Expense>
    fun observeByDateRange(range: DateRange): Flow<List<Expense>>
    fun search(query: ExpenseSearchQuery): Flow<List<Expense>>
}

/**
 * Filter criteria for the history/search screen. All fields are optional
 * and combined with logical AND.
 */
data class ExpenseSearchQuery(
    val text: String? = null,
    val categoryId: String? = null,
    val subcategoryId: String? = null,
    val dateRange: DateRange? = null,
    val minAmount: Long? = null,
    val maxAmount: Long? = null,
)
