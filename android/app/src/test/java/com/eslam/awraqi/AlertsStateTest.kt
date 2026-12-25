package com.eslam.awraqi

import com.eslam.awraqi.alerts.notificationsAllowed

import android.Manifest
import android.app.Application
import android.app.NotificationManager
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows
import org.robolectric.annotation.Config

/** حالة التنبيهات لازم تعكس الواقع: النظام + إذن الإشعارات (أندرويد ١٣+). */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33], application = Application::class)
class AlertsStateTest {

    private fun ctx(): Context = ApplicationProvider.getApplicationContext()

    private fun nm(c: Context): NotificationManager = c.getSystemService(NotificationManager::class.java)

    @Test
    fun offWhenSystemNotificationsDisabled() {
        val c = ctx()
        Shadows.shadowOf(c as Application).grantPermissions(Manifest.permission.POST_NOTIFICATIONS)
        Shadows.shadowOf(nm(c)).setNotificationsEnabled(false)
        assertFalse("لازم تبقى مقفولة لما النظام قافل الإشعارات", notificationsAllowed(c))

        Shadows.shadowOf(nm(c)).setNotificationsEnabled(true)
        assertTrue("لازم تبقى شغالة لما النظام شغال والإذن متاح", notificationsAllowed(c))
    }

    @Test
    fun offWhenPermissionMissing() {
        val c = ctx()
        Shadows.shadowOf(nm(c)).setNotificationsEnabled(true)
        assertFalse("من غير إذن الإشعارات على أندرويد ١٣+ مفيش تنبيهات", notificationsAllowed(c))
    }
}
