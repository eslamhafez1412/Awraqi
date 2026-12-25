package com.eslam.awraqi.ui

import com.eslam.awraqi.*
import com.eslam.awraqi.data.*
import com.eslam.awraqi.theme.*
import com.eslam.awraqi.util.*

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.work.*

@Composable
fun DetailScreen(service: Service, lang: String, onBack: () -> Unit) {
    val ctx = LocalContext.current
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        TextButton(onClick = onBack, contentPadding = PaddingValues(0.dp)) {
            val rtl = androidx.compose.ui.platform.LocalLayoutDirection.current == androidx.compose.ui.unit.LayoutDirection.Rtl
            Text((if (rtl) "→ " else "← ") + S.t(lang, "services"), fontSize = 12.sp, color = Teal)
        }
        Spacer(Modifier.height(4.dp))
        Text(service.name(lang), fontSize = 22.sp, lineHeight = 32.sp, fontWeight = FontWeight.ExtraBold, color = Ink)
        Spacer(Modifier.height(2.dp))
        Text(
            Repo.categories.firstOrNull { it.id == service.category }?.name(lang) ?: "",
            fontSize = 12.sp, color = Muted
        )
        Spacer(Modifier.height(14.dp))
        val primary = service.links.firstOrNull { it.kind == "action" } ?: service.links.firstOrNull()
        if (primary != null) {
            Button(
                onClick = { openUrl(ctx, primary.url) },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Teal)
            ) {
                Text(S.t(lang, "open"), fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }
        } else {
            Text(S.t(lang, "noLink"), color = Muted, fontSize = 12.sp)
        }
        Spacer(Modifier.height(14.dp))
        Section(S.t(lang, "docs"), Icons.Default.Description) {
            service.docs(lang).forEach {
                Text("• $it", fontSize = 13.sp, lineHeight = 22.sp, color = Ink, modifier = Modifier.padding(vertical = 2.dp))
            }
        }
        Spacer(Modifier.height(12.dp))
        Section(S.t(lang, "fee"), Icons.Default.AttachMoney) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    service.fee(lang),
                    fontWeight = FontWeight.ExtraBold,
                    color = if (service.feeStatus == "verified") Gold else Warn,
                    fontSize = 24.sp, lineHeight = 34.sp
                )
                if (service.feeStatus == "verified") {
                    Spacer(Modifier.width(10.dp))
                    Text(
                        S.t(lang, "verified"),
                        fontSize = 10.sp,
                        color = Teal
                    )
                }
            }
            service.feeNotes(lang).forEach { Text(it, fontSize = 11.sp, lineHeight = 18.sp, color = Muted) }
            Spacer(Modifier.height(3.dp))
            Text(
                if (service.feeStatus == "verified") S.t(lang, "feeOfficial") else S.t(lang, "feeIndicative"),
                fontSize = 11.sp, lineHeight = 18.sp,
                color = Muted, fontWeight = FontWeight.Bold
            )
        }
        Spacer(Modifier.height(12.dp))
        Section(S.t(lang, "duration"), Icons.Default.Schedule) {
            Text(service.duration(lang), fontSize = 13.sp, lineHeight = 22.sp, color = Ink)
        }
        Spacer(Modifier.height(12.dp))
        Section(S.t(lang, "place"), Icons.Default.Place) {
            Text(service.place(lang), fontSize = 13.sp, lineHeight = 22.sp, color = Ink)
        }
        if (service.notes(lang).isNotEmpty()) {
            Spacer(Modifier.height(12.dp))
            Section(S.t(lang, "notes"), Icons.Default.Info) {
                service.notes(lang).forEach {
                    Text("• $it", fontSize = 13.sp, lineHeight = 22.sp, color = Ink, modifier = Modifier.padding(vertical = 2.dp))
                }
            }
        }
        if (service.category == "passport") {
            val branches = service.links.firstOrNull { it.kind == "branches" }
            Spacer(Modifier.height(12.dp))
            Section(S.t(lang, "branches"), Icons.Default.AccountBalance) {
                Text(S.t(lang, "branchesNote"), fontSize = 12.sp, lineHeight = 20.sp, color = Ink)
                if (branches != null) {
                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(onClick = { openUrl(ctx, branches.url) }, shape = RoundedCornerShape(12.dp)) {
                        Text(branches.label(lang), fontSize = 12.sp)
                    }
                }
            }
        }
        val others = service.links.filter { it != primary && it.kind != "fees" }
        if (others.isNotEmpty()) {
            Spacer(Modifier.height(12.dp))
            Section(S.t(lang, "links"), Icons.Default.OpenInNew) {
                others.forEach { l ->
                    Text(
                        "↗ " + l.label(lang), fontSize = 13.sp, lineHeight = 22.sp, color = Teal,
                        modifier = Modifier.fillMaxWidth().clickable { openUrl(ctx, l.url) }.padding(vertical = 7.dp)
                    )
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Section(S.t(lang, "source"), Icons.Default.CheckCircle) {
            Text(
                service.src(lang), fontSize = 12.sp, lineHeight = 20.sp, color = Teal,
                modifier = Modifier.clickable { openUrl(ctx, service.srcUrl) }
            )
            Spacer(Modifier.height(4.dp))
            Text(
                S.t(lang, "updated") + ": " + fmtDate(service.updated, lang) + " · " +
                    S.t(lang, "checked") + ": " + fmtDate(service.links.firstOrNull()?.verifiedAt ?: service.updated, lang),
                fontSize = 11.sp, lineHeight = 18.sp, color = Muted
            )
            Spacer(Modifier.height(3.dp))
            val reviewed = service.lastReviewed
            val stale = reviewed.isNotBlank() && runCatching {
                java.time.LocalDate.parse(reviewed).isBefore(java.time.LocalDate.now().minusMonths(6))
            }.getOrDefault(false)
            Text(
                S.t(lang, "lastReviewed") + ": " +
                    (if (reviewed.isBlank()) S.t(lang, "notReviewed") else fmtDate(reviewed, lang)) +
                    (if (stale) " · " + S.t(lang, "needsReview") else ""),
                fontSize = 11.sp, lineHeight = 18.sp,
                color = if (stale) Warn else Muted,
                fontWeight = if (stale) FontWeight.Bold else FontWeight.Normal
            )
            val feesLink = service.links.firstOrNull { it.kind == "fees" }
            if (feesLink != null) {
                Spacer(Modifier.height(4.dp))
                Text(
                    "↗ " + feesLink.label(lang), fontSize = 11.sp, lineHeight = 18.sp, color = Teal,
                    modifier = Modifier.clickable { openUrl(ctx, feesLink.url) }
                )
            }
        }
        FooterCredit(lang)
    }
}

/* ===================== نافذة الورقة ===================== */
