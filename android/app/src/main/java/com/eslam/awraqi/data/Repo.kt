package com.eslam.awraqi.data


import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.work.*
import org.json.JSONObject

object Repo {
    var services: List<Service> = emptyList()
    var categories: List<Category> = emptyList()

    fun load(ctx: Context) {
        val text = ctx.assets.open("services.json").bufferedReader().use { it.readText() }
        val root = JSONObject(text)
        categories = root.getJSONArray("categories").let { arr ->
            (0 until arr.length()).map { i ->
                val o = arr.getJSONObject(i)
                Category(o.getString("id"), o.getString("nameAr"), o.getString("nameEn"))
            }
        }
        services = root.getJSONArray("services").let { arr ->
            (0 until arr.length()).map { i -> parseService(arr.getJSONObject(i)) }
        }
    }

    private fun strList(o: JSONObject, key: String): List<String> {
        val a = o.optJSONArray(key) ?: return emptyList()
        return (0 until a.length()).map { a.getString(it) }
    }

    private fun parseService(o: JSONObject): Service {
        val fee = o.getJSONObject("fee")
        val dur = o.getJSONObject("duration")
        val src = o.getJSONObject("source")
        val linksArr = o.getJSONArray("links")
        val links = (0 until linksArr.length()).map { i ->
            val l = linksArr.getJSONObject(i)
            Link(
                l.optString("kind"), l.optString("labelAr"), l.optString("labelEn"),
                l.getString("url"), l.optString("verifiedAt")
            )
        }
        return Service(
            id = o.getString("id"),
            category = o.getString("category"),
            nameAr = o.getString("nameAr"), nameEn = o.getString("nameEn"),
            docsAr = strList(o, "documentsAr"), docsEn = strList(o, "documentsEn"),
            notesAr = strList(o, "notesAr"), notesEn = strList(o, "notesEn"),
            placeAr = o.getString("authorityAr"), placeEn = o.getString("authorityEn"),
            feeStatus = fee.getString("status"), feeAr = fee.getString("textAr"), feeEn = fee.getString("textEn"),
            feeNotesAr = strList(fee, "notesAr"), feeNotesEn = strList(fee, "notesEn"),
            durAr = dur.getString("textAr"), durEn = dur.getString("textEn"),
            links = links,
            srcAr = src.getString("labelAr"), srcEn = src.getString("labelEn"),
            srcUrl = src.getString("url"), updated = o.getString("updated"),
            lastReviewed = o.optString("lastReviewed", "")
        )
    }
}

/* ===================== التخزين المشفّر ===================== */
