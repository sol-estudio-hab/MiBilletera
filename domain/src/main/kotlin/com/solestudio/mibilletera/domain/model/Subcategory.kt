package com.solestudio.mibilletera.domain.model

/**
 * A subcategory belongs to exactly one [Category] (e.g. "Mercado" -> "General",
 * "Gasolina" -> "Transporte"). The classification engine resolves this
 * mapping automatically; unseen subcategories are asked for once and
 * persisted here.
 */
data class Subcategory(
    val id: String,
    val name: String,
    val categoryId: String,
    val isUserDefined: Boolean = true,
)
