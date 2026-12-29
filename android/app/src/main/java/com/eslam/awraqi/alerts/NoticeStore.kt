package com.eslam.awraqi.alerts

import com.eslam.awraqi.data.*
import com.eslam.awraqi.storage.*

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.work.*
import com.eslam.awraqi.util.daysText
import org.json.JSONArray
import org.json.JSONObject
import java.time.LocalDate
import java.time.temporal.ChronoUnit

object NoticeStore {
    private const val KEY = "notices"

    fun load(ctx: Context): MutableList<Notice> {
        val raw = Store.prefs(ctx).getString(KEY, null) ?: return mutableListOf()
        // مشفرة AES-GCM زي الأوراق؛ النص الصريح القديم يُقرأ مرة ويُرحَّل عند الحفظ
        val json = if (raw.trimStart().startsWith("[")) raw
            else runCatching { Store.decrypt(raw) }.getOrNull() ?: return mutableListOf()
        val arr = runCatching { JSONArray(json) }.getOrNull() ?: return mutableListOf()
        return (0 until arr.length()).map { i ->
            val o = arr.getJSONObject(i)
            Notice(
                o.getString("id"), o.getString("titleAr"), o.getString("titleEn"),
                o.getString("bodyAr"), o.getString("bodyEn"), o.getLong("ts"),
                o.optBoolean("read", false), if (o.isNull("paperId")) null else o.optString("paperId")
            )
        }.toMutableList()
    }

    fun save(ctx: Context, list: List<Notice>) {
        val arr = JSONArray()
        list.forEach { n ->
            arr.put(
                JSONObject().put("id", n.id).put("titleAr", n.titleAr).put("titleEn", n.titleEn)
                    .put("bodyAr", n.bodyAr).put("bodyEn", n.bodyEn).put("ts", n.ts)
                    .put("read", n.read).put("paperId", n.paperId)
            )
        }
        Store.prefs(ctx).edit().putString(KEY, Store.encrypt(arr.toString())).apply()
    }

    // يولّد الإشعارات من بيانات الجهاز نفسها (مفيش سيرفر ولا إنترنت)
    fun refresh(ctx: Context, papers: List<Paper>): MutableList<Notice> {
        if (Store.loadFailed) return load(ctx)
        val paperIds = papers.map { it.id }.toSet()
        val existing = load(ctx).filter { it.paperId == null || it.paperId in paperIds }
        // أحدث إشعار انتهاء واحد لكل ورقة؛ القديم بعدّادات أيام سابقة يُحذف
        val byId = existing.groupBy { it.paperId ?: it.id }
            .mapValues { (_, v) -> v.maxByOrNull { it.ts }!! }
            .values.associateBy { it.id }.toMutableMap()
        val today = LocalDate.now()
        papers.forEach { p ->
            val expiry = runCatching { LocalDate.parse(p.expiry) }.getOrNull() ?: return@forEach
            val days = ChronoUnit.DAYS.between(today, expiry).toInt()
            val label = p.label.ifBlank { typeLabel(p.type, "ar") }
            val labelEn = p.label.ifBlank { typeLabel(p.type, "en") }
            if (days <= Alerts.DAYS_BEFORE) {
                val id = "exp-${p.id}-$days"
                if (!byId.containsKey(id)) {
                    byId.values.removeAll { it.paperId == p.id }
                    val isExpired = days < 0
                    byId[id] = Notice(
                        id = id,
                        titleAr = if (isExpired) "$label — منتهية" else "$label — قربت تنتهي",
                        titleEn = if (isExpired) "$labelEn — expired" else "$labelEn — expiring soon",
                        bodyAr = daysText("ar", days.toLong()) + if (isExpired) ". جدّدها." else ".",
                        bodyEn = daysText("en", days.toLong()) + if (isExpired) ". Please renew it." else ".",
                        ts = System.currentTimeMillis(), read = false, paperId = p.id
                    )
                }
            }
        }
        val list = byId.values.sortedByDescending { it.ts }.toMutableList()
        save(ctx, list)
        return list
    }
}

/* ===================== الثيم ===================== */
