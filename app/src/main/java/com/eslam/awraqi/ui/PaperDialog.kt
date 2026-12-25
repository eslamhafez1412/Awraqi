package com.eslam.awraqi.ui

import com.eslam.awraqi.S
import com.eslam.awraqi.data.PAPER_TYPES
import com.eslam.awraqi.data.Paper
import com.eslam.awraqi.data.typeLabel
import com.eslam.awraqi.theme.CardBg
import com.eslam.awraqi.theme.Ink
import com.eslam.awraqi.theme.Muted
import com.eslam.awraqi.theme.OnTeal
import com.eslam.awraqi.theme.Teal
import com.eslam.awraqi.theme.Warn
import com.eslam.awraqi.util.fmtDate

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.runtime.CompositionLocalProvider
import android.content.res.Configuration
import java.util.Locale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.util.UUID

private fun isoToMillis(iso: String): Long? = runCatching {
    LocalDate.parse(iso).atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
}.getOrNull()

private fun millisToIso(ms: Long?): String? = ms?.let {
    Instant.ofEpochMilli(it).atZone(ZoneOffset.UTC).toLocalDate().toString()
}

/**
 * نافذة إضافة/تعديل ورقة. التواريخ بتتاختار من **كالندر** بس (مفيش كتابة يدوية)،
 * وبتتخزن كتاريخ حقيقي (ISO) وبتتعرض بشكل مفهوم للعربي: «20 مايو 2027».
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaperDialog(lang: String, initial: Paper?, onDismiss: () -> Unit, onSave: (Paper) -> Unit) {
    var type by remember { mutableStateOf(initial?.type ?: "nid") }
    var label by remember { mutableStateOf(initial?.label ?: "") }
    var issued by remember { mutableStateOf(initial?.issued ?: "") }
    var expiry by remember { mutableStateOf(initial?.expiry ?: "") }
    var expanded by remember { mutableStateOf(false) }
    var pickerFor by remember { mutableStateOf<String?>(null) } // "issued" | "expiry"
    var error by remember { mutableStateOf<String?>(null) }
    val rtl = LocalLayoutDirection.current == LayoutDirection.Rtl

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CardBg,
        shape = RoundedCornerShape(20.dp),
        title = { Text(S.t(lang, "add"), fontWeight = FontWeight.Bold, color = Ink) },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                Box {
                    OutlinedButton(
                        onClick = { expanded = true },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) { Text(typeLabel(type, lang)) }
                    DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                        PAPER_TYPES.forEach { t ->
                            DropdownMenuItem(
                                text = { Text(if (lang == "en") t.third else t.second) },
                                onClick = { type = t.first; expanded = false }
                            )
                        }
                    }
                }
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(
                    value = label, onValueChange = { label = it },
                    label = { Text(S.t(lang, "label")) }, singleLine = true,
                    modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)
                )
                Spacer(Modifier.height(10.dp))

                DateField(
                    title = S.t(lang, "issued"),
                    iso = issued,
                    lang = lang,
                    onPick = { pickerFor = "issued" }
                )
                Spacer(Modifier.height(10.dp))
                DateField(
                    title = S.t(lang, "expiry"),
                    iso = expiry,
                    lang = lang,
                    onPick = { pickerFor = "expiry" }
                )

                // ملاحظة محايدة (مش خطأ) لو تاريخ الانتهاء في الماضي
                if (expiry.isNotBlank()) {
                    val past = runCatching { LocalDate.parse(expiry) }.getOrNull()
                    if (past != null && past.isBefore(LocalDate.now())) {
                        Spacer(Modifier.height(8.dp))
                        Text(S.t(lang, "pastExpiryNote"), color = Muted, fontSize = 11.sp, lineHeight = 18.sp)
                    }
                }

                error?.let {
                    Spacer(Modifier.height(8.dp))
                    Text(it, color = Warn, fontSize = 12.sp)
                }
            }
        },
        confirmButton = {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                val cancel: @Composable () -> Unit = {
                    TextButton(onClick = onDismiss) { Text(S.t(lang, "cancel"), color = Muted) }
                }
                val saveBtn: @Composable () -> Unit = {
                    Button(
                        onClick = {
                            error = null
                            if (expiry.isBlank()) { error = S.t(lang, "noDate"); return@Button }
                            val e = runCatching { LocalDate.parse(expiry) }.getOrNull()
                            val i = if (issued.isBlank()) null else runCatching { LocalDate.parse(issued) }.getOrNull()
                            if (e == null) { error = S.t(lang, "noDate"); return@Button }
                            if (i != null && !e.isAfter(i)) { error = S.t(lang, "expiryBeforeIssue"); return@Button }
                            onSave(
                                Paper(
                                    id = initial?.id ?: UUID.randomUUID().toString(),
                                    type = type,
                                    label = label.ifBlank { typeLabel(type, lang) },
                                    issued = issued,
                                    expiry = expiry
                                )
                            )
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Teal, contentColor = OnTeal)
                    ) {
                        Text(S.t(lang, "save"), fontWeight = FontWeight.Bold)
                    }
                }
                // الأساسي (حفظ) في جهة البداية: يمين في العربي، شمال في الإنجليزي
                if (rtl) { saveBtn(); Spacer(Modifier.width(2.dp)); cancel() } else { cancel(); saveBtn() }
            }
        }
    )

    // ---- كالندر الاختيار ----
    val target = pickerFor
    if (target != null) {
        val current = if (target == "issued") issued else expiry
        AwraqiCalendarDialog(
            lang = lang,
            initialIso = current,
            onDismiss = { pickerFor = null },
            onPick = { iso ->
                if (target == "issued") issued = iso else expiry = iso
                error = null
                pickerFor = null
            }
        )
    }
}

/** حقل تاريخ للقراءة بس: أي حتة فيه بتفتح الكالندر. */
@Composable
fun DateField(title: String, iso: String, lang: String, onPick: () -> Unit) {
    OutlinedTextField(
        value = if (iso.isBlank()) "" else fmtDate(iso, lang),
        onValueChange = {},
        readOnly = true,
        enabled = false,
        label = { Text(title) },
        placeholder = { Text(S.t(lang, "noDate"), fontSize = 12.sp) },
        trailingIcon = { Icon(Icons.Default.DateRange, null) },
        modifier = Modifier.fillMaxWidth().clickable { onPick() },
        shape = RoundedCornerShape(12.dp),
        colors = androidx.compose.material3.OutlinedTextFieldDefaults.colors(
            disabledTextColor = Ink,
            disabledLabelColor = Muted,
            disabledPlaceholderColor = Muted,
            disabledBorderColor = com.eslam.awraqi.theme.CardBorder,
            disabledTrailingIconColor = Teal
        )
    )
}
