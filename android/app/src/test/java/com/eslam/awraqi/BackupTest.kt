package com.eslam.awraqi

import com.eslam.awraqi.data.Paper
import com.eslam.awraqi.storage.Backup
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * الدمج هو الجزء اللي ممكن يضيّع بيانات، فهو اللي بيتختبر هنا.
 * التشفير وقراءة/كتابة الملفات بيستخدموا نفس مسار Store (Android Keystore + org.json)
 * ومحتاجين جهاز حقيقي — مفيش محاكاة كاملة لـKeystore في الاختبارات.
 */
class BackupTest {

    private fun paper(id: String, expiry: String = "2027-01-01") =
        Paper(id, "nid", "بطاقة " + id, "2020-01-01", expiry)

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
