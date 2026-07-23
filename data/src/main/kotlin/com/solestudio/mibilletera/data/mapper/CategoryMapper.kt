package com.solestudio.mibilletera.data.mapper

import com.solestudio.mibilletera.data.db.entity.CategoryEntity
import com.solestudio.mibilletera.data.db.entity.SubcategoryEntity
import com.solestudio.mibilletera.domain.model.Category
import com.solestudio.mibilletera.domain.model.Subcategory

fun CategoryEntity.toDomain(): Category = Category(id, name, isUserDefined)

fun Category.toEntity(): CategoryEntity = CategoryEntity(id, name, isUserDefined)

fun SubcategoryEntity.toDomain(): Subcategory = Subcategory(id, name, categoryId, isUserDefined)

fun Subcategory.toEntity(): SubcategoryEntity = SubcategoryEntity(id, name, categoryId, isUserDefined)
