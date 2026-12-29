package com.eslam.awraqi.alerts

import com.eslam.awraqi.*
import com.eslam.awraqi.data.*
import com.eslam.awraqi.storage.*
import com.eslam.awraqi.util.daysText
import com.eslam.awraqi.util.fmtDate

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationCompat.VISIBILITY_PRIVATE
import androidx.work.*
import java.time.LocalDate
import java.time.temporal.ChronoUnit
import java.util.concurrent.TimeUnit

object Alerts {
    const val CHANNEL = "awraqi_expiry"
    const val DAYS_BEFORE = 30

    fun ensureChannel(ctx: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val mgr = ctx.getSystemService(NotificationManager::class.java)
            if (mgr.getNotificationChannel(CHANNEL) == null) {
                mgr.createNotificationChannel(
                    NotificationChannel(CHANNEL, "تنبيهات الصلاحية", NotificationManager.IMPORTANCE_DEFAULT)
                )
            }
        }
    }

    // عتبات التنبيه فقط: لا إزعاج يومي، والمنتهية تُنبَّه مرة واحدة
    private val THRESHOLDS = setOf(30L, 7L, 1L, 0L)

    fun check(ctx: Context, lang: String) {
        ensureChannel(ctx)
        val papers = Store.load(ctx)
        if (Store.loadFailed) return
        val today = LocalDate.now()
        val prefs = Store.prefs(ctx)
        papers.forEach { p ->
            val expiry = runCatching { LocalDate.parse(p.expiry) }.getOrNull() ?: return@forEach
            val days = ChronoUnit.DAYS.between(today, expiry)
            val bucket = when {
                days in THRESHOLDS -> days.toString()
                days < 0 -> "expired"
                else -> return@forEach
            }
            val stateKey = "alerted_" + p.id
            if (prefs.getString(stateKey, null) == bucket) return@forEach
            val name = p.label.ifBlank { typeLabel(p.type, lang) }
            val title = name + " — " + daysText(lang, days)
            val mgr = ctx.getSystemService(NotificationManager::class.java)
            val publicVersion = NotificationCompat.Builder(ctx, CHANNEL)
                .setSmallIcon(com.eslam.awraqi.R.drawable.ic_stat_awraqi)
                .setContentTitle(S.t(lang, "noticeGeneric"))
                .build()
            val n = NotificationCompat.Builder(ctx, CHANNEL)
                .setSmallIcon(com.eslam.awraqi.R.drawable.ic_stat_awraqi)
                .setContentTitle(title)
                .setContentText(S.t(lang, "expiresOn").replace("{d}", fmtDate(p.expiry, lang)))
                .setVisibility(VISIBILITY_PRIVATE)
                .setPublicVersion(publicVersion)
                .setAutoCancel(true)
                .build()
            runCatching { mgr.notify(p.id.hashCode(), n) }
                .onSuccess { prefs.edit().putString(stateKey, bucket).apply() }
        }
    }
}

class CheckWorker(appContext: Context, params: WorkerParameters) : Worker(appContext, params) {
    override fun doWork(): Result {
        Alerts.check(applicationContext, Store.lang(applicationContext))
        return Result.success()
    }
}

fun scheduleDailyCheck(ctx: Context) {
    val req = PeriodicWorkRequestBuilder<CheckWorker>(1, TimeUnit.DAYS).build()
    WorkManager.getInstance(ctx).enqueueUniquePeriodicWork(
        "awraqi-expiry-check", ExistingPeriodicWorkPolicy.KEEP, req
    )
}



/* ===================== إشعارات محلية ===================== */
