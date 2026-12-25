package com.eslam.awraqi.storage

import android.content.Context
import android.net.Uri
import com.eslam.awraqi.data.Paper
import java.io.ByteArrayOutputStream
import java.nio.charset.StandardCharsets
import java.security.SecureRandom
import javax.crypto.AEADBadTagException
import javax.crypto.Cipher
import javax.crypto.SecretKey
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.PBEKeySpec
import javax.crypto.spec.SecretKeySpec

/**
 * نسخة احتياطية حقيقية: الملف بيتقفل بمفتاح الاستعادة (RecoveryKey) مش بمفتاح الجهاز،
 * يعني الملف بيفتح على تليفون تاني، وبعد مسح بيانات التطبيق، وبعد ما التطبيق يتشال ويتنزّل تاني.
 *
 * الصيغة:
 *   MAGIC "AWRAQI-BACKUP-2" (15 بايت)
 *   + kdfId (1 بايت، 1 = PBKDF2-HMAC-SHA256)
 *   + iterations (4 بايت، big-endian)
 *   + saltLen (1 بايت) + salt
 *   + ivLen (1 بايت) + iv
 *   + AES-256-GCM ciphertext (والتاج جوّاه)
 *
 * المفتاح بيتخزّن مشفّر بمفتاح الـKeystore، ومش بيتكتب في أي لوج.
 */
object Backup {
    private val MAGIC = "AWRAQI-BACKUP-2".toByteArray(StandardCharsets.US_ASCII)
    private const val KDF_PBKDF2_SHA256 = 1
    const val DEFAULT_ITERATIONS = 210_000
    const val MIN_PASSPHRASE = 8
    private const val SALT_LEN = 16
    private const val TAG_BITS = 128

    class NotBackupFile : Exception("ده مش ملف نسخة احتياطية من أوراقي")
    class WrongKey : Exception("مفتاح الاستعادة غلط")
    class KeyTooShort : Exception("مفتاح الاستعادة ناقص")

    fun deriveKey(passphrase: CharArray, salt: ByteArray, iterations: Int): SecretKey {
        val spec = PBEKeySpec(passphrase, salt, iterations, 256)
        try {
            val raw = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).encoded
            return SecretKeySpec(raw, "AES")
        } finally {
            spec.clearPassword()
        }
    }

    // سطر لكل ورقة: id \t type \t label \t issued \t expiry (التاب والشرطة والجديد متهرّبين)
    private fun escape(v: String): String = v
        .replace("\\", "\\\\")
        .replace("\t", "\\t")
        .replace("\n", "\\n")
        .replace("\r", "\\r")

    private fun unescape(v: String): String {
        val sb = StringBuilder(v.length)
        var i = 0
        while (i < v.length) {
            val c = v[i]
            if (c == '\\' && i + 1 < v.length) {
                i++
                when (v[i]) {
                    'n' -> sb.append('\n')
                    't' -> sb.append('\t')
                    'r' -> sb.append('\r')
                    '\\' -> sb.append('\\')
                    else -> sb.append(v[i])
                }
            } else {
                sb.append(c)
            }
            i++
        }
        return sb.toString()
    }

    private fun serialize(papers: List<Paper>): ByteArray =
        papers.joinToString("\n") { p ->
            listOf(p.id, p.type, p.label, p.issued, p.expiry).joinToString("\t") { escape(it) }
        }.toByteArray(StandardCharsets.UTF_8)

    private fun deserialize(plain: ByteArray): List<Paper> {
        val text = String(plain, StandardCharsets.UTF_8)
        if (text.isEmpty()) return emptyList()
        return text.split("\n").filter { it.isNotEmpty() }.map { line ->
            val f = line.split("\t")
            if (f.size != 5) throw NotBackupFile()
            Paper(unescape(f[0]), unescape(f[1]), unescape(f[2]), unescape(f[3]), unescape(f[4]))
        }
    }

    fun encode(
        papers: List<Paper>,
        passphrase: CharArray,
        iterations: Int = DEFAULT_ITERATIONS,
        random: SecureRandom = SecureRandom()
    ): ByteArray {
        if (passphrase.size < MIN_PASSPHRASE) throw KeyTooShort()
        val salt = ByteArray(SALT_LEN).also { random.nextBytes(it) }
        val key = deriveKey(passphrase, salt, iterations)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, key)
        val ct = cipher.doFinal(serialize(papers))
        val iv = cipher.iv
        val out = ByteArrayOutputStream()
        out.write(MAGIC)
        out.write(KDF_PBKDF2_SHA256)
        out.write(byteArrayOf(
            (iterations ushr 24).toByte(), (iterations ushr 16).toByte(),
            (iterations ushr 8).toByte(), iterations.toByte()
        ))
        out.write(salt.size)
        out.write(salt)
        out.write(iv.size)
        out.write(iv)
        out.write(ct)
        return out.toByteArray()
    }

    fun decode(bytes: ByteArray, passphrase: CharArray): List<Paper> {
        var at = 0
        fun need(n: Int) {
            if (bytes.size < at + n) throw NotBackupFile()
        }
        need(MAGIC.size)
        if (!bytes.copyOfRange(0, MAGIC.size).contentEquals(MAGIC)) throw NotBackupFile()
        at += MAGIC.size
        need(1)
        val kdf = bytes[at].toInt() and 0xFF
        if (kdf != KDF_PBKDF2_SHA256) throw NotBackupFile()
        at += 1
        need(4)
        val iterations = ((bytes[at].toInt() and 0xFF) shl 24) or
            ((bytes[at + 1].toInt() and 0xFF) shl 16) or
            ((bytes[at + 2].toInt() and 0xFF) shl 8) or
            (bytes[at + 3].toInt() and 0xFF)
        if (iterations < 10_000 || iterations > 2_000_000) throw NotBackupFile()
        at += 4
        need(1)
        val saltLen = bytes[at].toInt() and 0xFF
        at += 1
        need(saltLen)
        val salt = bytes.copyOfRange(at, at + saltLen)
        at += saltLen
        need(1)
        val ivLen = bytes[at].toInt() and 0xFF
        at += 1
        if (ivLen !in 12..16) throw NotBackupFile()
        need(ivLen)
        val iv = bytes.copyOfRange(at, at + ivLen)
        at += ivLen
        val ct = bytes.copyOfRange(at, bytes.size)
        val key = deriveKey(passphrase, salt, iterations)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.DECRYPT_MODE, key, GCMParameterSpec(TAG_BITS, iv))
        val plain = try {
            cipher.doFinal(ct)
        } catch (e: AEADBadTagException) {
            throw WrongKey()
        }
        return deserialize(plain)
    }

    /** بيدمج من غير تكرار ومن غير ضياع: الموجود على الجهاز بيفضل زي ما هو، والناقص بيتضاف. */
    fun merge(existing: List<Paper>, incoming: List<Paper>): List<Paper> {
        val byId = LinkedHashMap<String, Paper>()
        existing.forEach { byId[it.id] = it }
        incoming.forEach { if (!byId.containsKey(it.id)) byId[it.id] = it }
        return byId.values.toList()
    }

    data class ImportResult(val added: Int, val total: Int, val skipped: Int)

    /** تصدير من غير أي سؤال: بيستخدم مفتاح الاستعادة المخزّن على الجهاز. */
    fun exportTo(ctx: Context, uri: Uri, papers: List<Paper>): Int {
        val bytes = encode(papers, Store.recoveryKeyChars(ctx))
        ctx.contentResolver.openOutputStream(uri)?.use { it.write(bytes) }
            ?: throw IllegalStateException("مش قادر يكتب الملف")
        return papers.size
    }

    /** استيراد على أي جهاز: المفتاح بس هو اللي بيفتح الملف. */
    fun importFrom(ctx: Context, uri: Uri, recoveryKey: String): ImportResult {
        val normalized = RecoveryKey.normalize(recoveryKey)
        if (!RecoveryKey.isValid(normalized)) throw KeyTooShort()
        val bytes = ctx.contentResolver.openInputStream(uri)?.use { it.readBytes() }
            ?: throw IllegalStateException("مش قادر يقرا الملف")
        val incoming = decode(bytes, normalized.toCharArray())
        val existing = Store.load(ctx)
        val merged = merge(existing, incoming)
        Store.save(ctx, merged)
        val added = merged.size - existing.size
        return ImportResult(added = added, total = merged.size, skipped = incoming.size - added)
    }
}
