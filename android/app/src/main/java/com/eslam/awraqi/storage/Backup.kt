package com.eslam.awraqi.storage

import android.content.Context
import android.net.Uri
import com.eslam.awraqi.data.Paper
import org.json.JSONArray
import org.json.JSONObject
import java.nio.charset.StandardCharsets
import javax.crypto.Cipher
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

/**
 * نسخة احتياطية مشفّرة من الأوراق: ملف واحد يختار المستخدم مكانه.
 * نفس مفتاح التطبيق (AES-256-GCM من Android Keystore) — يعني الملف مفتوحوش حد غير الجهاز.
 *
 * الصيغة: MAGIC (16 بايت ASCII) + طول الـIV (بايت واحد) + IV + ciphertext
 */
object Backup {
    private val MAGIC = "AWRAQI-BACKUP-1".toByteArray(StandardCharsets.US_ASCII)
    private const val TAG_BITS = 128

    fun encode(papers: List<Paper>, key: SecretKey): ByteArray {
        val arr = JSONArray()
        papers.forEach { p ->
            val o = JSONObject()
            o.put("id", p.id)
            o.put("type", p.type)
            o.put("label", p.label)
            o.put("issued", p.issued)
            o.put("expiry", p.expiry)
            arr.put(o)
        }
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, key)
        val ct = cipher.doFinal(arr.toString().toByteArray(StandardCharsets.UTF_8))
        val iv = cipher.iv
        return MAGIC + byteArrayOf(iv.size.toByte()) + iv + ct
    }

    fun decode(bytes: ByteArray, key: SecretKey): List<Paper> {
        require(bytes.size > MAGIC.size + 1) { "ملف صغير أو مش نسخة أوراقي" }
        val magic = bytes.copyOfRange(0, MAGIC.size)
        require(magic.contentEquals(MAGIC)) { "ده مش ملف نسخة احتياطية من أوراقي" }
        val ivLen = bytes[MAGIC.size].toInt() and 0xFF
        require(ivLen in 12..16) { "ملف تالف" }
        val iv = bytes.copyOfRange(MAGIC.size + 1, MAGIC.size + 1 + ivLen)
        val ct = bytes.copyOfRange(MAGIC.size + 1 + ivLen, bytes.size)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.DECRYPT_MODE, key, GCMParameterSpec(TAG_BITS, iv))
        val plain = String(cipher.doFinal(ct), StandardCharsets.UTF_8)
        val arr = JSONArray(plain)
        return (0 until arr.length()).map { i ->
            val o = arr.getJSONObject(i)
            Paper(
                o.getString("id"), o.getString("type"), o.optString("label"),
                o.optString("issued"), o.getString("expiry")
            )
        }
    }

    /** بيدمج من غير تكرار ومن غير ضياع: الموجود على الجهاز بيفضل زي ما هو، والناقص بيتضاف. */
    fun merge(existing: List<Paper>, incoming: List<Paper>): List<Paper> {
        val byId = LinkedHashMap<String, Paper>()
        existing.forEach { byId[it.id] = it }
        incoming.forEach { if (!byId.containsKey(it.id)) byId[it.id] = it }
        return byId.values.toList()
    }

    data class ImportResult(val added: Int, val total: Int, val skipped: Int)

    fun exportTo(ctx: Context, uri: Uri, papers: List<Paper>): Int {
        val bytes = encode(papers, Store.backupKey())
        ctx.contentResolver.openOutputStream(uri)?.use { it.write(bytes) }
            ?: throw IllegalStateException("مش قادر يكتب الملف")
        return papers.size
    }

    fun importFrom(ctx: Context, uri: Uri): ImportResult {
        val bytes = ctx.contentResolver.openInputStream(uri)?.use { it.readBytes() }
            ?: throw IllegalStateException("مش قادر يقرا الملف")
        val incoming = decode(bytes, Store.backupKey())
        val existing = Store.load(ctx)
        val merged = merge(existing, incoming)
        Store.save(ctx, merged)
        return ImportResult(added = merged.size - existing.size, total = merged.size, skipped = incoming.size - (merged.size - existing.size))
    }
}
