package com.solestudio.mibilletera.data.repository

import com.solestudio.mibilletera.data.db.dao.BudgetDao
import com.solestudio.mibilletera.data.mapper.toDomain
import com.solestudio.mibilletera.data.mapper.toEntity
import com.solestudio.mibilletera.domain.common.DomainError
import com.solestudio.mibilletera.domain.common.Result
import com.solestudio.mibilletera.domain.model.Budget
import com.solestudio.mibilletera.domain.port.BudgetRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.YearMonth
import javax.inject.Inject

class BudgetRepositoryImpl @Inject constructor(
    private val budgetDao: BudgetDao,
) : BudgetRepository {

    override fun observeByMonth(month: YearMonth): Flow<List<Budget>> =
        budgetDao.observeByMonth(month.toString()).map { entities -> entities.map { it.toDomain() } }

    override suspend fun save(budget: Budget): Result<Unit> = runCatching {
        budgetDao.insert(budget.toEntity())
    }.fold(
        onSuccess = { Result.Success(Unit) },
        onFailure = { Result.Failure(DomainError.Unknown(it)) },
    )
}
