package com.solestudio.mibilletera.domain.port

/**
 * Abstracts platform notifications so the domain can request a budget
 * alert without depending on Android's NotificationManager. Implemented by
 * `infrastructure/notification/SystemNotificationAdapter`.
 */
interface NotificationPort {
    suspend fun notifyBudgetThresholdReached(notification: BudgetAlertNotification)
}

data class BudgetAlertNotification(
    val categoryId: String,
    val categoryName: String,
    val percentage: Int,
    val limit: Long,
    val spent: Long,
)
