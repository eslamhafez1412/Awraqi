package com.eslam.awraqi.ui

import com.eslam.awraqi.*
import com.eslam.awraqi.alerts.*
import com.eslam.awraqi.data.*
import com.eslam.awraqi.storage.*
import com.eslam.awraqi.theme.*

import android.provider.Settings
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.material.icons.filled.DateRange
import kotlinx.coroutines.delay
import androidx.work.*

@Composable
fun App() {
    val ctx = LocalContext.current
    var lang by remember { mutableStateOf(Store.lang(ctx)) }
    var tab by remember { mutableIntStateOf(0) }
    var papers by remember { mutableStateOf<List<Paper>>(Store.load(ctx)) }
    var notices by remember { mutableStateOf<List<Notice>>(emptyList()) }
    var selected by remember { mutableStateOf<Service?>(null) }
    var showNotices by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<Paper?>(null) }
    var showDialog by remember { mutableStateOf(false) }
    var showSplash by remember { mutableStateOf(true) }
    var showDisclosure by remember { mutableStateOf(runCatching { !Store.agreed(ctx) }.getOrDefault(true)) }
    var showPrivacy by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(900)
        showSplash = false
    }
    LaunchedEffect(papers) {
        notices = runCatching { NoticeStore.refresh(ctx, papers) }.getOrDefault(emptyList())
    }

    CompositionLocalProvider(
        LocalLayoutDirection provides if (lang == "en") LayoutDirection.Ltr else LayoutDirection.Rtl
    ) {
        if (showSplash) {
            SplashScreen(lang)
            return@CompositionLocalProvider
        }
        if (showDisclosure) {
            DisclosureScreen(
                lang = lang,
                onAgree = { runCatching { Store.setAgreed(ctx, true) }; showDisclosure = false },
                onPrivacy = { showPrivacy = true }
            )
            if (showPrivacy) PrivacyDialog(lang) { showPrivacy = false }
            return@CompositionLocalProvider
        }

        Scaffold(
            containerColor = Cream,
            bottomBar = {
                Column {
                    HorizontalDivider(thickness = 1.dp, color = Line)
                    NavigationBar(containerColor = CardBg, tonalElevation = 0.dp) {
                        val tabs = listOf(
                            Triple(0, Icons.Default.Description, "papers"),
                            Triple(1, Icons.Default.Search, "services"),
                            Triple(2, Icons.Default.DateRange, "calendar"),
                            Triple(3, Icons.Default.Settings, "settings")
                        )
                        tabs.forEach { t ->
                            val index = t.first
                            val sel = when (index) {
                                0 -> tab == 0 && selected == null && !showNotices
                                1 -> tab == 1 || selected != null
                                2 -> tab == 2 && !showNotices
                                else -> tab == 3 && !showNotices
                            }
                            NavigationBarItem(
                                selected = sel,
                                onClick = { tab = index; selected = null; showNotices = false },
                                icon = { Icon(t.second, null, modifier = Modifier.size(22.dp)) },
                                label = {
                                    Text(
                                        S.t(lang, t.third),
                                        fontSize = 12.sp,
                                        fontWeight = if (sel) FontWeight.Bold else FontWeight.Normal
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Color.White,
                                    selectedTextColor = TealDark,
                                    indicatorColor = Teal,
                                    unselectedIconColor = Muted,
                                    unselectedTextColor = Muted
                                )
                            )
                        }
                    }
                }
            }
        ) { pad ->
            Column(Modifier.padding(pad)) {
                if (Store.loadFailed) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFDECEA)),
                        modifier = Modifier.fillMaxWidth().padding(12.dp)
                    ) {
                        Column(Modifier.padding(14.dp)) {
                            Text(S.t(lang, "loadFailedTitle"), fontWeight = FontWeight.Bold, color = Color(0xFF7A1F1F))
                            Text(S.t(lang, "loadFailedBody"), color = Color(0xFF7A1F1F), fontSize = 13.sp)
                        }
                    }
                }
                AppHeader(
                    lang = lang,
                    unread = notices.count { !it.read },
                    onBell = { showNotices = true; selected = null }
                )
                Box(Modifier.fillMaxSize()) {
                    val screenKey = when {
                        showNotices -> "notices"
                        selected != null -> "detail-" + selected!!.id
                        tab == 0 -> "papers"
                        tab == 1 -> "services"
                        tab == 2 -> "calendar"
                        else -> "settings"
                    }
                    AnimatedContent(
                        targetState = screenKey,
                        transitionSpec = {
                            (fadeIn(animationSpec = tween(200)) +
                                slideInHorizontally(animationSpec = tween(200)) { it / 14 })
                                .togetherWith(fadeOut(animationSpec = tween(150)))
                        },
                        label = "screen"
                    ) { key ->
                        when {
                            key == "notices" -> NotificationsScreen(
                                lang = lang, notices = notices,
                                onBack = { showNotices = false },
                                onOpen = { n ->
                                    notices = notices.map { if (it.id == n.id) it.copy(read = true) else it }
                                    runCatching { NoticeStore.save(ctx, notices) }
                                    showNotices = false
                                    tab = 0
                                },
                                onMarkAll = {
                                    notices = notices.map { it.copy(read = true) }
                                    runCatching { NoticeStore.save(ctx, notices) }
                                }
                            )
                            key.startsWith("detail-") -> selected?.let { svc ->
                                DetailScreen(svc, lang) { selected = null }
                            }
                            key == "papers" -> PapersScreen(
                                lang = lang, papers = papers,
                                onAdd = { if (!Store.loadFailed) { editing = null; showDialog = true } },
                                onEdit = { if (!Store.loadFailed) { editing = it; showDialog = true } },
                                onDelete = { p ->
                                    if (!Store.loadFailed) {
                                        papers = papers.filterNot { it.id == p.id }
                                        Store.save(ctx, papers)
                                    }
                                },
                                onService = { type ->
                                    val map = mapOf(
                                        "nid" to "nid-renew", "passport" to "passport-new",
                                        "license" to "driving-license", "vehicle" to "vehicle-renew",
                                        "birth" to "birth-copy", "family" to "family-record"
                                    )
                                    map[type]?.let { id -> Repo.services.firstOrNull { it.id == id }?.let { selected = it } }
                                }
                            )
                            key == "services" -> ServicesScreen(lang) { selected = it }
                            key == "calendar" -> CalendarScreen(lang, papers) { tab = 0 }
                            else -> SettingsScreen(
                                lang = lang,
                                onLang = { l -> lang = l; Store.setLang(ctx, l) },
                                onPrivacy = { showPrivacy = true }
                            )
                        }
                    }
                }
            }
        }

        if (showPrivacy) PrivacyDialog(lang) { showPrivacy = false }

        if (showDialog) {
            PaperDialog(lang = lang, initial = editing, onDismiss = { showDialog = false }) { p ->
                if (Store.loadFailed) { showDialog = false; return@PaperDialog }
                papers = if (papers.any { it.id == p.id }) papers.map { if (it.id == p.id) p else it } else papers + p
                Store.save(ctx, papers)
                showDialog = false
                runCatching { Alerts.check(ctx, lang) }
            }
        }
    }
}

/* ===================== أوراقي ===================== */
