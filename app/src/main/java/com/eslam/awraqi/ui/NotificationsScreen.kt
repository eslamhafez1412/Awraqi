package com.eslam.awraqi.ui

import com.eslam.awraqi.*
import com.eslam.awraqi.data.*
import com.eslam.awraqi.theme.*

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.work.*

@Composable
fun NotificationsScreen(
    lang: String, notices: List<Notice>,
    onBack: () -> Unit, onOpen: (Notice) -> Unit, onMarkAll: () -> Unit
) {
    Column(Modifier.fillMaxSize().padding(14.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text(S.t(lang, "notifications"), fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = Ink)
            TextButton(onClick = onBack) { Text(S.t(lang, "cancel"), fontSize = 12.sp) }
        }
        TextButton(onClick = onMarkAll) { Text(S.t(lang, "markAll"), fontSize = 12.sp, color = Teal) }
        if (notices.isEmpty()) {
            Text(S.t(lang, "noNotices"), color = Muted, fontSize = 13.sp, modifier = Modifier.padding(top = 20.dp))
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(notices) { n ->
                    Card(
                        Modifier.fillMaxWidth().clickable { onOpen(n) },
                        colors = CardDefaults.cardColors(containerColor = if (n.read) CardBg else Color(0xFFE7F0EF)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                        shape = RoundedCornerShape(16.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, CardBorder)
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text(n.title(lang), fontWeight = FontWeight.Bold, color = Ink, fontSize = 13.sp)
                            Text(n.body(lang), fontSize = 11.sp, color = Muted)
                        }
                    }
                }
            }
        }
    }
}

/* ===================== الإعدادات ===================== */

/** الحالة الحقيقية للتنبيهات: النظام شغال + إذن الإشعارات متاح (أندرويد ١٣+). */
