package com.solestudio.mibilletera.data.db.dao

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.solestudio.mibilletera.data.db.MiBilleteraDatabase
import com.solestudio.mibilletera.data.db.entity.CategoryEntity
import com.solestudio.mibilletera.data.db.entity.ExpenseEntity
import com.solestudio.mibilletera.data.db.entity.SubcategoryEntity
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class ExpenseDaoTest {

    private lateinit var database: MiBilleteraDatabase
    private lateinit var expenseDao: ExpenseDao

    @Before
    fun setUp() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            MiBilleteraDatabase::class.java,
        ).allowMainThreadQueries().build()
        expenseDao = database.expenseDao()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun `insert then getById returns the same expense`() = runBlocking {
        database.categoryDao().insert(CategoryEntity(id = "cat-1", name = "General", isUserDefined = false))
        database.subcategoryDao().insert(
            SubcategoryEntity(id = "sub-1", name = "Mercado", categoryId = "cat-1", isUserDefined = false),
        )
        val expense = ExpenseEntity(
            id = "exp-1",
            amount = 20_000,
            subcategoryId = "sub-1",
            categoryId = "cat-1",
            date = 19_000,
            note = null,
            createdAt = 0,
            updatedAt = 0,
            syncStatus = "PENDING",
        )

        expenseDao.insert(expense)

        assertEquals(expense, expenseDao.getById("exp-1"))
    }
}
