package com.solestudio.mibilletera.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import com.solestudio.mibilletera.data.db.entity.AuditLogEntity

@Dao
interface AuditLogDao {
    @Insert
    suspend fun insert(entry: AuditLogEntity)
}
