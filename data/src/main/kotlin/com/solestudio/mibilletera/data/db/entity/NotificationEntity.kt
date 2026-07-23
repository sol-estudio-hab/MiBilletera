package com.solestudio.mibilletera.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notifications")
data class NotificationEntity(
    @PrimaryKey val id: String,
    val categoryId: String,
    val percentage: Int,
    val message: String,
    val createdAt: Long,
    val isRead: Boolean,
)
