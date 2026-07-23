package com.solestudio.mibilletera.data.repository

import com.solestudio.mibilletera.data.db.dao.SyncQueueDao
import com.solestudio.mibilletera.data.db.entity.SyncQueueEntity
import com.solestudio.mibilletera.domain.port.SyncOperation
import com.solestudio.mibilletera.domain.port.SyncQueueEntry
import com.solestudio.mibilletera.domain.port.SyncQueuePort
import javax.inject.Inject

class SyncQueueRepositoryImpl @Inject constructor(
    private val syncQueueDao: SyncQueueDao,
) : SyncQueuePort {

    override suspend fun enqueue(entry: SyncQueueEntry) {
        syncQueueDao.insert(
            SyncQueueEntity(
                id = entry.id,
                entityType = entry.entityType,
                entityId = entry.entityId,
                operation = entry.operation.name,
                createdAt = entry.createdAt,
            ),
        )
    }

    override suspend fun pending(): List<SyncQueueEntry> =
        syncQueueDao.pending().map {
            SyncQueueEntry(
                id = it.id,
                entityType = it.entityType,
                entityId = it.entityId,
                operation = SyncOperation.valueOf(it.operation),
                createdAt = it.createdAt,
            )
        }

    override suspend fun markSynced(entryId: String) = syncQueueDao.markSynced(entryId)
}
