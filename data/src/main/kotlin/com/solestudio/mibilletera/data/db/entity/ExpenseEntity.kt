package com.solestudio.mibilletera.data.db.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "expenses",
    foreignKeys = [
        ForeignKey(
            entity = SubcategoryEntity::class,
            parentColumns = ["id"],
            childColumns = ["subcategoryId"],
            onDelete = ForeignKey.RESTRICT,
        ),
        ForeignKey(
            entity = CategoryEntity::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.RESTRICT,
        ),
    ],
    indices = [Index("subcategoryId"), Index("categoryId"), Index("date")],
)
data class ExpenseEntity(
    @PrimaryKey val id: String,
    /** Whole currency units (e.g. COP), never fractional. */
    val amount: Long,
    val subcategoryId: String,
    val categoryId: String,
    /** Epoch day (LocalDate.toEpochDay()). */
    val date: Long,
    val note: String?,
    val createdAt: Long,
    val updatedAt: Long,
    val syncStatus: String,
)
