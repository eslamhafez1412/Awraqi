# خريطة بناء الأندرويد — Android Project Structure

الإصدار 0.2.6 (versionCode 10) · آخر تحديث: ٢٥ ديسمبر ٢٠٢٦

**٢٦ ملف كود · ٢,٤٦٩ سطر.** الأرقام دي من `wc -l` على المصدر الفعلي، مش منقول من نسخة قديمة.

---

## ١) الشجرة الحقيقية

```
awraqi/
├── gradlew · gradlew.bat · gradle/wrapper/            Gradle Wrapper 8.9
├── build.gradle.kts · settings.gradle.kts · gradle.properties
└── app/
    ├── build.gradle.kts            versionName 0.2.6 · versionCode 10 · R8 مفعّل
    ├── proguard-rules.pro          ٥ قواعد keep لـR8
    └── src/
        ├── main/
        │   ├── AndroidManifest.xml                    ٦ أذون · من غير INTERNET
        │   ├── assets/services.json                   ٤٤ خدمة · ٨ فئات (نسخة مولّدة من مصدر الويب)
        │   ├── java/com/eslam/awraqi/
        │   │   ├── MainActivity.kt            58
        │   │   ├── Strings.kt                137
        │   │   ├── data/Models.kt             67
        │   │   ├── data/Repo.kt               64
        │   │   ├── storage/Store.kt           96
        │   │   ├── alerts/Alerts.kt           75
        │   │   ├── alerts/NoticeStore.kt      76
        │   │   ├── alerts/SettingsSupport.kt  47
        │   │   ├── theme/Theme.kt            125
        │   │   ├── util/Util.kt               54
        │   │   └── ui/
        │   │       ├── App.kt                203
        │   │       ├── PaperDialog.kt        221
        │   │       ├── AwraqiCalendar.kt     190
        │   │       ├── SettingsScreen.kt     187
        │   │       ├── PapersScreen.kt       157
        │   │       ├── CalendarScreen.kt     142
        │   │       ├── DetailScreen.kt       136
        │   │       ├── ServicesScreen.kt      90
        │   │       ├── AppHeader.kt           76
        │   │       ├── NotificationsScreen.kt 59
        │   │       ├── SplashScreen.kt        34
        │   │       ├── Section.kt             47
        │   │       ├── ServicesChips.kt       33
        │   │       ├── DisclosureScreen.kt    49
        │   │       ├── PrivacyDialog.kt       23
        │   │       └── FooterCredit.kt        23
        │   └── res/
        │       ├── drawable-nodpi/logo.png
        │       ├── font/cairo_regular.ttf · font/cairo_bold.ttf
        │       ├── mipmap-anydpi-v26/ · mipmap-{m,h,xh,xxh,xxxh}dpi/  (١٠ ملفات)
        │       ├── values/{colors,strings,themes}.xml
        │       └── values-night/{colors,themes}.xml      ألوان أشرطة النظام في الوضع الليلي
        └── test/java/com/eslam/awraqi/
            ├── BootTest.kt           33
            ├── AlertsStateTest.kt    42
            └── RenderShotTest.kt    262   بيرسم ٢١ شاشة PNG (نهاري/ليلي/RTL)
```

**الإجمالي: ٢٦ ملف · ٢,٤٦٩ سطر** · أكبر ملف `PaperDialog.kt` ٢٢١ سطر.

---

## ٢) وظيفة كل ملف

| الملف | المسار | الأسطر | وظيفته |
| --- | --- | ---: | --- |
| `MainActivity.kt` | root | ٥٨ | نقطة البداية: بيانات، جدولة، اتجاه اللغة، تحميل اختيار المظهر، أشرطة النظام، وربط `App()` |
| `Strings.kt` | root | ١٣٧ | كائن `S`: كل نصوص الواجهة عربي/إنجليزي |
| `Models.kt` | data | ٦٧ | `Link` · `Service` · `Category` · `Paper` · `Notice` · أنواع الأوراق |
| `Repo.kt` | data | ٦٤ | قراءة `services.json` وتحويله لخدمات وفئات |
| `Store.kt` | storage | ٩٦ | `SharedPreferences` + AES-GCM + Android Keystore + اللغة/الموافقة/المظهر |
| `Alerts.kt` | alerts | ٧٥ | قناة الإشعارات + فحص الصلاحية + `CheckWorker` + الجدولة اليومية |
| `NoticeStore.kt` | alerts | ٧٦ | الإشعارات المخزّنة ومقروء/غير مقروء |
| `SettingsSupport.kt` | alerts | ٤٧ | `notificationsAllowed` + فتح إعدادات النظام + `appVersion` |
| `Theme.kt` | theme | ١٢٥ | بالِت فاتح/ليلي + `ThemeMode` (٠ نظام · ١ فاتح · ٢ ليلي) + Cairo + Typography |
| `Util.kt` | util | ٥٤ | الأيام الباقية · تنسيق التاريخ · تطبيع البحث · فتح اللينك · تحويل صيغ التاريخ |
| `App.kt` | ui | ٢٠٣ | التنقّل والشريط السفلي والانتقالات وربط الشاشات |
| `PaperDialog.kt` | ui | ٢٢١ | إضافة/تعديل ورقة + نافذة الكالندر + تحقق (انتهاء بعد إصدار) + ملاحظة تاريخ ماضي |
| `AwraqiCalendar.kt` | ui | ١٩٠ | كالندر مكتوب عندنا: شهور وأيام عربية/إنجليزية، RTL/LTR، اختيار يوم |
| `SettingsScreen.kt` | ui | ١٨٧ | اللغة · المظهر · سويتش التنبيهات · الخصوصية · عن التطبيق |
| `PapersScreen.kt` | ui | ١٥٧ | أوراقي: حالة فاضية، كروت، بادج «منتهية»، الأيام الباقية |
| `CalendarScreen.kt` | ui | ١٤٢ | كالندر الشهر + «اللي جاي» ٣٠/٦٠/٩٠ |
| `DetailScreen.kt` | ui | ١٣٦ | تفاصيل الخدمة (سهم رجوع واعي بالاتجاه) |
| `ServicesScreen.kt` | ui | ٩٠ | بحث (ألوان واضحة في الوضعين) + فئات + بانر + قايمة |
| `AppHeader.kt` | ui | ٧٦ | الهيدر: لوجو، اسم، وصف، تاريخ ووقت، جرس بعدد غير المقروء |
| `NotificationsScreen.kt` | ui | ٥٩ | قايمة الإشعارات |
| `SplashScreen.kt` | ui | ٣٤ | شاشة البداية |
| `Section.kt` | ui | ٤٧ | كارت القسم (عنوان صغير + أيقونة + إمكانية حدود تحذيرية) |
| `ServicesChips.kt` | ui | ٣٣ | شرائح الفئات |
| `DisclosureScreen.kt` | ui | ٤٩ | أول تشغيل وشرح الأذون (٦) |
| `PrivacyDialog.kt` | ui | ٢٣ | نافذة الخصوصية |
| `FooterCredit.kt` | ui | ٢٣ | «Designed by Eslam Hafez» |

---

## ٣) تدفّق البيانات

```
services.json (assets)
   │ Repo.load(ctx) في MainActivity.onCreate
   ▼
Repo.services / Repo.categories
   ├─► ServicesScreen → DetailScreen
   ├─► PapersScreen (زرار الخدمات لكل نوع ورقة)
   └─► SettingsScreen (عدد الخدمات في «عن التطبيق»)
```

## ٤) تدفّق التنبيهات

```
WorkManager (كل ٢٤ ساعة) → CheckWorker → Alerts.check(ctx, lang)
   → Store.load() (الأوراق المشفّرة) → ChronoUnit.DAYS ≤ 30
   → إشعار نظام على قناة awraqi_expiry
   → NoticeStore.refresh(papers) → AppHeader (Badge) → NotificationsScreen

حالة السويتش: SettingsSupport.notificationsAllowed(ctx)
   = areNotificationsEnabled() AND (SDK<33 أو POST_NOTIFICATIONS ممنوح)
   الإقفال → openNotificationSettings(ctx) → إعدادات النظام → ON_RESUME يقرا من جديد
```

## ٥) تدفّق التخزين والتشفير

```
Store.save(papers) → JSON → AES/GCM/NoPadding → SharedPreferences("papers")
                                   ▲ مفتاح ٢٥٦-بت من AndroidKeyStore (alias ثابت، غير قابل للاستخراج)

Store.load(papers) → نفس المفتاح → فك التشفير → List<Paper>
الإعدادات (lang · agreed · theme_mode) قيم عادية في نفس الـSharedPreferences.
مسح بيانات التطبيق = مسح الملف + المفتاح = استرجاع مستحيل.
```

## ٦) بصراحة

1. **R8 مفعّل** بـ٥ قواعد keep؛ التحقق من النسخة المصغّرة **هيكلي** (الكلاسات في الـDEX، الأصول والخطوط موجودة) — **مفيش تجربة على جهاز**.
2. **`strings.xml` فيه سطر واحد**؛ كل النصوص في `Strings.kt`.
3. **`services.json` نسختين فيزيائيًا** (مصدر الويب + نسخة الأندرويد) والمزامنة بسكربت.
4. **أشرطة النظام على أندرويد ١٥** لسه معتمدة على واجهات deprecated.
5. **`RenderShotTest` أداة معاينة** مش اختبار قبض بصري (مابيفشلش لو الشكل اتغيّر).

## ٧) English summary

26 Kotlin files, 2,469 lines, largest `PaperDialog.kt` at 221. Layers: `data` (models + JSON repository), `storage` (AES-GCM over the Android Keystore inside SharedPreferences), `alerts` (channel, daily WorkManager check, notice store, notification-state helpers), `theme` (light/dark palette, `ThemeMode`, Cairo at two weights, Material typography), `util`, and `ui` (16 Compose files, including a hand-written `AwraqiCalendar`). R8 is enabled with five keep rules; the shrunk APK is verified structurally, not on a device.
