package com.eslam.awraqi.ui

import com.eslam.awraqi.*
import com.eslam.awraqi.data.*
import com.eslam.awraqi.theme.*
import com.eslam.awraqi.util.*

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.filled.KeyboardArrowRight
import java.time.YearMonth
import java.util.Locale
import androidx.work.*
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

@Composable
fun CalendarScreen(lang: String, papers: List<Paper>, onOpenPapers: () -> Unit) {
    var month by remember { mutableStateOf(YearMonth.now()) }
    var selectedDay by remember { mutableStateOf<LocalDate?>(null) }
    val loc = if (lang == "en") Locale.UK else Locale("ar")
    val today = LocalDate.now()
    val byDate = papers.groupBy { it.expiry }
    val monthName = month.atDay(1).format(DateTimeFormatter.ofPattern("MMMM yyyy", loc))
    val weekdays = if (lang == "en") listOf("Su", "Mo", "Tu", "We", "Th", "Fr", "Sa")
    else listOf("ح", "ن", "ث", "ر", "خ", "ج", "س")

    val first = month.atDay(1)
    val startOffset = first.dayOfWeek.value % 7
    val days = month.lengthOfMonth()
    val cells = mutableListOf<LocalDate?>()
    repeat(startOffset) { cells.add(null) }
    for (d in 1..days) cells.add(month.atDay(d))
    while (cells.size % 7 != 0) cells.add(null)

    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { month = month.minusMonths(1) }) { Icon(Icons.Default.KeyboardArrowRight, null, tint = Teal) }
                Text(monthName, fontWeight = FontWeight.ExtraBold, color = Ink, fontSize = 16.sp)
                IconButton(onClick = { month = month.plusMonths(1) }) { Icon(Icons.Default.KeyboardArrowLeft, null, tint = Teal) }
            }
            Text(S.t(lang, "calendarHint"), fontSize = 10.sp, color = Muted)
        }
        item {
            Row(Modifier.fillMaxWidth()) {
                weekdays.forEach { w ->
                    Text(w, modifier = Modifier.weight(1f), fontSize = 10.sp, color = Muted, textAlign = TextAlign.Center)
                }
            }
        }
        items(cells.chunked(7)) { week ->
            Row(Modifier.fillMaxWidth()) {
                week.forEach { day ->
                    Box(Modifier.weight(1f).padding(2.dp), contentAlignment = Alignment.Center) {
                        if (day == null) {
                            Spacer(Modifier.size(38.dp))
                        } else {
                            val has = byDate.containsKey(day.toString())
                            val isToday = day == today
                            val diff = ChronoUnit.DAYS.between(today, day)
                            val bg = when {
                                isToday -> Teal
                                has && diff <= 30 -> Warn.copy(alpha = 0.85f)
                                has -> Gold.copy(alpha = 0.9f)
                                else -> Color.Transparent
                            }
                            val fg = if (isToday || (has && diff <= 30)) Color.White else Ink
                            Box(
                                Modifier.size(38.dp).background(bg, RoundedCornerShape(10.dp)).clickable { selectedDay = day },
                                contentAlignment = Alignment.Center
                            ) {
                                Text("${day.dayOfMonth}", fontSize = 12.sp, color = fg, fontWeight = if (has || isToday) FontWeight.Bold else FontWeight.Normal)
                            }
                        }
                    }
                }
            }
        }
        item {
            val day = selectedDay
            if (day != null) {
                val list = papers.filter { it.expiry == day.toString() }
                Card(
                    colors = CardDefaults.cardColors(containerColor = CardBg),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, CardBorder)
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text(fmtDate(day.toString(), lang), fontWeight = FontWeight.Bold, color = Ink, fontSize = 13.sp)
                        if (list.isEmpty()) Text(S.t(lang, "noPapersInDay"), fontSize = 11.sp, color = Muted)
                        else list.forEach { p ->
                            Text("• " + (p.label.ifBlank { typeLabel(p.type, lang) }), fontSize = 12.sp, color = Ink)
                        }
                    }
                }
            }
        }
        item {
            Text(S.t(lang, "upcoming"), fontWeight = FontWeight.ExtraBold, color = Ink, fontSize = 15.sp)
        }
        items(listOf(30, 60, 90)) { horizon ->
            val list = papers.filter {
                val d = daysLeft(it.expiry)
                d in 0..horizon.toLong()
            }.sortedBy { it.expiry }
            Column(Modifier.fillMaxWidth()) {
                Text(
                    when (horizon) { 30 -> S.t(lang, "next30"); 60 -> S.t(lang, "next60"); else -> S.t(lang, "next90") },
                    fontSize = 12.sp, color = TealDark, fontWeight = FontWeight.Bold
                )
                if (list.isEmpty()) Text(S.t(lang, "noUpcoming"), fontSize = 11.sp, color = Muted)
                else list.forEach { p ->
                    Text(
                        "• " + p.label.ifBlank { typeLabel(p.type, lang) } + " — " + fmtDate(p.expiry, lang),
                        fontSize = 12.sp, color = Ink, modifier = Modifier.padding(vertical = 2.dp)
                    )
                }
            }
        }
        item { FooterCredit(lang) }
    }
}

/* ===================== الإشعارات ===================== */
