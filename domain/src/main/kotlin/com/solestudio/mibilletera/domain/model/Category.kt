package com.solestudio.mibilletera.domain.model

/**
 * Top-level grouping for subcategories. Seeded initially with "General" and
 * "Salidas"; users can create additional categories later.
 */
data class Category(
    val id: String,
    val name: String,
    val isUserDefined: Boolean = true,
)
