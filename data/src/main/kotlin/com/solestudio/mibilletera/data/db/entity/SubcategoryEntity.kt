package com.solestudio.mibilletera.data.db.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "subcategories",
    foreignKeys = [
        ForeignKey(
            entity = CategoryEntity::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.RESTRICT,
        ),
    ],
    indices = [Index("categoryId"), Index("name", unique = true)],
)
data class SubcategoryEntity(
    @PrimaryKey val id: String,
    val name: String,
    val categoryId: String,
    val isUserDefined: Boolean,
)
