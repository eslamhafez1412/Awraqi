# أوراقي — Awraqi

**Papers & Expiry Tracker · متتبع الأوراق والمواعيد**

![license](docs/badges/license.svg) ![platform](docs/badges/platform.svg) ![kotlin](docs/badges/kotlin.svg) ![release](docs/badges/release.svg)

**Local-first Android app for your government papers — 44 services, no account, no server, no INTERNET permission.**
**تطبيق أوراقي لأوراقك الحكومية — ٤٤ خدمة، بدون حساب، بدون خادم، وبدون صلاحية إنترنت.**

[English](#english) · [العربية](#عربي)

**[⬇️ نزّل أوراقي 0.2.6 (APK)](https://github.com/eslamhafez1412/Awraqi/releases/tag/v0.2.6)**

**[سياسة الخصوصية — Privacy](https://eslamhafez1412.github.io/Awraqi/docs/PRIVACY.html)**

`SHA-256 06045c3396b463bcb6edc041b2505c051aeb26a4aa1f188673b52aae8ea8ff90`

<img src="docs/store/feature-graphic-1024x500.png" alt="Awraqi — أوراقي" width="100%">

| | |
| --- | --- |
| **Developer / المطوّر** | **Eslam Hafez** |
| **Package / معرّف الحزمة** | `com.eslam.awraqi` |
| **Platform / المنصة** | Android 8.0+ (API 26+) |
| **Internet / الإنترنت** | None — no `INTERNET` permission / لا توجد صلاحية إنترنت أصلًا |
| **License / الترخيص** | [GNU GPL v3 (GPL-3.0)](LICENSE) |

**الإصدار 0.2.6** · versionCode 10 · APK **2,157,359 بايت** · `SHA-256 06045c3396b463bcb6edc041b2505c051aeb26a4aa1f188673b52aae8ea8ff90` · أندرويد ٨.٠+

---

## خرائط المعمار — Architecture maps

[![نظرة عامة على المعمار](docs/diagrams/awraqi-architecture-overview-en.jpg)](docs/diagrams/awraqi-architecture-overview-en.jpg)

نظرة عامة على المعمار: من شاشة الدخول لحد الشاشات، وكل حاجة بتشتغل على الجهاز.

[![طبقات المعمار](docs/diagrams/awraqi-architecture-layers-ar.jpg)](docs/diagrams/awraqi-architecture-layers-ar.jpg)

طبقات التطبيق: العرض، والحالة، والمنطق، والبيانات، والتخزين، ونظام أندرويد، بنفس ترتيب الكود.

[![مسارات البناء والبيانات والإشعارات](docs/diagrams/awraqi-paths-ar.jpg)](docs/diagrams/awraqi-paths-ar.jpg)

المسارات الثلاثة: البناء، والبيانات، والإشعارات، من أول خطوة لآخرها.

---

## فهرس الحزمة — Package index

| الملف | إيه فيه |
| --- | --- |
| [README.md](README.md) | الملف ده |
| [ANDROID-STRUCTURE.md](docs/ANDROID-STRUCTURE.md) | شجرة المشروع الحقيقية، أسطر كل ملف، وتدفّق البيانات والتنبيهات والتخزين |
| [ROADMAP.md](docs/ROADMAP.md) | الخطة وحالة كل مرحلة |
| [INSTALL.md](docs/INSTALL.md) | التثبيت والتحديث والأذون والإزالة |
| [TERMS.md](docs/TERMS.md) | شروط الاستخدام (فيها سلامة الأطفال) |
| [PRIVACY.md](docs/PRIVACY.md) · [PRIVACY.html](docs/PRIVACY.html) | سياسة الخصوصية |
| [CODE_OF_CONDUCT.md](docs/CODE_OF_CONDUCT.md) | مدونة سلوك المساهمين |
| [CHILD_SAFETY.md](docs/CHILD_SAFETY.md) | سلامة الأطفال وعدم الاستغلال |
| [CHANGELOG.md](docs/CHANGELOG.md) | سجل التغييرات |
| [LICENSE](LICENSE) | GNU GPL v3.0 كامل |
| [screenshots/](docs/screenshots/) | ٦ صور من تليفون المستخدم (من 0.2.3) |
| [Releases](https://github.com/eslamhafez1412/Awraqi/releases) | ملف الـAPK بيتنزّل من هنا (مفيش APK في المستودع نفسه) |
| [SHA256SUMS.txt](docs/SHA256SUMS.txt) | بصمة الـAPK |

---

# عربي

## ١) بيعمل إيه

**في جملة:** بيقولك إيه اللي محتاجه والفلوس والوقت والمكان لأي ورقة حكومية مصرية، وبيتابع صلاحية أوراقك وينبهك قبل ما تنتهي.

تختار الخدمة وتلاقي: المستندات المطلوبة، الرسوم، المدة، المكان، ولينك الصفحة الرسمية. وبتسجّل أوراقك أنت بتاريخ الانتهاء، والتطبيق بيحسب الأيام الباقية وينبهك قبلها بشهر. كله أوفلاين، من غير حساب، ومن غير ما حاجة تخرج من تليفونك.

## ٢) الشاشات

| الشاشة | بتعمل إيه | إزاي توصلها |
| --- | --- | --- |
| **أوراقي** | أوراقك بالأيام الباقية، وورقة منتهية بتبان ببادج «منتهية» + عدد الأيام | أول تاب |
| **الخدمات** | ٤٤ خدمة، بحث عربي/إنجليزي، فلترة بالفئة، بانر مصر الرقمية | تاب «الخدمات» |
| **تفاصيل الخدمة** | مستندات، رسوم، مدة، مكان، ملاحظات، لينكات رسمية، مصدر وتاريخ تحقق | اضغط على خدمة |
| **الكالندر** | شهر كامل بأيام الانتهاء + «اللي جاي» ٣٠/٦٠/٩٠ يوم | تاب «الكالندر» |
| **الإشعارات** | إشعارات محلية من أوراقك، تعليم كمقروء | الجرس فوق |
| **الإعدادات** | اللغة · المظهر (فاتح/ليلي/حسب النظام) · التنبيهات · الخصوصية · عن التطبيق | تاب «الإعدادات» |
| **أضف ورقة** | نوع + اسم + تاريخ الإصدار وتاريخ الانتهاء **من كالندر** (مفيش كتابة تاريخ بالإيد) | زرار «أضف ورقة» |

## ٣) الجديد في 0.2.6

- **نصوص العدّاد اتصلّحت:** «باقي ٠ يوم» اتشالت — ٠ يوم بقت **«تنتهي النهارده»**، ١ **«تنتهي بكرة»**، ٢ **«باقي يومين»**، ٣–١٠ **«باقي N أيام»**، ١١+ **«باقي N يوم»**.
- **أيقونة إشعار مخصصة** (`ic_stat_awraqi`) بدل أيقونة التطبيق الملوّنة اللي كانت بتطلع مربع أبيض.
- **جسم الإشعار** بقى «ينتهي في ٢٤ ديسمبر ٢٠٢٦» في سطرين بدل ثلاثة.
- **دالة `daysText()` واحدة** لكل نصوص العدّاد في الشاشات والإشعارات، ومعاها `DaysTextTest`.

## ٣-ب) اللي قبله — 0.2.5

- **وضع ليلي** ببالِت مشتق من ألوان الهوية، بيتبع النظام أو اختيارك.
- **مفتاح المظهر** في الإعدادات: فاتح · ليلي · حسب النظام (الافتراضي حسب النظام)، بيتحفظ وبيتطبق فورًا.
- **كالندر بدل كتابة التاريخ:** حقلين التاريخ بقوا للقراءة بس، والضغط عليهم بيفتح كالندر بأسماء شهور وأيام عربية، والأسبوع يبدأ بالأحد من اليمين.
- **الورقة المنتهية واضحة:** بادج «منتهية» + «منتهية من ٣٦٥ يوم».
- **سهم الرجوع** في تفاصيل الخدمة بقى في اتجاه RTL الصح.
- **خانة البحث** في الوضع الليلي بقى ليها خلفية وحدود واضحة.
- **R8 مفعّل:** الـAPK نزل من **11,433,271** لـ**2,155,559** بايت (نسخة 0.2.5).

## ٤) الأذون — من الـAPK نفسه

| الإذن | ليه | لو رفضته |
| --- | --- | --- |
| `POST_NOTIFICATIONS` | إذن الإشعارات (أندرويد ١٣+) — من غيره مفيش تنبيه يظهر | التنبيهات مش هتظهر، والسويتش هيوريك إنها مقفولة وإزاي تفتحها |
| `WAKE_LOCK` | تصحّي الجهاز لحظة التنبيه | التنبيه ممكن يتأخر |
| `ACCESS_NETWORK_STATE` | تقرا حالة الشبكة بس، مابتفتحش اتصال | مفيش تأثير |
| `RECEIVE_BOOT_COMPLETED` | ترجّع جدولة التنبيهات بعد إعادة التشغيل | التنبيهات تقف لحد ما تفتح التطبيق |
| `FOREGROUND_SERVICE` | الفحص اليومي يخلص من غير انقطاع | الفحص ممكن يتأخر |
| `DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | صلاحية داخلية للتطبيق نفسه | مفيش |

**٦ أذون، ومفيش `android.permission.INTERNET`.** متحقق بأمر `aapt2 dump permissions` على الـAPK المبني، مش من الكود.

## ٥) الخصوصية — اللي التطبيق بيعمله فعلًا

- **بيتخزن على الجهاز:** الأوراق (النوع، الاسم، تاريخ الإصدار، تاريخ الانتهاء) + الإعدادات (اللغة، الموافقة على شاشة البداية، اختيار المظهر) + الإشعارات المولّدة محليًا.
- **فين:** في تخزين التطبيق الخاص (`SharedPreferences`)، مفيش سيرفر ولا نسخة سحابية، والنسخ الاحتياطي مقفول (`allowBackup=false`).
- **التشفير:** بيانات الأوراق **مشفّرة AES-GCM** بمفتاح ٢٥٦-بت جوه **Android Keystore** وغير قابل للاستخراج. الإعدادات (اللغة والمظهر والموافقة) مخزّنة كقيم عادية مش مشفّرة — لأنها مش بيانات شخصية.
- **مفيش شبكة:** مفيش صلاحية إنترنت، والتطبيق مش قادر يتصل بأي مكان. اللينكات الرسمية بتفتح في المتصفح، والمتصفح هو اللي بيتصل.
- **مفيش تتبع:** لا تحليلات، لا إعلانات، لا معرّفات، لا مكتبات بتجمع استخدام.
- **بتروح مع المسح:** مسح التطبيق أو بياناته بيمسح الأوراق والمفتاح نهائيًا، ومفيش استرجاع.

## ٦) المحتوى

٤٤ خدمة في ٨ فئات · ١١٤ لينك رسمي · ٧ رسوم متحققة (الجواز ٧٠٥، بدل فاقد/تالف ١١٥٥، المستعجل +١٠٠، المميز +٥٠٠، تصديق الخارجية ١١٥/٤١٠، تصريح عمل ١٠٠٠، تجديد ١٠٠+٤١٠٠). أي رقم الجهة منشوراه بنص صريح بيتكتب «متحقق من مصدر رسمي»، وأي حاجة مش منشورة بتتكتب **«غير مؤكد»** من غير اختراع رقم.

## ٧) البناء

```bash
export ANDROID_HOME=/path/to/android-sdk
export AQ_KEYSTORE=/path/to/release.jks AQ_STORE_PASS=*** AQ_KEY_ALIAS=awraqi AQ_KEY_PASS=***
./gradlew assembleRelease      # Gradle Wrapper 8.9، R8 مفعّل
./gradlew testDebugUnitTest    # BootTest + AlertsStateTest + DaysTextTest + RenderShotTest
```
المتطلبات: JDK 17 · Android SDK 35 · Build-Tools 35.0.0. مفيش Gradle لازم يكون متثبت.

**مصدر البيانات:** نسخة الويب `awraqi/src/data/services.json` هي المصدر، و`node tools/sync-android.mjs` (أو `--check`) بيزامن نسخة الأندرويد.

**R8:** مفعّل مع ٥ قواعد keep في `app/proguard-rules.pro`: `CheckWorker` (بيتبني بالانعكاس من WorkManager)، موديلات `data.**`، `Store` (مسار التشفير)، `MainActivity`، ومنع تحذيرات JetBrains.

## ٨) اللي لسه ناقص (بصراحة)

1. **التجربة على جهاز:** **0.2.5 اتجربت فعليًا على تليفون المستخدم** — إضافة ورقة، قفل وفتح التطبيق، تعديل وحذف، والإشعار ظهر. **0.2.6 هي نفس الكود + إصلاحات الإشعارات (نص العدّاد، أيقونة الإشعار، جسم الإشعار) ولسه ما عدّتش نفس الجولة على جهاز** — متحقق منها بالبناء والتوقيع والاختبارات والرسم.
2. **أشرطة النظام على أندرويد ١٥:** الألوان بقت deprecated والنظام بيفرض edge-to-edge؛ أيقونات الشريط بتتظبط، لكن لون الشريط نفسه ممكن مايتطبقش على ١٥+.
3. **صور من التليفون:** الست صور في الحزمة من 0.2.3 (قبل الوضع الليلي والكالندر)؛ محتاجة تتحدث من 0.2.6.
4. **الوضع الليلي في شاشة البداية والصلاحيات:** بياخدوا ألوان الثيم، بس مش مصوّرين.
5. **Lint:** ٠ أخطاء · ٢١ تحذير/ملاحظة، والتحذيرات الشكلية مسجّلة ومش متصلّحة.
6. **مفيش نشر على أي متجر** — بطلب المستخدم.

## ٩) الترخيص

**GNU General Public License v3.0 (GPL-3.0)** — الكود مفتوح والمصدر متاح، وأي عمل مشتق موزّع يفضل بنفس الرخصة ويذكر المصدر.

**Copyright (C) 2026 Eslam Hafez — أوراقي (Awraqi)**

النص الكامل للرخصة: [LICENSE](LICENSE) · الشرح بالعربي: [docs/LICENSE-AR.md](docs/LICENSE-AR.md)

بيانات الخدمات من مصادر حكومية منشورة ومذكورة جوه التطبيق.

**Designed by Eslam Hafez**

---

# English

## 1) What it does

Pick a service and you get the documents to bring, the fee, the duration, the place, and a link to the official page. You also record your own documents with their expiry dates, and the app counts the days left and reminds you a month ahead. Fully offline, no account, nothing leaving your phone.

## 2) Screens

| Screen | What it does | How to reach it |
| --- | --- | --- |
| **My papers** | Your papers with days left; an expired paper shows an **"Expired"** badge plus the day count | First tab |
| **Services** | 44 services, Arabic/English search, category filter, Digital Portal banner | "Services" tab |
| **Service detail** | Documents, fee, duration, place, notes, official links, source and verified date | Tap a service |
| **Calendar** | A full month with expiry days, plus "coming up" at 30/60/90 days | "Calendar" tab |
| **Notifications** | Local notices generated from your papers | The bell |
| **Settings** | Language · Appearance (light/dark/system) · Alerts · Privacy · About | "Settings" tab |
| **Add paper** | Type + label + issue and expiry dates **from a calendar** (no typed dates) | "Add paper" button |

## 3) New in 0.2.6

- **Countdown wording fixed:** "0 days left" is gone — 0 = **"expires today"**, 1 = **"expires tomorrow"**, 2 = **"2 days left"**, 3–10 **"N days left"**, 11+ **"N days"**.
- **Dedicated notification icon** (`ic_stat_awraqi`) instead of the coloured launcher icon that rendered as a white square.
- **Notification body** is now "expires on 24 December 2026" in two lines instead of three.
- **One `daysText()` function** drives every countdown string in the UI and the notification, covered by `DaysTextTest`.

## 3b) Previous — 0.2.5

- **Dark mode** with a palette derived from the brand colours; follows the system or your choice.
- **Appearance control** in Settings: Light · Dark · System (default System), persisted and applied instantly.
- **Calendar instead of typed dates:** both date fields are read-only and open a calendar with Arabic month and day names, week starting Sunday on the right.
- **Expired papers are unmistakable:** an "Expired" badge plus "expired N days ago".
- **Back arrow** in service detail now points the right way in RTL.
- **Search field** in dark mode now has a visible background and border.
- **R8 enabled:** the APK went from **11,433,271** to **2,155,559 bytes**.

## 4) Permissions — read from the APK

Six permissions: `POST_NOTIFICATIONS`, `WAKE_LOCK`, `ACCESS_NETWORK_STATE`, `RECEIVE_BOOT_COMPLETED`, `FOREGROUND_SERVICE`, and the app-internal `DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`. **There is no `android.permission.INTERNET`** — verified with `aapt2 dump permissions` on the built APK, not from source.

## 5) Privacy — what the app actually does

- **Stored on device:** papers (type, label, issue date, expiry date), settings (language, first-run agreement, appearance choice) and locally generated notifications.
- **Where:** the app's private `SharedPreferences`. No server, no cloud copy, backup disabled (`allowBackup=false`).
- **Encryption:** paper data is **AES-GCM** encrypted with a 256-bit key held in the **Android Keystore**, non-extractable. Settings (language, appearance, agreement) are stored as plain values because they are not personal data.
- **No network:** no internet permission; the app cannot reach anywhere. Official links open in your browser, which makes the request.
- **No tracking:** no analytics, ads, identifiers or usage-collecting libraries.
- **Gone when cleared:** uninstalling or clearing app data deletes the papers and the key permanently, with no recovery.

## 6) Content

44 services in 8 categories · 114 official links · 7 verified fees. A figure the authority publishes explicitly is marked verified; anything unpublished is written as **"Not verified"** with no invented number.

## 7) Build

```bash
export ANDROID_HOME=/path/to/android-sdk
export AQ_KEYSTORE=/path/to/release.jks AQ_STORE_PASS=*** AQ_KEY_ALIAS=awraqi AQ_KEY_PASS=***
./gradlew assembleRelease      # Gradle Wrapper 8.9, R8 on
./gradlew testDebugUnitTest    # BootTest + AlertsStateTest + DaysTextTest + RenderShotTest
```
Requires JDK 17, Android SDK 35, Build-Tools 35.0.0. No local Gradle needed.

**Data source:** the web build (`awraqi/src/data/services.json`) is the source; `node tools/sync-android.mjs` (or `--check`) syncs the Android asset.

**R8:** enabled with five keep rules in `app/proguard-rules.pro`: `CheckWorker` (instantiated reflectively by WorkManager), `data.**` models, `Store` (the encryption path), `MainActivity`, and a JetBrains-annotations `-dontwarn`.

## 8) What is still open (plainly)

1. **Device testing:** **0.2.5 was verified on the user's phone** — a paper was added, the app closed and reopened, the paper edited and deleted, and the notification fired. **0.2.6 is the same code plus the notification fixes (countdown wording, notification icon, notification body) and has not been through that device pass yet** — it is verified by build, signature, tests and renders.
2. **System bars on Android 15:** the colour APIs are deprecated and the system enforces edge-to-edge; bar icons follow the theme, but the bar colour may not apply on 15+.
3. **Screenshots:** the six images are from 0.2.3 (before dark mode and the calendar); they still need re-shooting on 0.2.6.
4. **Dark mode on the splash and disclosure screens:** they follow the theme colours but are not captured.
5. **Lint:** 0 errors · 21 warnings/information, cosmetic ones logged and not fixed.
6. **No store publishing** — at the user's request.

## 9) Licence

**GNU General Public License v3.0 (GPL-3.0)** — open source, source available, distributed derivatives stay under the same licence with attribution.

**Copyright (C) 2026 Eslam Hafez — Awraqi (أوراقي)**

Full text: [LICENSE](LICENSE) · Arabic explanation: [docs/LICENSE-AR.md](docs/LICENSE-AR.md)

Service data is compiled from published government sources cited in the app.

**Designed by Eslam Hafez**
