# خريطة بناء الأندرويد — Android Project Structure

الإصدار 0.2.7 (versionCode 11) · آخر تحديث: ٢٥ ديسمبر ٢٠٢٦

**٢٩ ملف كود في التطبيق + ٥ ملف اختبار · ٣٠٧٤ سطر في التطبيق و٦٢٣ في الاختبارات.** الأرقام دي من `wc -l` على المصدر الفعلي.

---

## ١) الشجرة الحقيقية

```
android/                                               مشروع Gradle مستقل
├── gradlew · gradlew.bat · gradle/wrapper/            Gradle Wrapper 8.9
├── build.gradle.kts · settings.gradle.kts · gradle.properties
└── app/
    ├── build.gradle.kts            versionName 0.2.7 · versionCode 11 · R8 مفعّل
    ├── proguard-rules.pro          ٥ قواعد keep لـR8
    └── src/
        ├── main/
        │   ├── AndroidManifest.xml                    ٥ أذون · من غير INTERNET ولا ACCESS_NETWORK_STATE
        │   ├── assets/services.json                   ٤٤ خدمة · ٨ فئات (نسخة مولّدة من مصدر الويب)
        │   ├── java/com/eslam/awraqi/                 ٢٩ ملف Kotlin (الجدول تحت)
        │   └── res/                                   ١٥ ملف/فولدر موارد (خط Cairo، أيقونات، ألوان)
        └── test/java/com/eslam/awraqi/                ٥ ملفات اختبار (٦٢٣ سطر)
```

**الإجمالي: ٣٤ ملف Kotlin · ٣٦٩٧ سطر** · أكبر ملف في التطبيق `SettingsScreen.kt` (٣٢٣ سطر)، وأكبر ملف اختبار `RenderShotTest.kt` (٣٥٣ سطر).

---

## ٢) وظيفة كل ملف

| الملف | المسار | الأسطر | وظيفته |
| --- | --- | ---: | --- |
| `MainActivity.kt` | root | ٥٨ | نقطة البداية: تحميل البيانات، جدولة التنبيهات، اتجاه اللغة، تحميل المظهر، أشرطة النظام، وربط `App()` |
| `Strings.kt` | root | ١٨٩ | كائن `S`: كل نصوص الواجهة عربي/إنجليزي في مكان واحد |
| `Alerts.kt` | alerts | ٧٦ | قناة الإشعارات + فحص الحالة + `CheckWorker` + الجدولة اليومية |
| `NoticeStore.kt` | alerts | ٧٦ | الإشعارات المخزّنة وحالة مقروء/غير مقروء |
| `SettingsSupport.kt` | alerts | ٤٧ | `notificationsAllowed` + فتح إعدادات النظام + `appVersion` |
| `Models.kt` | data | ٦٨ | `Link` · `Service` · `Category` · `Paper` · `Notice` وأنواع الأوراق |
| `Repo.kt` | data | ٦٥ | قراءة `assets/services.json` وتحويله لخدمات وفئات |
| `Backup.kt` | storage | ٢٠٠ | نسخة احتياطية `AWRAQI-BACKUP-2`: PBKDF2-HMAC-SHA256 (210,000) + مِلح لكل ملف + AES-256-GCM، ودمج بالـid |
| `RecoveryKey.kt` | storage | ٥٦ | مفتاح الاسترجاع: 32 بايت عشوائية، Crockford Base32 (52 حرف)، تطبيع وتحقق |
| `Store.kt` | storage | ١١٦ | `SharedPreferences` + AES-GCM 256 + Android Keystore + اللغة/الموافقة/المظهر + مفتاح الاسترجاع مشفّر |
| `Theme.kt` | theme | ١٢٥ | بالِت فاتح/ليلي + `ThemeMode` + خط Cairo + Typography |
| `App.kt` | ui | ٢٠٣ | التنقّل والشريط السفلي وربط الشاشات |
| `AppHeader.kt` | ui | ٧٦ | الهيدر: لوجو، اسم، وصف، جرس بعدد غير المقروء |
| `AwraqiCalendar.kt` | ui | ١٩٠ | كالندر مكتوب عندنا: شهور وأيام عربية/إنجليزية، RTL/LTR، اختيار يوم |
| `CalendarScreen.kt` | ui | ١٤٢ | كالندر الشهر + «اللي جاي» ٣٠/٦٠/٩٠ يوم |
| `DetailScreen.kt` | ui | ١٦٥ | تفاصيل الخدمة: مستندات، رسوم، مدة، مكان، ملاحظات، لينكات، المصدر وتاريخ المراجعة |
| `DisclosureScreen.kt` | ui | ٤٩ | أول تشغيل: شرح الخصوصية والأذون الخمسة قبل الموافقة |
| `FooterCredit.kt` | ui | ٢٣ | «Designed by Eslam Hafez» |
| `NotificationsScreen.kt` | ui | ٥٩ | قايمة الإشعارات وتعليم الكل كمقروء |
| `PaperDialog.kt` | ui | ٢٢١ | إضافة/تعديل ورقة + كالندر التاريخ + التحقق (انتهاء بعد إصدار) |
| `PapersScreen.kt` | ui | ١٥٣ | أوراقي: الحالة الفاضية، الكروت، بادج «منتهية»، الأيام الباقية |
| `PrivacyDialog.kt` | ui | ١٧ | اسم متوافق بينادي `PrivacyScreen` |
| `PrivacyScreen.kt` | ui | ١٠٠ | سياسة الخصوصية كاملة جوه التطبيق: ١٢ قسم عربي/إنجليزي + لينك الصفحة المنشورة |
| `Section.kt` | ui | ٤٧ | كارت القسم (عنوان صغير + أيقونة + إمكانية حدود تحذيرية) |
| `ServicesChips.kt` | ui | ٣٣ | شرائح الفئات الثمانية |
| `ServicesScreen.kt` | ui | ٩٠ | بحث عربي/إنجليزي + شرائح الفئات + قايمة الخدمات |
| `SettingsScreen.kt` | ui | ٣٢٣ | اللغة · المظهر · النسخة الاحتياطية ومفتاح الاسترجاع · التنبيهات · الخصوصية · عن التطبيق |
| `SplashScreen.kt` | ui | ٣٤ | شاشة البداية |
| `Util.kt` | util | ٧٣ | `daysLeft` · `daysText` (قواعد العدّاد) · تنسيق التاريخ · `normalize` للبحث · `openUrl` |
| `AlertsStateTest.kt` | test | ٤٤ | حالة التنبيهات |
| `BackupTest.kt` | test | ١٥١ | ١٢ اختبار للنسخة الاحتياطية: فتح على جهاز تاني، مفتاح غلط، المِلح، الهيدر، الدمج |
| `BootTest.kt` | test | ٣٧ | بداية التشغيل وتحميل البيانات |
| `DaysTextTest.kt` | test | ٣٨ | نصوص العدّاد وصيغ الجمع |
| `RenderShotTest.kt` | test | ٣٥٣ | بيرسم شاشات نهاري/ليلي/RTL (أداة معاينة مش اختبار قبض) |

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
   → إشعار نظام على قناة awraqi_expiry بأيقونة ic_stat_awraqi
   → NoticeStore.refresh(papers) → AppHeader (Badge) → NotificationsScreen

حالة السويتش: SettingsSupport.notificationsAllowed(ctx)
   = areNotificationsEnabled() AND (SDK<33 أو POST_NOTIFICATIONS ممنوح)
   الإقفال → openNotificationSettings(ctx) → إعدادات النظام → ON_RESUME يقرا من جديد
```

## ٥) تدفّق التخزين والتشفير

```
Store.save(papers) → JSON → AES/GCM/NoPadding → SharedPreferences("awraqi" / "papers")
                                  ▲ مفتاح ٢٥٦-بت من AndroidKeyStore (alias "awraqi_papers_key"، غير قابل للاستخراج)

Store.load(papers) → نفس المفتاح → فك التشفير → List<Paper>
مفتاح الاسترجاع نفسه بيتخزن مشفّر بمفتاح الـKeystore في نفس التفضيلات.
الإعدادات (lang · agreed · theme_mode) قيم عادية.
مسح بيانات التطبيق = مسح الملف + المفتاح = استرجاع مستحيل من غير ملف نسخة احتياطية ومفتاح الاسترجاع.
```

## ٦) تدفّق النسخة الاحتياطية (`AWRAQI-BACKUP-2`)

```
تصدير: SettingsScreen → SAF (المستخدم بيختار المكان)
   مفتاح الاسترجاع (32 بايت، 52 حرف Crockford Base32، بيتولّد مرة واحدة)
   → PBKDF2-HMAC-SHA256(mفتاح الاسترجاع, مِلح 16 بايت لكل ملف, 210,000 دورة) → مفتاح AES-256
   → AES-256-GCM على سطور الأوراق (id \t type \t label \t issued \t expiry)
   → ملف: MAGIC "AWRAQI-BACKUP-2" + kdfId + iterations + saltLen + salt + ivLen + iv + ciphertext

استيراد: المستخدم بيكتب مفتاح الاسترجاع → نفس الاشتقاق بالملح اللي في الملف
   → فك التشفير → Backup.merge بالـid (الموجود بيفضل، والناقص بس بيتضاف) → Store.save()

يعني الملف بيفتح على تليفون تاني، وبعد مسح بيانات التطبيق — طالما معاك مفتاح الاسترجاع.
```

## ٧) بصراحة

1. **R8 مفعّل** بـ٥ قواعد keep؛ التحقق من النسخة المصغّرة هيكلي، والـAPK المنشور (v0.2.7) لسه ما عدّاش تجربة واسعة على أجهزة.
2. **`strings.xml` فيه سطر واحد**؛ كل النصوص في `Strings.kt`.
3. **`services.json` نسختين فيزيائيًا** (مصدر الويب `src/data/` + نسخة الأندرويد) والمزامنة بسكربت `tools/sync-android.mjs --check`.
4. **أشرطة النظام على أندرويد ١٥** لسه معتمدة على واجهات deprecated.
5. **`RenderShotTest` أداة معاينة** مش اختبار قبض بصري.
6. **`lastReviewed` فاضي في كل الـ٤٤ خدمة**، فشاشة الخدمة بتقول «آخر مراجعة: غير مُراجَع».

## ٨) English summary

29 Kotlin files in the app (3074 lines) plus 5 test files (623 lines); the largest app file is `SettingsScreen.kt` at 323 lines. Layers: `data` (models + JSON repository), `storage` (AES-GCM over the Android Keystore inside SharedPreferences; the recovery key stored encrypted by that key; and `AWRAQI-BACKUP-2`, a PBKDF2-HMAC-SHA256 (210,000 iterations, per-file 16-byte salt) derived AES-256-GCM backup that opens on another device), `alerts` (channel, daily WorkManager check, notice store), `theme`, `util`, and `ui` (Compose screens, the hand-written `AwraqiCalendar`, the 12-section `PrivacyScreen`). The Android project lives in `android/`; the web app it shares its data with lives in `src/` and `tools/`.
