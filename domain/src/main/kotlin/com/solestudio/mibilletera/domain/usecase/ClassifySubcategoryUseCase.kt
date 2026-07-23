package com.solestudio.mibilletera.domain.usecase

import com.solestudio.mibilletera.domain.model.Subcategory
import com.solestudio.mibilletera.domain.port.CategoryRepository

/**
 * Resolves a subcategory name (e.g. "gasolina") to its known [Subcategory],
 * or signals that the caller must ask the user for a category once so it
 * can be persisted for future occurrences. TODO(fase-3): implement lookup +
 * persistence of the user's answer.
 */
class ClassifySubcategoryUseCase(
    private val categoryRepository: CategoryRepository,
) {
    suspend operator fun invoke(subcategoryName: String): ClassificationResult {
        TODO("fase-3: implement subcategory -> category classification engine")
    }
}

sealed interface ClassificationResult {
    data class Known(val subcategory: Subcategory) : ClassificationResult
    data class NeedsCategory(val subcategoryName: String) : ClassificationResult
}
