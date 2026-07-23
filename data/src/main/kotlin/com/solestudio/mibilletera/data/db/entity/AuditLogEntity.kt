package com.solestudio.mibilletera.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/** Traceability record for critical events (expense edits/deletes, sync failures, auth). */
@Entity(tableName = "audit_log")
data class AuditLogEntity(
    @PrimaryKey val id: String,
    val eventType: String,
    val entityId: String?,
    val details: String,
    val createdAt: Long,
)
