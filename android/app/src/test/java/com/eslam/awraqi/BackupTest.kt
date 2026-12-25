package com.eslam.awraqi

import com.eslam.awraqi.data.Paper
import com.eslam.awraqi.storage.Backup
import com.eslam.awraqi.storage.RecoveryKey
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test

/**
 * النسخة الاحتياطية الحقيقية: الملف بيتقفل بمفتاح الاستعادة، مش بمفتاح الجهاز.
 * الاختبارات دي بتشتغل من غير أي Keystore — وده بالظبط الإثبات:
 * `Backup.encode` و`Backup.decode` مش بياخدوا مفتاح جهاز خالص، فملف بيتعمل في سياق
 * وينفتح في سياق تاني بمفتاح الاستعادة بس (جهاز تاني، أو بعد مسح بيانات التطبيق).
 */
class BackupTest {

    private fun paper(id: String, expiry: String = "2027-01-01") =
        Paper(id, "nid", "بطاقة " + id, "2020-01-01", expiry)

    private fun keyChars(key: String) = RecoveryKey.normalize(key).toCharArray()

    // ---------- مفتاح الاستعادة ----------

    @Test
    fun recoveryKeyIsLongRandomAndValid() {
        val a = RecoveryKey.generate()
        val b = RecoveryKey.generate()
        assertEquals(RecoveryKey.LENGTH, a.length)
        assertTrue(RecoveryKey.isValid(a))
        assertNotEquals(a, b)
        assertEquals(RecoveryKey.LENGTH, RecoveryKey.normalize(a).length)
        assertTrue(RecoveryKey.grouped(a).contains("-"))
    }

    @Test
    fun keyInputIsForgiving() {
        val key = RecoveryKey.generate()
        val grouped = RecoveryKey.grouped(key).lowercase()
        val messy = " " + grouped.replace("-", " ") + " "
        assertEquals(key, RecoveryKey.normalize(messy))
        assertTrue(RecoveryKey.isValid(messy))
    }

    // ---------- النسخة الاحتياطية ----------

    @Test
    fun backupMadeInOneKeyContextOpensInAnother() {
        val papers = listOf(paper("a"), paper("b", "2028-05-05"))
        // "جهاز أول": عنده مفتاح استعادة، وبيصدّر. مفيش أي مفتاح Keystore داخل العملية.
        val deviceOneKey = RecoveryKey.generate()
        val file = Backup.encode(papers, keyChars(deviceOneKey))

        // "جهاز تاني": عنده Keystore مختلف تمامًا، ومعاه مفتاح الاستعادة بس.
        // لو الملف كان مربوط بمفتاح الجهاز زي النسخة القديمة، كان لازم يفشل هنا.
        val restored = Backup.decode(file, keyChars(RecoveryKey.grouped(deviceOneKey).lowercase()))
        assertEquals(listOf("a", "b"), restored.map { it.id })
        assertEquals("2028-05-05", restored.first { it.id == "b" }.expiry)
        assertEquals(papers.map { it.label }, restored.map { it.label })

        // ومفتاح استعادة تاني (جهاز تالت) مش بيفتح الملف ده.
        val otherKey = RecoveryKey.generate()
        try {
            Backup.decode(file, keyChars(otherKey))
            fail("ملف اتفتح بمفتاح غلط")
        } catch (expected: Backup.WrongKey) {
            // تمام
        }
    }

    @Test
    fun headerCarriesSaltAndIterations() {
        val file = Backup.encode(listOf(paper("a")), keyChars(RecoveryKey.generate()))
        val magic = "AWRAQI-BACKUP-2"
        assertEquals(magic, String(file.copyOfRange(0, magic.length), Charsets.US_ASCII))
        var at = magic.length
        assertEquals(1, file[at].toInt()) // PBKDF2-HMAC-SHA256
        at += 1
        val iterations = ((file[at].toInt() and 0xFF) shl 24) or
            ((file[at + 1].toInt() and 0xFF) shl 16) or
            ((file[at + 2].toInt() and 0xFF) shl 8) or
            (file[at + 3].toInt() and 0xFF)
        assertEquals(Backup.DEFAULT_ITERATIONS, iterations)
        assertTrue("iterations عالية", iterations >= 200_000)
        at += 4
        assertEquals(16, file[at].toInt()) // طول الـsalt
    }

    @Test
    fun everyFileGetsItsOwnSalt() {
        val key = keyChars(RecoveryKey.generate())
        val one = Backup.encode(listOf(paper("a")), key)
        val two = Backup.encode(listOf(paper("a")), key)
        assertNotEquals(one.toList(), two.toList())
        assertEquals(listOf("a"), Backup.decode(one, key).map { it.id })
        assertEquals(listOf("a"), Backup.decode(two, key).map { it.id })
    }

    @Test(expected = Backup.WrongKey::class)
    fun wrongKeyIsRejected() {
        val file = Backup.encode(listOf(paper("a")), keyChars(RecoveryKey.generate()))
        Backup.decode(file, keyChars(RecoveryKey.generate()))
    }

    @Test(expected = Backup.NotBackupFile::class)
    fun randomBytesAreNotABackupFile() {
        Backup.decode(ByteArray(64) { 3 }, keyChars(RecoveryKey.generate()))
    }

    @Test(expected = Backup.KeyTooShort::class)
    fun shortKeyIsRefused() {
        Backup.encode(listOf(paper("a")), "1234".toCharArray())
    }

    @Test
    fun incompleteKeyIsNotValid() {
        assertTrue(!RecoveryKey.isValid(""))
        assertTrue(!RecoveryKey.isValid("ABC-DEF"))
    }

    // ---------- الدمج ----------

    @Test
    fun mergeAddsMissingAndKeepsExisting() {
        val existing = listOf(paper("a", "2027-01-01"), paper("b", "2027-02-02"))
        val incoming = listOf(paper("b", "2099-12-31"), paper("c", "2027-03-03"))
        val merged = Backup.merge(existing, incoming)
        assertEquals(3, merged.size)
        assertEquals(listOf("a", "b", "c"), merged.map { it.id })
        assertEquals("2027-02-02", merged.first { it.id == "b" }.expiry)
    }

    @Test
    fun mergingSameBackupTwiceAddsNothing() {
        val incoming = listOf(paper("a"), paper("b"))
        val first = Backup.merge(emptyList(), incoming)
        val second = Backup.merge(first, incoming)
        assertEquals(2, first.size)
        assertEquals(2, second.size)
    }

    @Test
    fun mergeNeverLosesAnExistingPaper() {
        val existing = listOf(paper("a"), paper("b"), paper("c"))
        val merged = Backup.merge(existing, listOf(paper("x")))
        assertEquals(4, merged.size)
        assertEquals(setOf("a", "b", "c", "x"), merged.map { it.id }.toSet())
    }
}
