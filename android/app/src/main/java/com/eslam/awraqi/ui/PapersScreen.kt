package com.eslam.awraqi.ui

import com.eslam.awraqi.R

import com.eslam.awraqi.*
import com.eslam.awraqi.alerts.*
import com.eslam.awraqi.data.*
import com.eslam.awraqi.theme.*
import com.eslam.awraqi.util.*

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.work.*

@Composable
fun PapersScreen(
    lang: String, papers: List<Paper>,
    onAdd: () -> Unit, onEdit: (Paper) -> Unit,
    onDelete: (Paper) -> Unit, onService: (String) -> Unit
) {
    Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        Row(
            Modifier.fillMaxWidth().padding(top = 14.dp, bottom = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(S.t(lang, "papersTitle"), fontSize = 20.sp, lineHeight = 30.sp, fontWeight = FontWeight.ExtraBold, color = Ink)
            if (papers.isNotEmpty()) {
                Button(
                    onClick = onAdd,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Teal)
                ) {
                    Icon(Icons.Default.Add, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(S.t(lang, "add"), fontSize = 13.sp)
                }
            }
        }

        if (papers.isEmpty()) {
            Column(
                Modifier.fillMaxWidth().padding(top = 48.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(painterResource(R.drawable.logo), null, modifier = Modifier.size(140.dp))
                Spacer(Modifier.height(22.dp))
                Text(
                    S.t(lang, "empty"),
                    fontSize = 20.sp, lineHeight = 30.sp, fontWeight = FontWeight.ExtraBold,
                    color = Ink, textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    S.t(lang, "emptyBody"),
                    fontSize = 13.sp, lineHeight = 23.sp, color = Muted, textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
                Spacer(Modifier.height(24.dp))
                Button(
                    onClick = onAdd,
                    modifier = Modifier.fillMaxWidth(0.85f).height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Teal)
                ) {
                    Icon(Icons.Default.Add, null, modifier = Modifier.size(20.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(S.t(lang, "add"), fontSize = 15.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(16.dp))
                FooterCredit(lang)
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(papers.sortedBy { it.expiry }) { p ->
                    val days = daysLeft(p.expiry)
                    val warn = days <= Alerts.DAYS_BEFORE
                    Card(
                        colors = CardDefaults.cardColors(containerColor = CardBg),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                        shape = RoundedCornerShape(16.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, CardBorder)
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Column(Modifier.weight(1f)) {
                                    Text(
                                        p.label.ifBlank { typeLabel(p.type, lang) },
                                        fontWeight = FontWeight.Bold, color = Ink, fontSize = 15.sp, lineHeight = 24.sp
                                    )
                                    Spacer(Modifier.height(2.dp))
                                    Text(
                                        typeLabel(p.type, lang) + " · " + fmtDate(p.expiry, lang),
                                        fontSize = 12.sp, lineHeight = 18.sp, color = Muted
                                    )
                                }
                                Spacer(Modifier.width(8.dp))
                                if (days < 0) {
                                    Box(
                                        Modifier.background(Warn, RoundedCornerShape(50))
                                            .padding(horizontal = 8.dp, vertical = 3.dp)
                                    ) {
                                        Text(
                                            S.t(lang, "expiredNotice"),
                                            color = androidx.compose.ui.graphics.Color.White,
                                            fontSize = 11.sp, fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Spacer(Modifier.width(6.dp))
                                }
                                Text(
                                    daysText(lang, days),
                                    color = if (warn) Warn else TealDark,
                                    fontWeight = FontWeight.ExtraBold, fontSize = 13.sp
                                )
                            }
                            Spacer(Modifier.height(12.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(onClick = { onService(p.type) }, shape = RoundedCornerShape(12.dp)) {
                                    Text(S.t(lang, "services"), fontSize = 12.sp)
                                }
                                OutlinedButton(onClick = { onEdit(p) }, shape = RoundedCornerShape(12.dp)) {
                                    Text(S.t(lang, "edit"), fontSize = 12.sp)
                                }
                                OutlinedButton(onClick = { onDelete(p) }, shape = RoundedCornerShape(12.dp)) {
                                    Text(S.t(lang, "delete"), fontSize = 12.sp, color = Warn)
                                }
                            }
                        }
                    }
                }
                item { FooterCredit(lang) }
            }
        }
    }
}

/* ===================== الخدمات ===================== */
