package com.eslam.awraqi.ui

import com.eslam.awraqi.S
import com.eslam.awraqi.theme.CardBg
import com.eslam.awraqi.theme.CardBorder
import com.eslam.awraqi.theme.Ink
import com.eslam.awraqi.theme.Muted
import com.eslam.awraqi.theme.OnTeal
import com.eslam.awraqi.theme.Teal

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import java.time.LocalDate
import java.time.YearMonth

private val AR_MONTHS = listOf(
    "يناير", "فبراير", "مارس", "أبريل", "مايو", "يونيو",
    "يوليو", "أغسطس", "سبتمبر", "أكتوبر", "نوفمبر", "ديسمبر"
)
private val EN_MONTHS = listOf(
    "January", "February", "March", "April", "May", "June",
    "July", "August", "September", "October", "November", "December"
)
// الأسبوع يبدأ بالأحد
private val AR_DAYS = listOf("أحد", "اثن", "ثلا", "أرب", "خمي", "جمع", "سبت")
private val EN_DAYS = listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")

/**
 * كالندر عربي/إنجليزي بنكتبه إحنا، مش معتمد على لغة الجهاز:
 * أسماء الشهور والأيام بلغة التطبيق، والاتجاه RTL/LTR حسب اللغة، والأرقام غربية.
 */
@Composable
fun AwraqiCalendar(
    lang: String,
    yearMonth: YearMonth,
    selectedIso: String,
    todayIso: String,
    onPrev: () -> Unit,
    onNext: () -> Unit,
    onSelect: (String) -> Unit
) {
    val months = if (lang == "en") EN_MONTHS else AR_MONTHS
    val days = if (lang == "en") EN_DAYS else AR_DAYS
    Column(Modifier.fillMaxWidth().padding(16.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onPrev) {
                Icon(Icons.Default.KeyboardArrowRight, null, tint = Muted)
            }
            Text(
                months[yearMonth.monthValue - 1] + " " + yearMonth.year,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center,
                fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Ink
            )
            IconButton(onClick = onNext) {
                Icon(Icons.Default.KeyboardArrowLeft, null, tint = Muted)
            }
        }
        Spacer(Modifier.height(6.dp))
        Row(Modifier.fillMaxWidth()) {
            days.forEach { d ->
                Text(
                    d, modifier = Modifier.weight(1f), textAlign = TextAlign.Center,
                    fontSize = 11.sp, color = Muted, fontWeight = FontWeight.Bold
                )
            }
        }
        Spacer(Modifier.height(6.dp))
        val first = yearMonth.atDay(1)
        val offset = first.dayOfWeek.value % 7 // الأحد = 0
        val len = yearMonth.lengthOfMonth()
        var day = 1
        var row = 0
        while (day <= len) {
            Row(Modifier.fillMaxWidth()) {
                for (col in 0..6) {
                    val cellDay = row * 7 + col - offset + 1
                    if (cellDay in 1..len) {
                        val iso = yearMonth.atDay(cellDay).toString()
                        val isSel = iso == selectedIso
                        val isToday = iso == todayIso
                        Box(
                            Modifier.weight(1f).aspectRatio(1f).padding(2.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                Modifier
                                    .size(34.dp)
                                    .background(if (isSel) Teal else androidx.compose.ui.graphics.Color.Transparent, CircleShape)
                                    .then(
                                        if (isToday && !isSel) Modifier.border(1.dp, Teal, CircleShape)
                                        else Modifier
                                    )
                                    .clickable { onSelect(iso) },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    cellDay.toString(),
                                    fontSize = 13.sp,
                                    color = if (isSel) OnTeal else Ink,
                                    fontWeight = if (isSel || isToday) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        }
                    } else {
                        Spacer(Modifier.weight(1f).aspectRatio(1f))
                    }
                }
            }
            row++
            day = row * 7 - offset + 1
        }
        Spacer(Modifier.height(4.dp))
    }
}

/** نافذة الكالندر: بتفتح على شهر التاريخ الحالي (أو النهارده)، وترجع ISO. */
@Composable
fun AwraqiCalendarDialog(
    lang: String,
    initialIso: String,
    onDismiss: () -> Unit,
    onPick: (String) -> Unit
) {
    val start = runCatching { LocalDate.parse(initialIso) }.getOrNull() ?: LocalDate.now()
    var month by remember { mutableStateOf(YearMonth.from(start)) }
    var selected by remember { mutableStateOf(if (initialIso.isBlank()) "" else initialIso) }
    val today = LocalDate.now().toString()

    Dialog(onDismissRequest = onDismiss) {
        Surface(shape = RoundedCornerShape(20.dp), color = CardBg, border = androidx.compose.foundation.BorderStroke(1.dp, CardBorder)) {
            Column {
                AwraqiCalendar(
                    lang = lang,
                    yearMonth = month,
                    selectedIso = selected,
                    todayIso = today,
                    onPrev = { month = month.minusMonths(1) },
                    onNext = { month = month.plusMonths(1) },
                    onSelect = { selected = it }
                )
                Row(Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, bottom = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { onPick(selected) },
                        enabled = selected.isNotBlank(),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Teal, contentColor = OnTeal)
                    ) { Text(S.t(lang, "save"), fontWeight = FontWeight.Bold) }
                    TextButton(onClick = onDismiss) { Text(S.t(lang, "cancel"), color = Muted) }
                }
            }
        }
    }
}
