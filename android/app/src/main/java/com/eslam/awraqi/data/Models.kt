package com.eslam.awraqi.data


import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.work.*

val PAPER_TYPES = listOf(
    Triple("nid", "بطاقة رقم قومي", "National ID"),
    Triple("passport", "جواز سفر", "Passport"),
    Triple("license", "رخصة قيادة", "Driving licence"),
    Triple("vehicle", "رخصة سيارة", "Vehicle licence"),
    Triple("birth", "شهادة ميلاد", "Birth certificate"),
    Triple("family", "قيد عائلي", "Family record"),
    Triple("health", "بطاقة صحية", "Health card"),
    Triple("other", "أخرى", "Other")
)
fun typeLabel(id: String, lang: String): String =
    PAPER_TYPES.firstOrNull { it.first == id }?.let { if (lang == "en") it.third else it.second } ?: id

/* ===================== البيانات ===================== */

data class Link(
    val kind: String, val labelAr: String, val labelEn: String,
    val url: String, val verifiedAt: String
) { fun label(l: String) = if (l == "en") labelEn else labelAr }

data class Service(
    val id: String, val category: String,
    val nameAr: String, val nameEn: String,
    val docsAr: List<String>, val docsEn: List<String>,
    val notesAr: List<String>, val notesEn: List<String>,
    val placeAr: String, val placeEn: String,
    val feeStatus: String, val feeAr: String, val feeEn: String,
    val feeNotesAr: List<String>, val feeNotesEn: List<String>,
    val durAr: String, val durEn: String,
    val links: List<Link>, val srcAr: String, val srcEn: String, val srcUrl: String, val updated: String,
    val lastReviewed: String = ""
) {
    fun name(l: String) = if (l == "en") nameEn else nameAr
    fun docs(l: String) = if (l == "en") docsEn else docsAr
    fun notes(l: String) = if (l == "en") notesEn else notesAr
    fun place(l: String) = if (l == "en") placeEn else placeAr
    fun fee(l: String) = if (l == "en") feeEn else feeAr
    fun feeNotes(l: String) = if (l == "en") feeNotesEn else feeNotesAr
    fun duration(l: String) = if (l == "en") durEn else durAr
    fun src(l: String) = if (l == "en") srcEn else srcAr
}

data class Category(val id: String, val nameAr: String, val nameEn: String) {
    fun name(l: String) = if (l == "en") nameEn else nameAr
}

data class Paper(
    val id: String, val type: String, val label: String,
    val issued: String, val expiry: String
)

data class Notice(
    val id: String, val titleAr: String, val titleEn: String,
    val bodyAr: String, val bodyEn: String, val ts: Long, val read: Boolean,
    val paperId: String?
) {
    fun title(l: String) = if (l == "en") titleEn else titleAr
    fun body(l: String) = if (l == "en") bodyEn else bodyAr
}
