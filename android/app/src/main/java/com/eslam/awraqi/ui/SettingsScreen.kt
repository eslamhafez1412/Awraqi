package com.eslam.awraqi.ui

import com.eslam.awraqi.R

import com.eslam.awraqi.*
import com.eslam.awraqi.alerts.*
import com.eslam.awraqi.storage.Store
import com.eslam.awraqi.storage.Backup
import com.eslam.awraqi.data.*
import com.eslam.awraqi.theme.*

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import android.os.Build
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.work.*

@Composable
fun SettingsScreen(lang: String, onLang: (String) -> Unit, onPrivacy: () -> Unit) {
    val ctx = LocalContext.current
    var alertsOn by remember { mutableStateOf(notificationsAllowed(ctx)) }
    var permDenied by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { alertsOn = notificationsAllowed(ctx) }

    // لو رجع من إعدادات النظام، الحالة بتتقرا من جديد
    val owner = LocalLifecycleOwner.current
    DisposableEffect(owner) {
        val obs = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) alertsOn = notificationsAllowed(ctx)
        }
        owner.lifecycle.addObserver(obs)
        onDispose { owner.lifecycle.removeObserver(obs) }
    }

    val permLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        permDenied = !granted
        alertsOn = notificationsAllowed(ctx)
        if (granted) {
            Alerts.ensureChannel(ctx)
            runCatching { scheduleDailyCheck(ctx) }
            runCatching { Alerts.check(ctx, lang) }
            alertsOn = notificationsAllowed(ctx)
        }
    }

    fun turnAlertsOn() {
        val needsPerm = Build.VERSION.SDK_INT >= 33 &&
            ctx.checkSelfPermission("android.permission.POST_NOTIFICATIONS") !=
            android.content.pm.PackageManager.PERMISSION_GRANTED
        if (needsPerm) {
            permLauncher.launch("android.permission.POST_NOTIFICATIONS")
        } else {
            Alerts.ensureChannel(ctx)
            runCatching { scheduleDailyCheck(ctx) }
            runCatching { Alerts.check(ctx, lang) }
            alertsOn = notificationsAllowed(ctx)
        }
    }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        Text(S.t(lang, "settings"), fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = Ink)
        Spacer(Modifier.height(12.dp))
        Section(S.t(lang, "language")) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = lang == "ar", onClick = { onLang("ar") },
                    label = { Text("العربية", fontSize = 12.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Teal, selectedLabelColor = Color.White,
                        labelColor = Muted
                    )
                )
                FilterChip(
                    selected = lang == "en", onClick = { onLang("en") },
                    label = { Text("English", fontSize = 12.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Teal, selectedLabelColor = Color.White,
                        labelColor = Muted
                    )
                )
            }
        }
        Spacer(Modifier.height(10.dp))
        Section(S.t(lang, "theme")) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(1 to "themeLight", 2 to "themeDark", 0 to "themeSystem").forEach { (mode, key) ->
                    val sel = ThemeMode == mode
                    FilterChip(
                        selected = sel,
                        onClick = { ThemeMode = mode; Store.setThemeMode(ctx, mode) },
                        label = { Text(S.t(lang, key), fontSize = 12.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Teal, selectedLabelColor = Color.White,
                            labelColor = Muted
                        )
                    )
                }
            }
        }
        Spacer(Modifier.height(10.dp))
        Section(S.t(lang, "backup")) {
            var msg by remember { mutableStateOf("") }
            val exportLauncher = rememberLauncherForActivityResult(
                ActivityResultContracts.CreateDocument("application/octet-stream")
            ) { uri ->
                if (uri != null) {
                    msg = runCatching { Backup.exportTo(ctx, uri, Store.load(ctx)) }
                        .fold({ S.t(lang, "backupExportDone", it) }, { S.t(lang, "backupError") })
                }
            }
            val importLauncher = rememberLauncherForActivityResult(
                ActivityResultContracts.OpenDocument()
            ) { uri ->
                if (uri != null) {
                    msg = runCatching { Backup.importFrom(ctx, uri) }
                        .fold({ S.t(lang, "backupImportDone", it.added) }, { S.t(lang, "backupError") })
                }
            }
            Text(S.t(lang, "backupHint"), fontSize = 11.sp, color = Muted)
            Spacer(Modifier.height(6.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { exportLauncher.launch("awraqi-backup.aqb") },
                    colors = ButtonDefaults.buttonColors(containerColor = Teal, contentColor = OnTeal)
                ) { Text(S.t(lang, "backupExport"), fontSize = 12.sp, fontWeight = FontWeight.Bold) }
                OutlinedButton(onClick = { importLauncher.launch(arrayOf("application/octet-stream", "*/*")) }) {
                    Text(S.t(lang, "backupImport"), fontSize = 12.sp)
                }
            }
            if (msg.isNotBlank()) {
                Spacer(Modifier.height(4.dp))
                Text(msg, fontSize = 11.sp, color = TealDark)
            }
        }
        Spacer(Modifier.height(10.dp))
        Section(S.t(lang, "alerts"), accent = if (alertsOn) null else Warn) {
            val needsPerm = Build.VERSION.SDK_INT >= 33 &&
                ctx.checkSelfPermission("android.permission.POST_NOTIFICATIONS") !=
                android.content.pm.PackageManager.PERMISSION_GRANTED
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(
                        if (alertsOn) S.t(lang, "alertsOn") else S.t(lang, "alertsOff"),
                        fontSize = 13.sp, fontWeight = FontWeight.Bold,
                        color = if (alertsOn) TealDark else Warn
                    )
                    Spacer(Modifier.height(3.dp))
                    Text(
                        when {
                            alertsOn -> S.t(lang, "alertsOnHint")
                            needsPerm || permDenied -> S.t(lang, "alertsPermNeeded")
                            else -> S.t(lang, "alertsOffHint")
                        },
                        fontSize = 11.sp, color = Muted
                    )
                }
                Spacer(Modifier.width(8.dp))
                Switch(
                    checked = alertsOn,
                    onCheckedChange = { want ->
                        if (want) {
                            turnAlertsOn()
                        } else {
                            // الإيقاف بيتم من إعدادات النظام، فبنفتحها للمستخدم
                            openNotificationSettings(ctx)
                            alertsOn = notificationsAllowed(ctx)
                        }
                    },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White, checkedTrackColor = Teal,
                        uncheckedThumbColor = Color.White, uncheckedTrackColor = Muted
                    )
                )
            }
            Spacer(Modifier.height(2.dp))
            TextButton(onClick = { openNotificationSettings(ctx) }) {
                Text(S.t(lang, "openNotifSettings"), fontSize = 12.sp, color = Teal)
            }
        }
        Spacer(Modifier.height(10.dp))
        Section(S.t(lang, "privacy")) {
            Text(S.t(lang, "privacyBody"), fontSize = 12.sp, color = Ink)
            Spacer(Modifier.height(6.dp))
            TextButton(onClick = onPrivacy) { Text(S.t(lang, "discPrivacy"), fontSize = 12.sp) }
        }
        Spacer(Modifier.height(10.dp))
        Section(S.t(lang, "about")) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(painterResource(R.drawable.logo), null, modifier = Modifier.size(40.dp))
                Spacer(Modifier.width(10.dp))
                Column {
                    Text(S.t(lang, "app"), fontWeight = FontWeight.Bold, color = Ink, fontSize = 14.sp)
                    // \u202A..\u202C: عزل اتجاهي عشان رقم الإصدار يظهر بترتيبه في سطر عربي
                    Text(S.t(lang, "version") + " " + "\u202A" + appVersion(ctx) + "\u202C", fontSize = 11.sp, lineHeight = 17.sp, color = Muted)
                    Text(S.t(lang, "servicesCount", Repo.services.size), fontSize = 11.sp, lineHeight = 17.sp, color = Muted)
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(S.t(lang, "designedBy"), fontSize = 11.sp, color = Muted)
        }
        Spacer(Modifier.height(20.dp))
    }
}

/* ===================== تفاصيل الخدمة ===================== */
