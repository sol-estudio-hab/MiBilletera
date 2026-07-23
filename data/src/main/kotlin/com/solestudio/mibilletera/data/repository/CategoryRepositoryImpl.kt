package com.solestudio.mibilletera.data.repository

import com.solestudio.mibilletera.data.db.dao.CategoryDao
import com.solestudio.mibilletera.data.db.dao.SubcategoryDao
import com.solestudio.mibilletera.data.mapper.toDomain
import com.solestudio.mibilletera.data.mapper.toEntity
import com.solestudio.mibilletera.domain.common.DomainError
import com.solestudio.mibilletera.domain.common.Result
import com.solestudio.mibilletera.domain.model.Category
import com.solestudio.mibilletera.domain.model.Subcategory
import com.solestudio.mibilletera.domain.port.CategoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val categoryDao: CategoryDao,
    private val subcategoryDao: SubcategoryDao,
) : CategoryRepository {

    override fun observeCategories(): Flow<List<Category>> =
        categoryDao.observeAll().map { entities -> entities.map { it.toDomain() } }

    override fun observeSubcategories(): Flow<List<Subcategory>> =
        subcategoryDao.observeAll().map { entities -> entities.map { it.toDomain() } }

    override suspend fun findSubcategoryByName(name: String): Subcategory? =
        subcategoryDao.findByName(name)?.toDomain()

    override suspend fun saveCategory(category: Category): Result<Unit> = runCatching {
        categoryDao.insert(category.toEntity())
    }.fold(
        onSuccess = { Result.Success(Unit) },
        onFailure = { Result.Failure(DomainError.Unknown(it)) },
    )

    override suspend fun saveSubcategory(subcategory: Subcategory): Result<Unit> = runCatching {
        subcategoryDao.insert(subcategory.toEntity())
    }.fold(
        onSuccess = { Result.Success(Unit) },
        onFailure = { Result.Failure(DomainError.Unknown(it)) },
    )
}
