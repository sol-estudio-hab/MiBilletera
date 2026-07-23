package com.solestudio.mibilletera.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.solestudio.mibilletera.data.db.dao.AuditLogDao
import com.solestudio.mibilletera.data.db.dao.BudgetDao
import com.solestudio.mibilletera.data.db.dao.CategoryDao
import com.solestudio.mibilletera.data.db.dao.ExpenseDao
import com.solestudio.mibilletera.data.db.dao.NotificationDao
import com.solestudio.mibilletera.data.db.dao.SettingsDao
import com.solestudio.mibilletera.data.db.dao.SubcategoryDao
import com.solestudio.mibilletera.data.db.dao.SyncQueueDao
import com.solestudio.mibilletera.data.db.entity.AuditLogEntity
import com.solestudio.mibilletera.data.db.entity.BudgetEntity
import com.solestudio.mibilletera.data.db.entity.CategoryEntity
import com.solestudio.mibilletera.data.db.entity.ExpenseEntity
import com.solestudio.mibilletera.data.db.entity.NotificationEntity
import com.solestudio.mibilletera.data.db.entity.SettingsEntity
import com.solestudio.mibilletera.data.db.entity.SubcategoryEntity
import com.solestudio.mibilletera.data.db.entity.SyncQueueEntity

/**
 * Room database for the local-first expense store.
 *
 * TODO(fase-seguridad): open this database through SQLCipher's
 * `SupportFactory` with a passphrase read from `SecureStoragePort`
 * (see infrastructure/security/KeystoreSecureStorage) instead of the plain
 * `Room.databaseBuilder(...).build()` used by `DataModule` today. No schema
 * change is needed for that migration.
 *
 * User/auth table intentionally omitted from this milestone: the spec marks
 * authentication as optional and no auth flow exists yet.
 */
@Database(
    entities = [
        ExpenseEntity::class,
        CategoryEntity::class,
        SubcategoryEntity::class,
        BudgetEntity::class,
        NotificationEntity::class,
        SettingsEntity::class,
        SyncQueueEntity::class,
        AuditLogEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
abstract class MiBilleteraDatabase : RoomDatabase() {
    abstract fun expenseDao(): ExpenseDao
    abstract fun categoryDao(): CategoryDao
    abstract fun subcategoryDao(): SubcategoryDao
    abstract fun budgetDao(): BudgetDao
    abstract fun notificationDao(): NotificationDao
    abstract fun settingsDao(): SettingsDao
    abstract fun syncQueueDao(): SyncQueueDao
    abstract fun auditLogDao(): AuditLogDao

    companion object {
        const val DATABASE_NAME = "mibilletera.db"
    }
}
