package com.eslam.awraqi

import com.eslam.awraqi.util.daysText
import org.junit.Assert.assertEquals
import org.junit.Test

/** قواعد العدّاد العربي: ٠ النهارده · ١ بكرة · ٢ يومين · ٣–١٠ أيام · ١١+ يوم، ونفسها للمنتهية. */
class DaysTextTest {

    @Test
    fun arabicCountdown() {
        assertEquals("تنتهي النهارده", daysText("ar", 0))
        assertEquals("تنتهي بكرة", daysText("ar", 1))
        assertEquals("باقي يومين", daysText("ar", 2))
        assertEquals("باقي 3 أيام", daysText("ar", 3))
        assertEquals("باقي 10 أيام", daysText("ar", 10))
        assertEquals("باقي 11 يوم", daysText("ar", 11))
        assertEquals("باقي 30 يوم", daysText("ar", 30))
    }

    @Test
    fun arabicExpired() {
        assertEquals("انتهت إمبارح", daysText("ar", -1))
        assertEquals("منتهية من يومين", daysText("ar", -2))
        assertEquals("منتهية من 5 أيام", daysText("ar", -5))
        assertEquals("منتهية من 40 يوم", daysText("ar", -40))
    }

    @Test
    fun englishCountdown() {
        assertEquals("Expires today", daysText("en", 0))
        assertEquals("Expires tomorrow", daysText("en", 1))
        assertEquals("2 days left", daysText("en", 2))
        assertEquals("9 days left", daysText("en", 9))
        assertEquals("Expired yesterday", daysText("en", -1))
        assertEquals("Expired 12 days ago", daysText("en", -12))
    }
}
