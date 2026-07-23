package com.solestudio.mibilletera.infrastructure.notification

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.solestudio.mibilletera.domain.port.BudgetAlertNotification
import com.solestudio.mibilletera.domain.port.NotificationPort
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

/**
 * [NotificationPort] backed by Android's [NotificationManager]. Posts a
 * budget-threshold alert such as "Has superado el presupuesto de
 * Transporte."
 */
class SystemNotificationAdapter @Inject constructor(
    @ApplicationContext private val context: Context,
) : NotificationPort {

    init {
        ensureChannelExists()
    }

    override suspend fun notifyBudgetThresholdReached(notification: BudgetAlertNotification) {
        val hasPermission = Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) ==
                PackageManager.PERMISSION_GRANTED
        if (!hasPermission) return

        val title = "Presupuesto de ${notification.categoryName} al ${notification.percentage}%"
        val body = "Límite: ${notification.limit} · Gastado: ${notification.spent}"

        val builder = NotificationCompat.Builder(context, BUDGET_ALERTS_CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_alert)
            .setContentTitle(title)
            .setContentText(body)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)

        NotificationManagerCompat.from(context).notify(
            notification.categoryId.hashCode(),
            builder.build(),
        )
    }

    private fun ensureChannelExists() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val manager = context.getSystemService(NotificationManager::class.java)
        val channel = NotificationChannel(
            BUDGET_ALERTS_CHANNEL_ID,
            "Alertas de presupuesto",
            NotificationManager.IMPORTANCE_DEFAULT,
        )
        manager.createNotificationChannel(channel)
    }

    private companion object {
        const val BUDGET_ALERTS_CHANNEL_ID = "budget_alerts"
    }
}
