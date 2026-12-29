package com.eslam.awraqi.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.eslam.awraqi.S
import com.eslam.awraqi.theme.*

/**
 * سياسة الخصوصية كاملة جوه التطبيق — بتتقرا أوفلاين من غير إنترنت.
 * في آخرها سطر واحد بيودّي للصفحة المنشورة (اختياري).
 */
private const val PUBLISHED = "https://eslamhafez1412.github.io/Awraqi/docs/PRIVACY.html"

private val AR_SECTIONS: List<Pair<String, String>> = listOf(
    "الخلاصة" to "مفيش جمع بيانات، مفيش حسابات، مفيش تتبع، ومفيش صلاحية إنترنت أصلًا؛ لينك التحديثات يفتح متصفحك.",
    "١) إيه اللي بيتخزن" to "الأوراق اللي بتضيفها: النوع، الاسم، تاريخ الإصدار، تاريخ الانتهاء. الإعدادات: اللغة، الموافقة على شاشة البداية، واختيار المظهر (فاتح/ليلي/حسب النظام). الإشعارات المولّدة محليًا من بياناتك وحالتها (مقروء/غير مقروء). مفيش أي حاجة تانية: لا اسم، ولا إيميل، ولا رقم تليفون، ولا جهات اتصال، ولا موقع، ولا صور.",
    "٢) فين بتتخزن" to "في مساحة التطبيق الخاصة على جهازك بس. مفيش نسخة على أي سيرفر، ومفيش خدمة سحابية، ومفيش نسخ احتياطي تلقائي (التطبيق مانع النسخ الاحتياطي: allowBackup=false).",
    "٣) التشفير" to "بيانات الأوراق بتتخزن مشفّرة AES-GCM بمفتاح 256-بت متولّد جوه Android Keystore ومعلّم كغير قابل للاستخراج. المفتاح عمره ما بيسيب الجهاز، ولو ملف البيانات اتنسخ لوحده مش هيتقرا من غير المفتاح. لو الجهاز اتغيّر أو بيانات التطبيق اتمسحت، المفتاح بيروح معاها.",
    "٤) الشبكة" to "مفيش صلاحية INTERNET أصلًا، والتطبيق مش قادر يعمل أي طلب شبكة: لا صور من نت، لا خطوط من نت (خط Cairo مضمّن)، ومفيش بيانات بتغادر جهازك. اللينكات الرسمية بتفتح في المتصفح بتاعك، والمتصفح هو اللي بيتصل، وساعتها بيخضع لسياسة الخصوصية بتاعته مش لسياسة التطبيق.",
    "٥) مفيش تتبع" to "لا تحليلات، لا إعلانات، لا معرّفات إعلانية، لا سكربتات طرف ثالث، ولا مكتبات بتجمع بيانات استخدام. التطبيق مش بيعرف حتى إنك فتحته.",
    "٦) الصلاحيات" to "خمسة أذون لتنبيهات محلية بس: WAKE_LOCK (تصحّي الجهاز لحظة التنبيه) · RECEIVE_BOOT_COMPLETED (ترجّع جدولة التنبيهات بعد إعادة التشغيل) · FOREGROUND_SERVICE (الفحص اليومي يخلص من غير انقطاع) · POST_NOTIFICATIONS (إذن الإشعارات على أندرويد 13+، وبيتطلب أول مرة تشغّل التنبيهات) · DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION (داخلية للتطبيق). مفيش INTERNET ومفيش ACCESS_NETWORK_STATE.",
    "٧) الإشعارات" to "محلية بالكامل ومولّدة من بياناتك على الجهاز. مفيش خدمة إشعارات خارجية ومفيش توكن بوش. محتاجة إذن النظام (POST_NOTIFICATIONS) على أندرويد 13+، ولو مقفول التطبيق بيوريك إنها مقفولة وإزاي تفتحها.",
    "٨) الأطفال" to "التطبيق مش موجّه للأطفال ومابيجمعش أي بيانات عنهم. التطبيق للبالغين (18+)، ومفيش فيه حسابات أطفال، ولا محتوى للأطفال، ولا إعلانات.",
    "٩) مصير البيانات" to "لو مسحت التطبيق أو مسحت بياناته من إعدادات أندرويد: البيانات والمفتاح بيتمسحوا نهائيًا. مفيش نسخة عندنا نرجّعها ومفيش استرجاع ممكن. لو محتاج تحتفظ بالتواريخ، سجّلها في مكان تاني قبل المسح.",
    "١٠) حقوقك" to "بما إن مفيش بيانات بتتجمّع عندنا، مفيش حاجة تتطلب طلب وصول أو حذف من عندنا. التحكم كله في إيدك على جهازك: تعديل أو حذف أي ورقة من داخل التطبيق، أو مسح كل حاجة بمسح بيانات التطبيق.",
    "١١) مشاركة البيانات" to "مفيش مشاركة، لأن مفيش بيانات بتخرج من الجهاز. مفيش بيع بيانات ولا مشاركة مع معلنين أو وسطاء.",
    "١٢) التغييرات" to "أي تغيير في السياسة بيظهر في تحديث جديد للتطبيق مع تحديث التاريخ، والتغييرات الجوهرية بتتكتب في سجل التغييرات."
)

private val EN_SECTIONS: List<Pair<String, String>> = listOf(
    "In short" to "No data collection, no accounts, no tracking, and there is no internet permission at all; the Updates link opens your browser.",
    "1) What is stored" to "The papers you add: type, label, issue date, expiry date. Settings: language, the first-run agreement, and the appearance choice (light/dark/system). Notifications generated locally from your data, and whether they are read. Nothing else: no name, no email, no phone number, no contacts, no location, no photos.",
    "2) Where it is stored" to "Only in this app's private storage on your device. No copy on any server, no cloud service, and no automatic backup (backup is disabled: allowBackup=false).",
    "3) Encryption" to "Paper data is stored with AES-GCM under a 256-bit key generated inside the Android Keystore and marked non-extractable. The key never leaves the device, and the data file alone is unreadable without it. If the device changes or the app's data is cleared, the key goes with it.",
    "4) Network" to "There is no INTERNET permission at all, so the app cannot make any network request: no remote images, no remote fonts (the Cairo font is bundled), and no data leaves your device. Official links open in your browser, and the browser makes the request, so the browser is subject to its own privacy policy, not this one.",
    "5) No tracking" to "No analytics, no ads, no advertising identifiers, no third-party scripts, no usage-collecting libraries. The app does not even know it was opened.",
    "6) Permissions" to "Five permissions, all for local reminders: WAKE_LOCK (wakes the device for a moment so a reminder appears on time) · RECEIVE_BOOT_COMPLETED (keeps reminders working after a restart) · FOREGROUND_SERVICE (lets the daily check finish without being interrupted) · POST_NOTIFICATIONS (the notification permission on Android 13+, asked the first time you turn alerts on) · DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION (internal to the app). There is no INTERNET and no ACCESS_NETWORK_STATE.",
    "7) Notifications" to "Entirely local, generated from data on the device. No external notification service and no push token. Notifications need the system permission (POST_NOTIFICATIONS) on Android 13+; when it is off the app shows alerts as off and how to enable them.",
    "8) Children" to "The app is not directed at children and collects no data about them. It is for adults (18+), with no child accounts, no child-directed content and no advertising.",
    "9) Data lifetime" to "Uninstalling the app or clearing its data in Android settings permanently deletes the data and the key. There is no copy on our side to restore, and no recovery is possible. If you need the dates, note them down elsewhere before clearing.",
    "10) Your rights" to "Since no data is collected on our side, there is nothing to request access to or ask us to delete. Control is entirely in your hands on your device: edit or delete any paper in the app, or clear everything by clearing the app's data.",
    "11) Data sharing" to "None, because no data leaves the device. No data sales, and no sharing with advertisers or brokers.",
    "12) Changes" to "Any policy change appears in a new app release with an updated date, and material changes are noted in the changelog."
)

@Composable
fun PrivacyScreen(lang: String, onClose: () -> Unit) {
    val ctx = LocalContext.current
    val ar = lang != "en"
    val sections = if (ar) AR_SECTIONS else EN_SECTIONS
    Surface(color = Cream, modifier = Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
            Row(
                Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onClose) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = S.t(lang, "back"), tint = Teal)
                }
                Text(
                    S.t(lang, "privacy"), fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = Ink
                )
            }
            Text(
                if (ar) "آخر تحديث: 25 ديسمبر 2026" else "Last updated: 25 December 2026",
                fontSize = 11.sp, color = Muted
            )
            Spacer(Modifier.height(8.dp))
            Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
                sections.forEach { (title, body) ->
                    Text(title, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TealDark)
                    Spacer(Modifier.height(3.dp))
                    Text(body, fontSize = 13.sp, lineHeight = 21.sp, color = Ink)
                    Spacer(Modifier.height(12.dp))
                }
                HorizontalDivider(color = Line)
                Spacer(Modifier.height(10.dp))
                TextButton(onClick = {
                    val i = Intent(Intent.ACTION_VIEW, Uri.parse(PUBLISHED))
                        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    runCatching { ctx.startActivity(i) }
                }) { Text(if (ar) "افتح الصفحة المنشورة على الويب" else "Open the published web page", fontSize = 12.sp) }
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}
