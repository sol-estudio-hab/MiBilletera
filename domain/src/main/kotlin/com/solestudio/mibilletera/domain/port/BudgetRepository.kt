package com.solestudio.mibilletera.domain.port

import com.solestudio.mibilletera.domain.common.Result
import com.solestudio.mibilletera.domain.model.Budget
import kotlinx.coroutines.flow.Flow
import java.time.YearMonth

/** Persistence port for monthly category budgets. */
interface BudgetRepository {
    fun observeByMonth(month: YearMonth): Flow<List<Budget>>
    suspend fun save(budget: Budget): Result<Unit>
}
