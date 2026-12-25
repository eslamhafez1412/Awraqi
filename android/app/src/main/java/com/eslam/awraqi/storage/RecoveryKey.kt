package com.eslam.awraqi.storage

import java.security.SecureRandom

/**
 * مفتاح الاستعادة: 32 بايت عشوائية من مولّد آمن، بيتعرض كـ52 حرف (Crockford Base32) في مجموعات.
 * المفتاح ده هو اللي بيقفل ملف النسخة الاحتياطية، فبيفتح على أي تليفون.
 * بيتخزّن مشفّر بمفتاح الـKeystore (شوف Store.recoveryKey) — مش نص صريح في التفضيلات.
 */
object RecoveryKey {
    private const val ALPHABET = "0123456789ABCDEFGHJKMNPQRSTVWXYZ"
    const val BYTES = 32
    const val LENGTH = 52 // 32 بايت × 8 ÷ 5 = 51.2 → 52 حرف

    fun generate(random: SecureRandom = SecureRandom()): String {
        val bytes = ByteArray(BYTES)
        random.nextBytes(bytes)
        return encode(bytes)
    }

    fun encode(bytes: ByteArray): String {
        val sb = StringBuilder()
        var buffer = 0
        var bits = 0
        for (b in bytes) {
            buffer = (buffer shl 8) or (b.toInt() and 0xFF)
            bits += 8
            while (bits >= 5) {
                bits -= 5
                sb.append(ALPHABET[(buffer ushr bits) and 0x1F])
            }
        }
        if (bits > 0) sb.append(ALPHABET[(buffer shl (5 - bits)) and 0x1F])
        return sb.toString()
    }

    /** بيقبل المفتاح بالشرطات أو من غيرها، بحروف كبيرة أو صغيرة، وبيرجّع الصيغة القياسية. */
    fun normalize(input: String): String = buildString {
        input.uppercase().forEach { c ->
            when {
                c.isWhitespace() || c == '-' || c == '_' -> {}
                c == 'I' || c == 'L' -> append('1')
                c == 'O' -> append('0')
                else -> append(c)
            }
        }
    }

    fun isValid(input: String): Boolean {
        val s = normalize(input)
        return s.length == LENGTH && s.all { it in ALPHABET }
    }

    /** الصيغة اللي بتتعرض للمستخدم: مجموعات من ٤ حروف. */
    fun grouped(input: String): String = normalize(input).chunked(4).joinToString("-")
}
