package com.solestudio.mibilletera.data.di

import android.content.Context
import androidx.room.Room
import com.solestudio.mibilletera.data.db.DatabaseSeeder
import com.solestudio.mibilletera.data.db.MiBilleteraDatabase
import com.solestudio.mibilletera.data.db.dao.AuditLogDao
import com.solestudio.mibilletera.data.db.dao.BudgetDao
import com.solestudio.mibilletera.data.db.dao.CategoryDao
import com.solestudio.mibilletera.data.db.dao.ExpenseDao
import com.solestudio.mibilletera.data.db.dao.NotificationDao
import com.solestudio.mibilletera.data.db.dao.SettingsDao
import com.solestudio.mibilletera.data.db.dao.SubcategoryDao
import com.solestudio.mibilletera.data.db.dao.SyncQueueDao
import com.solestudio.mibilletera.data.repository.BudgetRepositoryImpl
import com.solestudio.mibilletera.data.repository.CategoryRepositoryImpl
import com.solestudio.mibilletera.data.repository.ExpenseRepositoryImpl
import com.solestudio.mibilletera.data.repository.SyncQueueRepositoryImpl
import com.solestudio.mibilletera.domain.port.BudgetRepository
import com.solestudio.mibilletera.domain.port.CategoryRepository
import com.solestudio.mibilletera.domain.port.ExpenseRepository
import com.solestudio.mibilletera.domain.port.SyncQueuePort
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    /**
     * TODO(fase-seguridad): replace with a SQLCipher `SupportFactory` built
     * from a passphrase read via `SecureStoragePort` instead of building the
     * database in plain text. See [MiBilleteraDatabase] for details.
     */
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): MiBilleteraDatabase =
        Room.databaseBuilder(context, MiBilleteraDatabase::class.java, MiBilleteraDatabase.DATABASE_NAME)
            .addCallback(DatabaseSeeder())
            .build()

    @Provides
    fun provideExpenseDao(database: MiBilleteraDatabase): ExpenseDao = database.expenseDao()

    @Provides
    fun provideCategoryDao(database: MiBilleteraDatabase): CategoryDao = database.categoryDao()

    @Provides
    fun provideSubcategoryDao(database: MiBilleteraDatabase): SubcategoryDao = database.subcategoryDao()

    @Provides
    fun provideBudgetDao(database: MiBilleteraDatabase): BudgetDao = database.budgetDao()

    @Provides
    fun provideNotificationDao(database: MiBilleteraDatabase): NotificationDao = database.notificationDao()

    @Provides
    fun provideSettingsDao(database: MiBilleteraDatabase): SettingsDao = database.settingsDao()

    @Provides
    fun provideSyncQueueDao(database: MiBilleteraDatabase): SyncQueueDao = database.syncQueueDao()

    @Provides
    fun provideAuditLogDao(database: MiBilleteraDatabase): AuditLogDao = database.auditLogDao()
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindExpenseRepository(impl: ExpenseRepositoryImpl): ExpenseRepository

    @Binds
    @Singleton
    abstract fun bindCategoryRepository(impl: CategoryRepositoryImpl): CategoryRepository

    @Binds
    @Singleton
    abstract fun bindBudgetRepository(impl: BudgetRepositoryImpl): BudgetRepository

    @Binds
    @Singleton
    abstract fun bindSyncQueuePort(impl: SyncQueueRepositoryImpl): SyncQueuePort
}
