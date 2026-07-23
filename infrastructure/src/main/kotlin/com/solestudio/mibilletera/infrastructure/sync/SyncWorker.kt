package com.solestudio.mibilletera.infrastructure.sync

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.solestudio.mibilletera.domain.port.SyncQueuePort
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

/**
 * Periodic/one-off worker that will drain [SyncQueuePort] against the
 * remote backend. TODO(fase-7): implement the actual network calls,
 * conflict resolution and retry/backoff policy once a backend
 * (Supabase/PostgreSQL) is chosen; for now this is a no-op so the
 * WorkManager wiring can be verified end-to-end.
 */
@HiltWorker
class SyncWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters,
    private val syncQueuePort: SyncQueuePort,
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        val pending = syncQueuePort.pending()
        if (pending.isEmpty()) return Result.success()

        // TODO(fase-7): push each pending entry to the remote backend and
        // call syncQueuePort.markSynced(entry.id) on success.
        return Result.success()
    }
}
