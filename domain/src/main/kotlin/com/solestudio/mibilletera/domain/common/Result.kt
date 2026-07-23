package com.solestudio.mibilletera.domain.common

/**
 * Either-style result type used across use cases so that domain errors are
 * explicit in function signatures instead of relying on thrown exceptions.
 */
sealed interface Result<out T> {
    data class Success<T>(val value: T) : Result<T>
    data class Failure(val error: DomainError) : Result<Nothing>
}

inline fun <T, R> Result<T>.map(transform: (T) -> R): Result<R> = when (this) {
    is Result.Success -> Result.Success(transform(value))
    is Result.Failure -> this
}

inline fun <T> Result<T>.onSuccess(action: (T) -> Unit): Result<T> {
    if (this is Result.Success) action(value)
    return this
}

inline fun <T> Result<T>.onFailure(action: (DomainError) -> Unit): Result<T> {
    if (this is Result.Failure) action(error)
    return this
}
