package com.eslam.awraqi.ui

import com.eslam.awraqi.R

import com.eslam.awraqi.*
import com.eslam.awraqi.theme.*

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import java.time.LocalDateTime
import java.util.Locale
import kotlinx.coroutines.delay
import androidx.work.*
import java.time.format.DateTimeFormatter

@Composable
fun AppHeader(lang: String, unread: Int, onBell: () -> Unit) {
    var now by remember { mutableStateOf(LocalDateTime.now()) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(30000)
            now = LocalDateTime.now()
        }
    }
    val loc = if (lang == "en") Locale.UK else Locale("ar")
    val dateStr = now.format(DateTimeFormatter.ofPattern(if (lang == "en") "EEE, d MMM yyyy" else "EEEE d MMMM yyyy", loc))
    val timeStr = now.format(DateTimeFormatter.ofPattern("hh:mm a", loc))

    Column(Modifier.fillMaxWidth().background(Cream)) {
        Row(
            Modifier.fillMaxWidth().padding(start = 16.dp, end = 8.dp, top = 14.dp, bottom = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(painterResource(R.drawable.logo), null, modifier = Modifier.size(44.dp))
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(S.t(lang, "app"), fontSize = 20.sp, lineHeight = 28.sp, fontWeight = FontWeight.ExtraBold, color = Ink)
                Spacer(Modifier.height(2.dp))
                Text(S.t(lang, "tagline"), fontSize = 11.sp, lineHeight = 16.sp, color = Muted, maxLines = 1)
                Spacer(Modifier.height(1.dp))
                Text("$dateStr · $timeStr", fontSize = 10.sp, lineHeight = 15.sp, color = Muted.copy(alpha = 0.85f))
            }
            BadgedBox(badge = {
                if (unread > 0) Badge(containerColor = Warn) {
                    Text(if (unread > 9) "9+" else "$unread", fontSize = 10.sp)
                }
            }) {
                IconButton(onClick = onBell, modifier = Modifier.size(44.dp)) {
                    Icon(
                        Icons.Default.Notifications,
                        contentDescription = S.t(lang, "notifications"),
                        tint = Teal,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
        HorizontalDivider(thickness = 1.dp, color = Line)
    }
}

/* ===================== شاشات البداية والصلاحيات ===================== */
