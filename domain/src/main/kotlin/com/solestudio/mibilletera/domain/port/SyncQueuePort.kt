package com.solestudio.mibilletera.domain.port

/**
 * Queues domain mutations for later remote synchronization. TODO(fase-7):
 * wire a real backend (Supabase/PostgreSQL); for now this only prepares the
 * offline queue contract so [com.solestudio.mibilletera.domain.model.SyncStatus]
 * has somewhere to be enqueued.
 */
interface SyncQueuePort {
    suspend fun enqueue(entry: SyncQueueEntry)
    suspend fun pending(): List<SyncQueueEntry>
    suspend fun markSynced(entryId: String)
}

data class SyncQueueEntry(
    val id: String,
    val entityType: String,
    val entityId: String,
    val operation: SyncOperation,
    val createdAt: Long,
)

enum class SyncOperation { CREATE, UPDATE, DELETE }
