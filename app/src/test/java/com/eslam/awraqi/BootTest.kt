package com.eslam.awraqi

import com.eslam.awraqi.data.Repo

import android.os.Looper
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33], application = android.app.Application::class)
class BootTest {

    @Test
    fun dataLoads() {
        val ctx = ApplicationProvider.getApplicationContext<android.content.Context>()
        Repo.load(ctx)
        assert(Repo.services.size >= 30) { "services=${Repo.services.size}" }
        org.junit.Assert.assertEquals("عدد الخدمات لازم يكون ٤٤", 44, Repo.services.size)
        org.junit.Assert.assertEquals("٨ فئات", 8, Repo.categories.size)
        assert(Repo.services.all { it.links.isNotEmpty() }) { "service without links" }
        assert(Repo.services.all { it.nameEn.isNotBlank() }) { "missing english" }
    }

    @Test
    fun activityStartsWithoutCrash() {
        val controller = Robolectric.buildActivity(MainActivity::class.java).setup()
        Shadows.shadowOf(Looper.getMainLooper()).idle()
        assertNotNull(controller.get())
        assert(!controller.get().isFinishing)
    }
}
