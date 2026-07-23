package com.solestudio.mibilletera.infrastructure.di

import android.content.Context
import androidx.work.WorkManager
import com.solestudio.mibilletera.domain.port.ExpenseParserPort
import com.solestudio.mibilletera.domain.port.NotificationPort
import com.solestudio.mibilletera.domain.port.SecureStoragePort
import com.solestudio.mibilletera.domain.port.SpeechToTextPort
import com.solestudio.mibilletera.infrastructure.nlp.SpanishExpenseParser
import com.solestudio.mibilletera.infrastructure.notification.SystemNotificationAdapter
import com.solestudio.mibilletera.infrastructure.security.KeystoreSecureStorage
import com.solestudio.mibilletera.infrastructure.speech.AndroidSpeechRecognizerAdapter
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class InfrastructureBindingsModule {

    @Binds
    @Singleton
    abstract fun bindSpeechToTextPort(impl: AndroidSpeechRecognizerAdapter): SpeechToTextPort

    @Binds
    @Singleton
    abstract fun bindExpenseParserPort(impl: SpanishExpenseParser): ExpenseParserPort

    @Binds
    @Singleton
    abstract fun bindNotificationPort(impl: SystemNotificationAdapter): NotificationPort

    @Binds
    @Singleton
    abstract fun bindSecureStoragePort(impl: KeystoreSecureStorage): SecureStoragePort
}

@Module
@InstallIn(SingletonComponent::class)
object WorkManagerModule {

    @Provides
    @Singleton
    fun provideWorkManager(@ApplicationContext context: Context): WorkManager =
        WorkManager.getInstance(context)
}
