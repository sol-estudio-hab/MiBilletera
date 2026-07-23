package com.solestudio.mibilletera.domain.port

import com.solestudio.mibilletera.domain.common.Result
import com.solestudio.mibilletera.domain.model.Category
import com.solestudio.mibilletera.domain.model.Subcategory
import kotlinx.coroutines.flow.Flow

/**
 * Persistence port for categories and subcategories, including the
 * classification lookup ("Mercado" -> "General") used by
 * `ClassifySubcategoryUseCase`.
 */
interface CategoryRepository {
    fun observeCategories(): Flow<List<Category>>
    fun observeSubcategories(): Flow<List<Subcategory>>
    suspend fun findSubcategoryByName(name: String): Subcategory?
    suspend fun saveCategory(category: Category): Result<Unit>
    suspend fun saveSubcategory(subcategory: Subcategory): Result<Unit>
}
