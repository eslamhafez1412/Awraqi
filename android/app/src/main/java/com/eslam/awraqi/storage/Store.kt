package com.eslam.awraqi.storage

import com.eslam.awraqi.data.*

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.work.*
import org.json.JSONArray
import org.json.JSONObject
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

object Store {
    private const val PREF = "awraqi"
    private const val KEY_PAPERS = "papers"
    private const val KEY_LANG = "lang"
    private const val KEY_RECOVERY = "recovery_key"
    private const val ALIAS = "awraqi_papers_key"

    /** true لو فشل فك تشفير الأوراق المحفوظة؛ البيانات المشفرة لا تُمسح والحفظ ممنوع. */
    @Volatile var loadFailed: Boolean = false
        private set

    private fun key(): SecretKey {
        val ks = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        (ks.getEntry(ALIAS, null) as? KeyStore.SecretKeyEntry)?.let { return it.secretKey }
        val gen = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore")
        gen.init(
            KeyGenParameterSpec.Builder(ALIAS, KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT)
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .setKeySize(256)
                .build()
        )
        return gen.generateKey()
    }

    internal fun encrypt(plain: String): String {
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, key())
        val ct = cipher.doFinal(plain.toByteArray())
        return Base64.encodeToString(cipher.iv, Base64.NO_WRAP) + ":" + Base64.encodeToString(ct, Base64.NO_WRAP)
    }

    internal fun decrypt(payload: String): String {
        val parts = payload.split(":")
        require(parts.size == 2) { "malformed encrypted payload" }
        val iv = Base64.decode(parts[0], Base64.NO_WRAP)
        val ct = Base64.decode(parts[1], Base64.NO_WRAP)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.DECRYPT_MODE, key(), GCMParameterSpec(128, iv))
        return String(cipher.doFinal(ct))
    }

    /**
     * مفتاح الاستعادة: 32 بايت عشوائية، بيتولّد أول مرة، وبيتخزّن مشفّر بمفتاح الـKeystore.
     * بيتعرض للمستخدم بصيغة مجموعات من ٤ حروف.
     */
    fun recoveryKey(ctx: Context): String {
        val p = prefs(ctx)
        val stored = p.getString(KEY_RECOVERY, null)
        if (stored != null) {
            val plain = runCatching { decrypt(stored) }.getOrNull()
            if (!plain.isNullOrBlank()) return RecoveryKey.grouped(plain)
            // مفتاح محفوظ لا يُفك: لا نولّد بديلًا فوقه بصمت أبدًا
            throw IllegalStateException("recovery key could not be decrypted")
        }
        val fresh = RecoveryKey.generate()
        p.edit().putString(KEY_RECOVERY, encrypt(fresh)).apply()
        return RecoveryKey.grouped(fresh)
    }

    internal fun recoveryKeyChars(ctx: Context): CharArray =
        RecoveryKey.normalize(recoveryKey(ctx)).toCharArray()

    fun prefs(ctx: Context) = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE)

    fun lang(ctx: Context): String = prefs(ctx).getString(KEY_LANG, "ar") ?: "ar"
    fun agreed(ctx: Context): Boolean = prefs(ctx).getBoolean("agreed", false)
    fun setAgreed(ctx: Context, v: Boolean) = prefs(ctx).edit().putBoolean("agreed", v).apply()
    fun setLang(ctx: Context, l: String) = prefs(ctx).edit().putString(KEY_LANG, l).apply()

    /** 0 = حسب النظام (الافتراضي) · 1 = فاتح · 2 = ليلي */
    fun themeMode(ctx: Context): Int = prefs(ctx).getInt("theme_mode", 0)
    fun setThemeMode(ctx: Context, m: Int) = prefs(ctx).edit().putInt("theme_mode", m).apply()

    fun load(ctx: Context): MutableList<Paper> {
        val raw = prefs(ctx).getString(KEY_PAPERS, null)
        if (raw == null) { loadFailed = false; return mutableListOf() }
        return try {
            val arr = JSONArray(decrypt(raw))
            val list = (0 until arr.length()).map { i ->
                val o = arr.getJSONObject(i)
                Paper(
                    o.getString("id"), o.getString("type"), o.optString("label"),
                    o.optString("issued"), o.getString("expiry")
                )
            }.toMutableList()
            loadFailed = false
            list
        } catch (e: Exception) {
            // فشل فك التشفير/التحليل: البيانات المشفرة تفضل مكانها، والحفظ ممنوع
            loadFailed = true
            mutableListOf()
        }
    }

    fun save(ctx: Context, list: List<Paper>) {
        check(!loadFailed) { "papers could not be decrypted; refusing to overwrite encrypted data" }
        val arr = JSONArray()
        list.forEach { p ->
            arr.put(
                JSONObject()
                    .put("id", p.id).put("type", p.type).put("label", p.label)
                    .put("issued", p.issued).put("expiry", p.expiry)
            )
        }
        prefs(ctx).edit().putString(KEY_PAPERS, encrypt(arr.toString())).apply()
    }
}

/* ===================== التنبيهات ===================== */
