package com.solestudio.mibilletera.data.repository

import com.solestudio.mibilletera.data.db.dao.ExpenseDao
import com.solestudio.mibilletera.data.mapper.toDomain
import com.solestudio.mibilletera.data.mapper.toEntity
import com.solestudio.mibilletera.domain.common.DomainError
import com.solestudio.mibilletera.domain.common.Result
import com.solestudio.mibilletera.domain.model.DateRange
import com.solestudio.mibilletera.domain.model.Expense
import com.solestudio.mibilletera.domain.port.ExpenseRepository
import com.solestudio.mibilletera.domain.port.ExpenseSearchQuery
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ExpenseRepositoryImpl @Inject constructor(
    private val expenseDao: ExpenseDao,
) : ExpenseRepository {

    override suspend fun save(expense: Expense): Result<Unit> = runCatching {
        expenseDao.insert(expense.toEntity())
    }.fold(
        onSuccess = { Result.Success(Unit) },
        onFailure = { Result.Failure(DomainError.Unknown(it)) },
    )

    override suspend fun update(expense: Expense): Result<Unit> = runCatching {
        expenseDao.update(expense.toEntity())
    }.fold(
        onSuccess = { Result.Success(Unit) },
        onFailure = { Result.Failure(DomainError.Unknown(it)) },
    )

    override suspend fun delete(expenseId: String): Result<Unit> = runCatching {
        val entity = expenseDao.getById(expenseId)
            ?: return Result.Failure(DomainError.ExpenseNotFound(expenseId))
        expenseDao.delete(entity)
    }.fold(
        onSuccess = { Result.Success(Unit) },
        onFailure = { Result.Failure(DomainError.Unknown(it)) },
    )

    override suspend fun getById(expenseId: String): Result<Expense> {
        val entity = expenseDao.getById(expenseId)
            ?: return Result.Failure(DomainError.ExpenseNotFound(expenseId))
        return Result.Success(entity.toDomain())
    }

    override fun observeByDateRange(range: DateRange): Flow<List<Expense>> =
        expenseDao.observeByDateRange(range.start.toEpochDay(), range.end.toEpochDay())
            .map { entities -> entities.map { it.toDomain() } }

    override fun search(query: ExpenseSearchQuery): Flow<List<Expense>> =
        expenseDao.search(
            categoryId = query.categoryId,
            subcategoryId = query.subcategoryId,
            startEpochDay = query.dateRange?.start?.toEpochDay(),
            endEpochDay = query.dateRange?.end?.toEpochDay(),
            minAmount = query.minAmount,
            maxAmount = query.maxAmount,
            text = query.text,
        ).map { entities -> entities.map { it.toDomain() } }
}
