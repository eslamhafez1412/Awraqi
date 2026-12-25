package com.eslam.awraqi

import com.eslam.awraqi.theme.AwraqiTheme
import com.eslam.awraqi.ui.PapersScreen
import com.eslam.awraqi.ui.ServicesScreen
import com.eslam.awraqi.ui.DetailScreen
import com.eslam.awraqi.ui.PaperDialog
import androidx.compose.material3.Surface
import androidx.compose.ui.graphics.Color
import com.eslam.awraqi.ui.SettingsScreen
import com.eslam.awraqi.ui.CalendarScreen
import com.eslam.awraqi.ui.NotificationsScreen
import com.eslam.awraqi.ui.PrivacyScreen
import com.eslam.awraqi.data.Notice

import android.Manifest
import android.app.Application
import android.app.NotificationManager
import android.graphics.Bitmap
import android.graphics.Canvas
import android.os.Looper
import android.view.View
import androidx.activity.ComponentActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import androidx.test.core.app.ApplicationProvider
import com.eslam.awraqi.alerts.notificationsAllowed
import com.eslam.awraqi.data.Repo
import java.io.File

/**
 * بيرسم شاشة في bitmap عشان نتأكد بعيننا إن الشكل سليم.
 * ملاحظة: ده مش اختبار قبول، ده أداة معاينة.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [33], qualifiers = "w411dp-h891dp")
class RenderShotTest {

    // مفتاح وهمي للرندر بس — مش مفتاح حد، ومش بيتخزّن في أي مكان.
    private val STUB_KEY = com.eslam.awraqi.storage.RecoveryKey.grouped(
        com.eslam.awraqi.storage.RecoveryKey.encode(ByteArray(32) { 0x2A })
    )

    @Before
    fun loadData() {
        Repo.load(ApplicationProvider.getApplicationContext())
        println("RENDER services=${Repo.services.size}")
    }

    private fun render(name: String, rtl: Boolean = true, w: Int = 540, h: Int = 1200, content: @Composable () -> Unit) {
        val activity = Robolectric.buildActivity(ComponentActivity::class.java).setup().get()
        val view = ComposeView(activity)
        activity.setContentView(view)
        view.setContent {
            CompositionLocalProvider(
                LocalLayoutDirection provides if (rtl) LayoutDirection.Rtl else LayoutDirection.Ltr
            ) {
                AwraqiTheme {
                    Surface(color = com.eslam.awraqi.theme.Cream) { content() }
                }
            }
        }
        repeat(6) { Shadows.shadowOf(Looper.getMainLooper()).idle() }
        view.measure(
            View.MeasureSpec.makeMeasureSpec(w, View.MeasureSpec.EXACTLY),
            View.MeasureSpec.makeMeasureSpec(h, View.MeasureSpec.EXACTLY)
        )
        view.layout(0, 0, w, h)
        repeat(3) { Shadows.shadowOf(Looper.getMainLooper()).idle() }
        val bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)
        canvas.drawColor(0xFFF6F4EF.toInt())
        view.draw(canvas)
        val out = File("/tmp/shots")
        out.mkdirs()
        File(out, "$name.png").outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) }
        println("WROTE /tmp/shots/$name.png")
    }

    @Test
    fun settingsAr() = render("settings-ar", rtl = true) { SettingsScreen("ar", {}, {}, recoveryKeyOverride = STUB_KEY) }

    @Test
    fun papersEmptyAr() = render("papers-ar", rtl = true) { PapersScreen("ar", emptyList(), {}, {}, {}, {}) }

    @Test
    fun settingsArFull() = render("settings-ar-full", rtl = true, h = 1500) { SettingsScreen("ar", {}, {}) }

    /** نفس الشاشة والتنبيهات شغالة: السويتش ON، الكارت عادي، النص «التنبيهات شغالة» */
    @Test
    fun settingsAlertsOn() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        Shadows.shadowOf(app).grantPermissions(Manifest.permission.POST_NOTIFICATIONS)
        Shadows.shadowOf(app.getSystemService(NotificationManager::class.java)).setNotificationsEnabled(true)
        println("RENDER allowed=" + notificationsAllowed(app))
        render("settings-ar-alerts-on", rtl = true, h = 900) { SettingsScreen("ar", {}, {}) }
    }


    // ---------- RTL: الشاشات الأساسية ----------

    @Test
    fun servicesAr() = render("services-ar", rtl = true, h = 1200) { ServicesScreen("ar") {} }

    @Test
    fun detailAr() {
        val svc = Repo.services.firstOrNull { it.category == "passport" } ?: Repo.services.first()
        render("detail-ar", rtl = true, h = 1900) { DetailScreen(svc, "ar") {} }
    }

    @Test
    fun detailUnknownFeeAr() {
        val svc = Repo.services.firstOrNull { it.id == "nid-renew" } ?: Repo.services.first()
        render("detail-unknown-fee-ar", rtl = true, h = 1900) { DetailScreen(svc, "ar") {} }
    }

    @Test
    fun detailTrafficFeeLinkAr() {
        val svc = Repo.services.firstOrNull { it.id == "license-lost" } ?: Repo.services.first()
        render("detail-traffic-fee-link-ar", rtl = true, h = 1900) { DetailScreen(svc, "ar") {} }
    }

    @Test
    fun addPaperDialogAr() = renderDialog("dialog-add-paper-ar") { PaperDialog("ar", null, {}, {}) }

    @Test
    fun servicesEn() = render("services-en", rtl = false, h = 1200) { ServicesScreen("en") {} }

    // ---------- الوضع الليلي ----------

    @Test
    fun nightSettingsAr() {
        RuntimeEnvironment.setQualifiers("+night")
        render("night-settings-ar", rtl = true, h = 1500) { SettingsScreen("ar", {}, {}) }
    }

    @Test
    fun nightPapersAr() {
        RuntimeEnvironment.setQualifiers("+night")
        render("night-papers-ar", rtl = true, h = 1200) { PapersScreen("ar", emptyList(), {}, {}, {}, {}) }
    }


    @Test
    fun nightServicesAr() {
        RuntimeEnvironment.setQualifiers("+night")
        render("night-services-ar", rtl = true, h = 1200) { ServicesScreen("ar") {} }
    }

    @Test
    fun nightDetailAr() {
        RuntimeEnvironment.setQualifiers("+night")
        val svc = Repo.services.firstOrNull { it.category == "passport" } ?: Repo.services.first()
        render("night-detail-ar", rtl = true, h = 1900) { DetailScreen(svc, "ar") {} }
    }

    @Test
    fun nightDialogAr() {
        RuntimeEnvironment.setQualifiers("+night")
        render("night-dialog-add-paper-ar", rtl = true, h = 1000) {
            Surface(color = Color(0x66000000)) { PaperDialog("ar", null, {}, {}) }
        }
    }



    /** بترسم نافذة (Dialog) — الرسم العادي بيشوف الشاشة بس مش نافذة الحوار. */
    private fun renderDialog(name: String, rtl: Boolean = true, w: Int = 540, h: Int = 1100, content: @Composable () -> Unit) {
        val activity = Robolectric.buildActivity(ComponentActivity::class.java).setup().get()
        val view = ComposeView(activity)
        activity.setContentView(view)
        view.setContent {
            CompositionLocalProvider(
                LocalLayoutDirection provides if (rtl) LayoutDirection.Rtl else LayoutDirection.Ltr
            ) {
                AwraqiTheme { Surface(color = com.eslam.awraqi.theme.Cream) { content() } }
            }
        }
        repeat(8) { Shadows.shadowOf(Looper.getMainLooper()).idle() }
        val dialog = org.robolectric.shadows.ShadowDialog.getLatestDialog()
            ?: error("no dialog shown")
        val dv = dialog.window!!.decorView
        dv.measure(
            View.MeasureSpec.makeMeasureSpec(w, View.MeasureSpec.EXACTLY),
            View.MeasureSpec.makeMeasureSpec(h, View.MeasureSpec.EXACTLY)
        )
        dv.layout(0, 0, w, h)
        repeat(3) { Shadows.shadowOf(Looper.getMainLooper()).idle() }
        val bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)
        canvas.drawColor(if (com.eslam.awraqi.theme.IsNight) 0xFF0E1513.toInt() else 0xFFF6F4EF.toInt())
        dv.draw(canvas)
        val out = File("/tmp/shots"); out.mkdirs()
        File(out, "$name.png").outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) }
        println("WROTE /tmp/shots/$name.png")
    }

    private fun filledPaper() = com.eslam.awraqi.data.Paper(
        id = "demo", type = "passport", label = "جواز السفر",
        issued = "2022-05-10", expiry = "2027-05-10"
    )

    @Test
    fun dialogFilledAr() = renderDialog("dialog-filled-ar") { PaperDialog("ar", filledPaper(), {}, {}) }

    @Test
    fun nightDialogFilledAr() {
        RuntimeEnvironment.setQualifiers("+night")
        renderDialog("night-dialog-filled-ar") { PaperDialog("ar", filledPaper(), {}, {}) }
    }

    @Test
    fun pickerAr() = render("picker-ar", rtl = true, h = 760) {
        Surface(color = com.eslam.awraqi.theme.CardBg) {
            com.eslam.awraqi.ui.AwraqiCalendar(
                lang = "ar",
                yearMonth = java.time.YearMonth.of(2027, 5),
                selectedIso = "2027-05-20",
                todayIso = "2026-12-25",
                onPrev = {}, onNext = {}, onSelect = {}
            )
        }
    }

    @Test
    fun nightPickerAr() {
        RuntimeEnvironment.setQualifiers("+night")
        render("night-picker-ar", rtl = true, h = 760) {
            Surface(color = com.eslam.awraqi.theme.CardBg) {
                com.eslam.awraqi.ui.AwraqiCalendar(
                    lang = "ar",
                    yearMonth = java.time.YearMonth.of(2027, 5),
                    selectedIso = "2027-05-20",
                    todayIso = "2026-12-25",
                    onPrev = {}, onNext = {}, onSelect = {}
                )
            }
        }
    }


    private fun papersList() = listOf(
        com.eslam.awraqi.data.Paper(id = "a", type = "nid", label = "بطاقة الرقم القومي", issued = "2019-03-01", expiry = "2026-03-01"),
        com.eslam.awraqi.data.Paper(id = "b", type = "passport", label = "جواز السفر", issued = "2022-05-10", expiry = "2027-05-10"),
        com.eslam.awraqi.data.Paper(id = "c", type = "license", label = "رخصة القيادة", issued = "2024-01-01", expiry = "2027-01-01")
    )

    @Test
    fun papersExpiredAr() = render("papers-expired-ar", rtl = true, h = 1100) {
        PapersScreen("ar", papersList(), {}, {}, {}, {})
    }

    @Test
    fun nightPapersExpiredAr() {
        RuntimeEnvironment.setQualifiers("+night")
        render("night-papers-expired-ar", rtl = true, h = 1100) { PapersScreen("ar", papersList(), {}, {}, {}, {}) }
    }

    @Test
    fun dialogPastAr() = renderDialog("dialog-past-ar") {
        PaperDialog("ar", com.eslam.awraqi.data.Paper(id = "d", type = "nid", label = "بطاقة قديمة", issued = "2015-01-01", expiry = "2020-01-01"), {}, {})
    }


    private fun papersCountdown() = listOf(
        com.eslam.awraqi.data.Paper(id = "a", type = "nid", label = "بطاقة الرقم القومي", issued = "2019-03-01", expiry = java.time.LocalDate.now().toString()),
        com.eslam.awraqi.data.Paper(id = "b", type = "passport", label = "جواز السفر", issued = "2022-05-10", expiry = java.time.LocalDate.now().plusDays(1).toString()),
        com.eslam.awraqi.data.Paper(id = "c", type = "license", label = "رخصة القيادة", issued = "2024-01-01", expiry = java.time.LocalDate.now().plusDays(2).toString()),
        com.eslam.awraqi.data.Paper(id = "d", type = "vehicle", label = "رخصة العربية", issued = "2024-01-01", expiry = java.time.LocalDate.now().plusDays(5).toString()),
        com.eslam.awraqi.data.Paper(id = "e", type = "birth", label = "شهادة ميلاد", issued = "2024-01-01", expiry = java.time.LocalDate.now().plusDays(40).toString()),
        com.eslam.awraqi.data.Paper(id = "f", type = "family", label = "قيد عائلي", issued = "2024-01-01", expiry = java.time.LocalDate.now().minusDays(1).toString())
    )

    @Test
    fun papersCountdownAr() = render("papers-countdown-ar", rtl = true, h = 1500) {
        PapersScreen("ar", papersCountdown(), {}, {}, {}, {})
    }

    @Test
    fun nightPapersCountdownAr() {
        RuntimeEnvironment.setQualifiers("+night")
        render("night-papers-countdown-ar", rtl = true, h = 1500) { PapersScreen("ar", papersCountdown(), {}, {}, {}, {}) }
    }

    @Test
    fun settingsEn() = render("settings-en", rtl = false) { SettingsScreen("en", {}, {}, recoveryKeyOverride = STUB_KEY) }

    // ---- 0.2.6 screenshot set: screens that had no render before ----

    private fun noticesList() = listOf(
        com.eslam.awraqi.data.Notice(
            id = "n1", titleAr = "بطاقة الرقم القومي", titleEn = "National ID",
            bodyAr = "ينتهي في " + java.time.LocalDate.now().toString(),
            bodyEn = "Expires on " + java.time.LocalDate.now().toString(),
            ts = System.currentTimeMillis(), read = false, paperId = "a"
        ),
        com.eslam.awraqi.data.Notice(
            id = "n2", titleAr = "جواز السفر", titleEn = "Passport",
            bodyAr = "ينتهي في " + java.time.LocalDate.now().plusDays(1).toString(),
            bodyEn = "Expires on " + java.time.LocalDate.now().plusDays(1).toString(),
            ts = System.currentTimeMillis() - 3600_000, read = true, paperId = "b"
        )
    )

    @Test
    fun calendarAr() = render("calendar-ar", rtl = true, h = 1400) { CalendarScreen("ar", papersCountdown(), {}) }

    @Test
    fun calendarEn() = render("calendar-en", rtl = false, h = 1400) { CalendarScreen("en", papersCountdown(), {}) }

    @Test
    fun notificationsAr() = render("notifications-ar", rtl = true, h = 1000) {
        NotificationsScreen("ar", noticesList(), {}, {}, {})
    }

    @Test
    fun notificationsEn() = render("notifications-en", rtl = false, h = 1000) {
        NotificationsScreen("en", noticesList(), {}, {}, {})
    }

    @Test
    fun papersEn() = render("papers-en", rtl = false, h = 1500) {
        PapersScreen("en", papersCountdown(), {}, {}, {}, {})
    }

    @Test
    fun detailEn() {
        val svc = Repo.services.firstOrNull { it.category == "passport" } ?: Repo.services.first()
        render("detail-en", rtl = false, h = 1900) { DetailScreen(svc, "en") {} }
    }

    @Test
    fun dialogEn() = renderDialog("dialog-add-paper-en", rtl = false) { PaperDialog("en", null, {}, {}) }

    @Test
    fun privacyAr() = render("privacy-ar", rtl = true, h = 2000) { PrivacyScreen("ar") {} }

    @Test
    fun privacyEn() = render("privacy-en", rtl = false, h = 2000) { PrivacyScreen("en") {} }
}
