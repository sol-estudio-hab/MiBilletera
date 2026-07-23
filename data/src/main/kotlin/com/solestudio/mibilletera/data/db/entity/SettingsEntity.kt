package com.solestudio.mibilletera.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/** Generic key/value app settings not sensitive enough to require [SecureStoragePort]. */
@Entity(tableName = "settings")
data class SettingsEntity(
    @PrimaryKey val key: String,
    val value: String,
)
