# خريطة بناء الأندرويد — Android Project Structure

الإصدار 0.2.7 (versionCode 11) · آخر تحديث: ٢٥ ديسمبر ٢٠٢٦

**٢٨ ملف كود في التطبيق + ٥ ملف اختبار · ٢٧٧١ سطر في التطبيق و٥١١ في الاختبارات.** الأرقام دي من `wc -l` على المصدر الفعلي.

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
        │   ├── java/com/eslam/awraqi/                 ٢٨ ملف Kotlin (الجدول تحت)
        │   └── res/                                   ١٥ ملف/فولدر موارد (خط Cairo، أيقونات، ألوان)
        └── test/java/com/eslam/awraqi/                ٥ ملفات اختبار (٥١١ سطر)
```

**الإجمالي: ٣٣ ملف Kotlin · ٣٢٨٢ سطر** · أكبر ملف في التطبيق `SettingsScreen.kt` (٢٢٣ سطر)، وأكبر ملف اختبار `RenderShotTest.kt` (٣٤٨ سطر).

---

## ٢) وظيفة كل ملف

| الملف | المسار | الأسطر | وظيفته |
| --- | --- | ---: | --- |
| `MainActivity.kt` | root | ٥٨ | نقطة البداية: تحميل البيانات، جدولة التنبيهات، اتجاه اللغة، تحميل المظهر، أشرطة النظام، وربط `App()` |
| `Strings.kt` | root | ١٧١ | كائن `S`: كل نصوص الواجهة عربي/إنجليزي في مكان واحد |
| `Alerts.kt` | alerts | ٧٦ | قناة الإشعارات + فحص الحالة + `CheckWorker` + الجدولة اليومية |
| `NoticeStore.kt` | alerts | ٧٦ | الإشعارات المخزّنة وحالة مقروء/غير مقروء |
| `SettingsSupport.kt` | alerts | ٤٧ | `notificationsAllowed` + فتح إعدادات النظام + `appVersion` |
| `Models.kt` | data | ٦٨ | `Link` · `Service` · `Category` · `Paper` · `Notice` وأنواع الأوراق |
| `Repo.kt` | data | ٦٥ | قراءة `assets/services.json` وتحويله لخدمات وفئات |
| `Backup.kt` | storage | ٨٨ | تصدير/استيراد نسخة مشفّرة (`AWRAQI-BACKUP-1`) ودمج بالـid من غير تكرار |
| `Store.kt` | storage | ٩٩ | `SharedPreferences` + AES-GCM 256 + Android Keystore + اللغة/الموافقة/المظهر |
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
| `SettingsScreen.kt` | ui | ٢٢٣ | اللغة · المظهر · النسخة الاحتياطية · التنبيهات · الخصوصية · عن التطبيق |
| `SplashScreen.kt` | ui | ٣٤ | شاشة البداية |
| `Util.kt` | util | ٧٣ | `daysLeft` · `daysText` (قواعد العدّاد) · تنسيق التاريخ · `normalize` للبحث · `openUrl` |
| `AlertsStateTest.kt` | test | ٤٤ | حالة التنبيهات |
| `BackupTest.kt` | test | ٤٤ | النسخة الاحتياطية: الترميز والفك والدمج |
| `BootTest.kt` | test | ٣٧ | بداية التشغيل وتحميل البيانات |
| `DaysTextTest.kt` | test | ٣٨ | نصوص العدّاد وصيغ الجمع |
| `RenderShotTest.kt` | test | ٣٤٨ | بيرسم شاشات نهاري/ليلي/RTL (أداة معاينة مش اختبار قبض) |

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
الإعدادات (lang · agreed · theme_mode) قيم عادية في نفس الـSharedPreferences.
مسح بيانات التطبيق = مسح الملف + المفتاح = استرجاع مستحيل.
```

## ٦) تدفّق النسخة الاحتياطية (جديد في 0.2.7)

```
SettingsScreen → «تصدير» → SAF (المستخدم بيختار مكان الملف)
   → Backup.exportTo(uri, papers) → Store.backupKey() (نفس مفتاح الجهاز)
   → MAGIC "AWRAQI-BACKUP-1" + طول الـIV + IV + ciphertext (AES-256-GCM)

«استيراد» → Backup.importFrom(uri) → decode → Backup.merge(الموجود, الوارد) بالـid
   → الموجود بيفضل زي ما هو، والناقص بس بيتضاف → Store.save()
```

**قيد حقيقي:** المفتاح اللي بيشفّر الملف هو نفسه مفتاح الجهاز في الـKeystore. يعني الملف بيتقرا على نفس الجهاز بس؛ لو التليفون ضاع أو بيانات التطبيق اتمسحت، المفتاح بيروح معاه والملف مش هيتفك على جهاز تاني. النسخة دي بتحمي من مسح بالغلط، مش من فقدان الجهاز.

## ٧) بصراحة

1. **R8 مفعّل** بـ٥ قواعد keep؛ التحقق من النسخة المصغّرة هيكلي، ومفيش تجربة على جهاز لـ0.2.7.
2. **`strings.xml` فيه سطر واحد**؛ كل النصوص في `Strings.kt`.
3. **`services.json` نسختين فيزيائيًا** (مصدر الويب `src/data/` + نسخة الأندرويد) والمزامنة بسكربت `tools/sync-android.mjs --check`.
4. **أشرطة النظام على أندرويد ١٥** لسه معتمدة على واجهات deprecated.
5. **`RenderShotTest` أداة معاينة** مش اختبار قبض بصري (مابيفشلش لو الشكل اتغيّر).
6. **`lastReviewed` فاضي في كل الـ٤٤ خدمة**، فشاشة الخدمة بتقول «آخر مراجعة: غير مُراجَع».

## ٨) English summary

28 Kotlin files in the app (2771 lines) plus 5 test files (511 lines); the largest app file is `SettingsScreen.kt` at 223 lines. Layers: `data` (models + JSON repository), `storage` (AES-GCM over the Android Keystore inside SharedPreferences, plus the single-file encrypted backup format `AWRAQI-BACKUP-1`), `alerts` (channel, daily WorkManager check, notice store, notification-state helpers), `theme` (light/dark palette, `ThemeMode`, Cairo at two weights), `util`, and `ui` (Compose screens, including the hand-written `AwraqiCalendar` and the 12-section `PrivacyScreen`). The Android project lives in `android/`; the web app it shares its data with lives in `src/` and `tools/`.
