package com.eslam.awraqi.alerts

import com.eslam.awraqi.data.*
import com.eslam.awraqi.storage.*

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.work.*
import org.json.JSONArray
import org.json.JSONObject
import java.time.LocalDate
import java.time.temporal.ChronoUnit

object NoticeStore {
    private const val KEY = "notices"

    fun load(ctx: Context): MutableList<Notice> {
        val raw = Store.prefs(ctx).getString(KEY, null) ?: return mutableListOf()
        val arr = runCatching { JSONArray(raw) }.getOrNull() ?: return mutableListOf()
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
        Store.prefs(ctx).edit().putString(KEY, arr.toString()).apply()
    }

    // يولّد الإشعارات من بيانات الجهاز نفسها (مفيش سيرفر ولا إنترنت)
    fun refresh(ctx: Context, papers: List<Paper>): MutableList<Notice> {
        val existing = load(ctx)
        val byId = existing.associateBy { it.id }.toMutableMap()
        val today = LocalDate.now()
        papers.forEach { p ->
            val expiry = runCatching { LocalDate.parse(p.expiry) }.getOrNull() ?: return@forEach
            val days = ChronoUnit.DAYS.between(today, expiry).toInt()
            val label = typeLabel(p.type, "ar")
            val labelEn = typeLabel(p.type, "en")
            if (days <= Alerts.DAYS_BEFORE) {
                val id = "exp-${p.id}-$days"
                if (!byId.containsKey(id)) {
                    val isExpired = days < 0
                    byId[id] = Notice(
                        id = id,
                        titleAr = if (isExpired) "$label — منتهية" else "$label — قربت تنتهي",
                        titleEn = if (isExpired) "$labelEn — expired" else "$labelEn — expiring soon",
                        bodyAr = if (isExpired) "منتهية من ${-days} يوم. جدّدها." else "باقي $days يوم على الانتهاء.",
                        bodyEn = if (isExpired) "Expired ${-days} days ago. Renew it." else "$days days left before expiry.",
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
