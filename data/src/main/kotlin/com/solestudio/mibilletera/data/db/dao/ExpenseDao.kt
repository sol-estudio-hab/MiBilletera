package com.solestudio.mibilletera.data.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.solestudio.mibilletera.data.db.entity.ExpenseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(expense: ExpenseEntity)

    @Update
    suspend fun update(expense: ExpenseEntity)

    @Delete
    suspend fun delete(expense: ExpenseEntity)

    @Query("SELECT * FROM expenses WHERE id = :id")
    suspend fun getById(id: String): ExpenseEntity?

    @Query("SELECT * FROM expenses WHERE date BETWEEN :startEpochDay AND :endEpochDay ORDER BY date DESC")
    fun observeByDateRange(startEpochDay: Long, endEpochDay: Long): Flow<List<ExpenseEntity>>

    @Query(
        """
        SELECT * FROM expenses
        WHERE (:categoryId IS NULL OR categoryId = :categoryId)
          AND (:subcategoryId IS NULL OR subcategoryId = :subcategoryId)
          AND (:startEpochDay IS NULL OR date >= :startEpochDay)
          AND (:endEpochDay IS NULL OR date <= :endEpochDay)
          AND (:minAmount IS NULL OR amount >= :minAmount)
          AND (:maxAmount IS NULL OR amount <= :maxAmount)
          AND (:text IS NULL OR note LIKE '%' || :text || '%')
        ORDER BY date DESC
        """,
    )
    fun search(
        categoryId: String?,
        subcategoryId: String?,
        startEpochDay: Long?,
        endEpochDay: Long?,
        minAmount: Long?,
        maxAmount: Long?,
        text: String?,
    ): Flow<List<ExpenseEntity>>
}
