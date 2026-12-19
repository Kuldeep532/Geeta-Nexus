package com.nexuswavetech.geetanexus

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import androidx.work.*
import com.nexuswavetech.geetanexus.di.androidModule
import com.nexuswavetech.geetanexus.di.sharedModule
import com.nexuswavetech.geetanexus.notification.DailyVerseWorker
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import java.util.concurrent.TimeUnit

class GeetaNexusApp : Application() {
    override fun onCreate() {
        super.onCreate()
        AppConfig.ED25519_PRIVATE_KEY_BASE64 = BuildConfig.ED25519_PRIVATE_KEY
        startKoin {
            androidContext(this@GeetaNexusApp)
            modules(sharedModule, androidModule)
        }
        createNotificationChannel()
        scheduleDailyVerseWorker()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                AppConfig.Notification.CHANNEL_ID,
                AppConfig.Notification.CHANNEL_NAME,
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply { description = AppConfig.Notification.CHANNEL_DESC }
            getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
        }
    }

    private fun scheduleDailyVerseWorker() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()
        val request = PeriodicWorkRequestBuilder<DailyVerseWorker>(1, TimeUnit.DAYS)
            .setConstraints(constraints)
            .addTag(AppConfig.Notification.WORK_TAG)
            .build()
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            AppConfig.Notification.WORK_TAG,
            ExistingPeriodicWorkPolicy.KEEP,
            request
        )
    }
}
