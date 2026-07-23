package com.solestudio.mibilletera.domain.model

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test

class MoneyTest {

    @Test
    fun `plus adds amounts`() {
        val result = Money(20_000) + Money(30_000)
        assertEquals(Money(50_000), result)
    }

    @Test
    fun `minus never goes below zero`() {
        val result = Money(10_000) - Money(50_000)
        assertEquals(Money.ZERO, result)
    }

    @Test
    fun `negative amount is rejected`() {
        assertThrows(IllegalArgumentException::class.java) { Money(-1) }
    }

    @Test
    fun `compareTo orders by amount`() {
        assert(Money(100) < Money(200))
    }
}
