package com.eslam.awraqi.util


import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import java.util.Locale
import androidx.work.*
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

fun daysLeft(expiry: String): Long = runCatching {
    ChronoUnit.DAYS.between(LocalDate.now(), LocalDate.parse(expiry))
}.getOrDefault(0)

/** "2010-05-10" → "10-05-2010" (الشكل اللي المستخدم بيكتبه). فاضي لو مش تاريخ صحيح. */
fun isoToDayFirst(iso: String): String = runCatching {
    LocalDate.parse(iso).format(DateTimeFormatter.ofPattern("dd-MM-uuuu"))
}.getOrDefault("")

/** "10-05-2010" → "2010-05-10" (الشكل المخزّن). null لو التاريخ غلط أو الشكل مش يوم-شهر-سنة. */
fun dayFirstToIso(text: String): String? {
    val t = text.trim()
    if (!Regex("""^\d{2}-\d{2}-\d{4}$""").matches(t)) return null
    return runCatching {
        LocalDate.parse(t, DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(java.time.format.ResolverStyle.STRICT))
            .format(DateTimeFormatter.ISO_LOCAL_DATE)
    }.getOrNull()
}

/** بيعرف لو المستخدم كتب السنة الأول (2027-05-20) عشان نقول له بالظبط إيه الغلط. */
fun looksYearFirst(text: String): Boolean = Regex("""^\d{4}-\d{2}-\d{2}$""").matches(text.trim())

/**
 * نص العدّاد بالقواعد العربية الصح:
 * ٠ النهارده · ١ بكرة · ٢ يومين · ٣–١٠ أيام · ١١+ يوم. ونفس الشيء للمنتهية.
 */
fun daysText(lang: String, days: Long): String {
    val s = com.eslam.awraqi.S
    return when {
        days == 0L -> s.t(lang, "expiresToday")
        days == 1L -> s.t(lang, "expiresTomorrow")
        days == 2L -> s.t(lang, "daysDual")
        days in 3L..10L -> s.t(lang, "daysFew", days.toInt())
        days > 10L -> s.t(lang, "days", days.toInt())
        days == -1L -> s.t(lang, "expiredYesterday")
        days == -2L -> s.t(lang, "expiredDual")
        days in -10L..-3L -> s.t(lang, "expiredFew", (-days).toInt())
        else -> s.t(lang, "expired", (-days).toInt())
    }
}

fun fmtDate(iso: String, lang: String): String = runCatching {
    LocalDate.parse(iso).format(
        DateTimeFormatter.ofPattern(if (lang == "en") "d MMM yyyy" else "d MMMM yyyy", if (lang == "en") Locale.UK else Locale("ar"))
    )
}.getOrDefault(iso)

fun normalize(s: String): String = s.lowercase()
    .replace(Regex("[\\u064B-\\u0652\\u0670\\u0640]"), "")
    .replace("أ", "ا").replace("إ", "ا").replace("آ", "ا")
    .replace("ى", "ي").replace("ة", "ه")

fun openUrl(ctx: Context, url: String) {
    runCatching { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
}

/* ===================== الهيدر ===================== */
