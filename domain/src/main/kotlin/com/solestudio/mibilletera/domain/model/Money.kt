package com.solestudio.mibilletera.domain.model

/**
 * Monetary value object. Stored as whole currency units (COP has no
 * practical fractional unit for everyday expense tracking), never as
 * floating point, to avoid rounding errors in aggregations.
 */
@JvmInline
value class Money(val amount: Long) : Comparable<Money> {

    init {
        require(amount >= 0) { "Money amount cannot be negative: $amount" }
    }

    operator fun plus(other: Money): Money = Money(amount + other.amount)
    operator fun minus(other: Money): Money = Money((amount - other.amount).coerceAtLeast(0))

    override fun compareTo(other: Money): Int = amount.compareTo(other.amount)

    companion object {
        val ZERO = Money(0)
    }
}
