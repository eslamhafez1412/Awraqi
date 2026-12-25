package com.eslam.awraqi.alerts


import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import android.os.Build
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.work.*

fun notificationsAllowed(ctx: Context): Boolean = runCatching {
    val sysOn = ctx.getSystemService(NotificationManager::class.java).areNotificationsEnabled()
    val permOk = Build.VERSION.SDK_INT < 33 ||
        ctx.checkSelfPermission("android.permission.POST_NOTIFICATIONS") ==
        android.content.pm.PackageManager.PERMISSION_GRANTED
    sysOn && permOk
}.getOrDefault(false)

/** بتفتح شاشة إشعارات التطبيق في إعدادات النظام، وبترجع لتفاصيل التطبيق لو مش متاحة. */
fun openNotificationSettings(ctx: Context) {
    val pkg = ctx.packageName
    val opened = runCatching {
        ctx.startActivity(
            Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
                .putExtra(Settings.EXTRA_APP_PACKAGE, pkg)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        )
    }.isSuccess
    if (!opened) {
        runCatching {
            ctx.startActivity(
                Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", pkg, null))
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            )
        }
    }
}

/** رقم الإصدار من الـAPK نفسه، مش مكتوب بالإيد. */
fun appVersion(ctx: Context): String = runCatching {
    ctx.packageManager.getPackageInfo(ctx.packageName, 0).versionName ?: ""
}.getOrDefault("")
