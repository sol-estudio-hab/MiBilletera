package com.solestudio.mibilletera.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.solestudio.mibilletera.data.db.entity.SubcategoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SubcategoryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(subcategory: SubcategoryEntity)

    @Query("SELECT * FROM subcategories ORDER BY name")
    fun observeAll(): Flow<List<SubcategoryEntity>>

    @Query("SELECT * FROM subcategories WHERE name = :name COLLATE NOCASE LIMIT 1")
    suspend fun findByName(name: String): SubcategoryEntity?
}
