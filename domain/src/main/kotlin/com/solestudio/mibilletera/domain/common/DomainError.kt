package com.solestudio.mibilletera.domain.common

/**
 * Domain-level error taxonomy. Adapters (data/infrastructure) map their own
 * exceptions onto this sealed hierarchy so use cases never depend on
 * framework-specific exception types.
 */
sealed interface DomainError {
    data object SpeechRecognitionFailed : DomainError
    data object SpeechRecognitionPermissionDenied : DomainError
    data object ParseFailed : DomainError
    data class ValidationFailed(val reason: String) : DomainError
    data class CategoryNotFound(val categoryId: String) : DomainError
    data class SubcategoryNotFound(val subcategoryId: String) : DomainError
    data class ExpenseNotFound(val expenseId: String) : DomainError
    data class BudgetExceeded(val categoryId: String, val percentage: Int) : DomainError
    data class Unknown(val cause: Throwable) : DomainError
}
