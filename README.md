# أوراقي — Awraqi

![license](docs/badges/license.svg) ![platform](docs/badges/platform.svg) ![kotlin](docs/badges/kotlin.svg) ![release](docs/badges/release.svg) ![version](docs/badges/version.svg) ![apk size](docs/badges/size.svg) ![min android](docs/badges/min-android.svg) ![target android](docs/badges/target-android.svg) ![no internet](docs/badges/no-internet.svg) ![offline](docs/badges/offline.svg)

**تطبيق أندرويد لأوراقك الحكومية المصرية: ٤٤ خدمة بمستنداتها ورسومها ومدتها ومكانها، ومتابعة صلاحية أوراقك بتنبيه قبل ما تنتهي. من غير حساب، من غير خادم، ومفيش صلاحية إنترنت أصلًا؛ لينك التحديثات يفتح متصفحك من الإعدادات.**

[English](#english) · [عربي](#عربي)

<img src="docs/store/feature-graphic-1024x500.png" alt="Awraqi — أوراقي" width="100%">

| | |
| --- | --- |
| **المطوّر** | Eslam Hafez |
| **معرّف الحزمة** | `com.eslam.awraqi` |
| **المنصة** | أندرويد 8.0+ (API 26+) · هدف 35 (أندرويد 15) |
| **الإنترنت** | مفيش صلاحية `INTERNET` أصلًا — لينك التحديثات يفتح متصفحك |
| **الإصدار في الكود** | 0.2.9 (versionCode 13) |
| **تنزيل الـAPK** | [Awraqi 0.2.9](https://github.com/eslamhafez1412/Awraqi/releases/tag/v0.2.9) |
| **الترخيص** | [GNU GPL v3](LICENSE) |
| **الخصوصية** | [docs/PRIVACY.md](docs/PRIVACY.md) · [صفحة منشورة](https://eslamhafez1412.github.io/Awraqi/docs/PRIVACY.html) |

---

# عربي

## ١) بيعمل إيه

تختار الخدمة الحكومية اللي محتاجها، فتلاقي **المستندات المطلوبة، الرسوم، المدة، المكان، ولينك الصفحة الرسمية**. وتسجّل أوراقك أنت بتاريخ الانتهاء، والتطبيق يحسب الأيام الباقية وينبهك قبلها بشهر. كل ده على الجهاز، من غير حساب ومن غير ما حاجة تخرج من تليفونك.

## ٢) الشاشات

| أوراقي | الخدمات | تفاصيل الخدمة | الإعدادات |
| --- | --- | --- | --- |
| [![أوراقي](docs/screenshots/papers-ar-day.png)](docs/screenshots/papers-ar-day.png) | [![الخدمات](docs/screenshots/services-ar-day.png)](docs/screenshots/services-ar-day.png) | [![تفاصيل الخدمة](docs/screenshots/detail-ar-day.png)](docs/screenshots/detail-ar-day.png) | [![الإعدادات](docs/screenshots/settings-ar-day.png)](docs/screenshots/settings-ar-day.png) |

| أوراقي بالوضع الليلي | الإعدادات بالوضع الليلي |
| --- | --- |
| [![أوراقي ليلي](docs/screenshots/papers-ar-night.png)](docs/screenshots/papers-ar-night.png) | [![الإعدادات ليلي](docs/screenshots/settings-ar-night.png)](docs/screenshots/settings-ar-night.png) |

الصور كلها في [docs/screenshots/](docs/screenshots/) — ٣٢ صورة لـ0.2.7: ٨ شاشات، عربي وإنجليزي، نهاري وليلي. **ودي مش صور من تليفون**: مرسومة من كود الواجهة نفسه باختبارات الرسم. الصور القديمة من 0.2.3 محفوظة في `docs/screenshots/archive-0.2.3/`.

| الشاشة | بتعمل إيه | إزاي توصلها |
| --- | --- | --- |
| **أوراقي** | أوراقك بالأيام الباقية، وورقة منتهية بتبان ببادج «منتهية» + عدد الأيام | أول تاب |
| **الخدمات** | ٤٤ خدمة، بحث عربي/إنجليزي، فلترة بالفئة | تاب «الخدمات» |
| **تفاصيل الخدمة** | مستندات، رسوم، مدة، الجهة، ملاحظات، لينكات رسمية، المصدر وتاريخ المراجعة | اضغط على خدمة |
| **الكالندر** | شهر كامل بأيام الانتهاء + «اللي جاي» ٣٠/٦٠/٩٠ يوم | تاب «الكالندر» |
| **الإشعارات** | إشعارات محلية من أوراقك، وعلّم الكل كمقروء | الجرس فوق |
| **الإعدادات** | اللغة · المظهر · النسخة الاحتياطية · التنبيهات · الخصوصية · عن التطبيق | تاب «الإعدادات» |
| **أضف ورقة** | نوع + اسم + تاريخ الإصدار وتاريخ الانتهاء **من كالندر جوه التطبيق** (مفيش كتابة تاريخ بالإيد) | زرار «أضف ورقة» |

## ٣) الأوراق

- **إضافة وتعديل وحذف**، والنوع من قايمة أنواع جاهزة، والاسم اختياري (لو سيبته فاضي بيتكتب نوع الورقة).
- **تاريخان:** الإصدار والانتهاء، الاتنين بيتفتحوا كالندر مكتوب جوه التطبيق (شهور وأيام عربية، الأسبوع يبدأ بالأحد من اليمين، وبيقلب LTR في الإنجليزي).
- **تحقق:** الانتهاء لازم بعد الإصدار، ولو التاريخ في الماضي بتظهر ملاحظة محايدة مش خطأ.
- **العدّاد بالقواعد العربية الصح:** «تنتهي النهارده» · «تنتهي بكرة» · «باقي يومين» · «باقي N أيام» (٣–١٠) · «باقي N يوم» (١١+). والمنتهي بيتعكس بنفس القاعدة: «انتهت إمبارح» · «منتهية من يومين» · «منتهية من N يوم».
- **الورقة المنتهية** بتبان ببادج ممتلئ وعدد الأيام اللي عدّت.

## ٤) الخدمات

- **٤٤ خدمة** في ٨ فئات: أحوال مدنية (١٢) · جوازات وهجرة (٤) · مرور ورخص (٨) · توثيق وشهر عقاري (١١) · محاكم (٥) · قوى عاملة (٢) · مشروعات (١) · ضرائب (١).
- **بحث** عربي وإنجليزي بمساواة ذكية (بيتجاهل التشكيل والتطويل، وبيوحّد أ/إ/آ ← ا، ى ← ي، ة ← ه).
- **شرائح الفئات** الثمانية + «الكل».
- **شاشة الخدمة:** المستندات المطلوبة، الرسوم، المدة، الجهة المسؤولة، الملاحظات، ولينكات رسمية مصنّفة (صفحة الخدمة · البوابة · الجهة · جدول الرسوم · الفروع · عن الخدمة)، ومعاها **المصدر وتاريخ آخر تحديث للبيانات**، و**«آخر مراجعة»** — والـ٤٤ خدمة دلوقتي حالتها «غير مُراجَع»، وأي خدمة تعدّي عليها ٦ شهور من غير مراجعة بتاخد علامة «محتاج مراجعة».
- **بيانات الخدمات مصدرها واحد:** `src/data/services.json` للويب و`android/app/src/main/assets/services.json` للأندرويد، والسكربت `tools/sync-android.mjs --check` بيفشل لو اختلفوا.

## ٥) الكالندر

شهر كامل، أيام الانتهاء معلّمة، النهارده معلّم، والضغط على يوم بيوريك أوراق اليوم ده، وتحته «اللي جاي»: ٣٠ و٦٠ و٩٠ يوم.

## ٦) الإشعارات

- تنبيه محلي لكل ورقة عند عتبات **٣٠ و٧ ويوم واحد ويوم الانتهاء**، ومرة واحدة بعد الانتهاء — من غير إشعار يومي متكرر. تفاصيل الورقة لا تظهر على شاشة القفل.
- فحص يومي بـ`WorkManager`، والجدولة بترجع تلقائيًا بعد إعادة تشغيل الموبايل.
- قناة خاصة `awraqi_expiry` وأيقونة أحادية اللون `ic_stat_awraqi`.
- شاشة إشعارات جوه التطبيق بعدد غير المقروء، و«علّم الكل كمقروء».
- سويتش التنبيهات بيقرا الحالة الحقيقية (إشعارات النظام + الإذن)، ولو مقفولة بيوديك لإعدادات النظام، والحالة بتتحدّث أول ما ترجع.

## ٧) النسخة الاحتياطية المشفّرة بمفتاح استرجاع

- **مفتاح استرجاع** 32 بايت عشوائية، بيتعرض **52 حرف** في مجموعات من أربعة (Crockford Base32)، وبيتولّد مرة واحدة وبيتخزن **مشفّر** بمفتاح الـKeystore — مش نص صريح.
- **تصدير:** ملف واحد في المكان اللي تختاره أنت، صيغة `AWRAQI-BACKUP-2`: الهيدر + `kdfId` + عدد الدورات + مِلح 16 بايت لكل ملف + الـIV + ciphertext. المفتاح بيتشتق بـ**PBKDF2-HMAC-SHA256 بعدد 210,000 دورة**، والتشفير **AES-256-GCM**.
- **استيراد:** التطبيق بيطلب مفتاح الاسترجاع، بيشتق المفتاح بالملح اللي في الملف، وبيفك. **الملف بيفتح على تليفون تاني**، وبعد مسح بيانات التطبيق، وبعد ما التطبيق يتشال ويتنزّل تاني.
- الدمج بالـid: الموجود على الجهاز بيفضل زي ما هو، والناقص بس بيتضاف — مفيش تكرار ومفيش ضياع.

> **اللي لازم تعرفه:** مفتاح الاسترجاع هو الطريق الوحيد للملف. لو ضاع، الملف مش هيتفك، ومفيش استرجاع من عندنا.

## ٨) الخصوصية

- **مفيش جمع بيانات، مفيش حسابات، مفيش تتبع، مفيش إعلانات، ومفيش صلاحية إنترنت أصلًا؛ لينك التحديثات يفتح متصفحك من الإعدادات.**
- **سياسة خصوصية كاملة جوه التطبيق** بـ١٢ قسم بالعربي والإنجليزي، بتتقرا أوفلاين من الإعدادات أو من شاشة «قبل ما تبدأ»، وفي آخرها لينك الصفحة المنشورة على الويب.
- **شاشة أول تشغيل** بتشرح الخصوصية والأذون الخمسة قبل الموافقة، والموافقة بتتحفظ على الجهاز.

## ٩) الصلاحيات — خمسة، ومفيش شبكة

| الصلاحية | ليه |
| --- | --- |
| `POST_NOTIFICATIONS` | إظهار التنبيه على أندرويد ١٣+، وبيتطلب أول مرة تشغّل التنبيهات |
| `WAKE_LOCK` | تصحي الجهاز لحظة الفحص اليومي عشان التنبيه يظهر في معاده |
| `RECEIVE_BOOT_COMPLETED` | ترجّع جدولة التنبيهات بعد إعادة التشغيل |
| `FOREGROUND_SERVICE` | الفحص اليومي يخلص من غير ما يتقطع |
| `DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | صلاحية داخلية للتطبيق، مش بتوصل لتطبيق تاني |

**مفيش `INTERNET`.** لينك «التحديثات» في الإعدادات يفتح صفحة أحدث إصدار في متصفحك؛ مفيش أي بيانات بتغادر جهازك. `ACCESS_NETWORK_STATE` اللي كانت جاية من مكتبة `WorkManager` لسه متشالة من المانيفست المدموج بـ`tools:node="remove"`. اللينكات الرسمية بتفتح في المتصفح بتاعك، والمتصفح هو اللي بيتصل.

## ١٠) التخزين والتشفير

- الأوراق والإشعارات بتتخزن JSON مشفّر **AES-GCM 256** في `SharedPreferences`، والمفتاح ٢٥٦-بت متولّد جوه **Android Keystore** ومعلّم كغير قابل للاستخراج.
- لو فشل فك التشفير لأي سبب، التطبيق بيوقف الحفظ ويعرض خطأ واضح بدل ما يكتب فوق البيانات المشفّرة — البيانات ما بتتمسحش بصمت.
- `allowBackup=false`: مفيش نسخة سحابية ولا خادم.
- **مفتاح الاسترجاع** بيتخزن مشفّر بمفتاح الـKeystore في نفس الـ`SharedPreferences`، ومش بيتكتب في أي لوج.
- اللغة والموافقة والمظهر قيم عادية في نفس الـ`SharedPreferences`.
- مسح بيانات التطبيق = مسح البيانات + المفتاح = استرجاع مستحيل.

## ١١) الرسوم — إيه اللي متحقق وإيه اللي لأ

- **٧ خدمات** فيها رقم رسوم منشور على صفحة رسمية، وبيتعرض زي ما هو ومعلّم إنه **رسمي**.
- **٣٧ خدمة** الصفحة الرسمية بتاعتها مش ناشرة رقم، فمكتوب **«غير مؤكد»** — مفيش رقم مخترع. والخدمات المرورية بتوديك على **جدول الرسوم الرسمي** بدل ما تعرض رقم (٨ لينكات جداول رسوم).
- **المدة:** ٦ خدمات بمدة منشورة، و٣٨ «غير مؤكد».
- **١٢٢ لينك رسمي** في البيانات كلها، وكل خدمة ليها لينك صفحة رسمية واحدة على الأقل (`linksVerifiedAt`: 2026-12-25).

## ١٢) الخدمات الـ٤٤

الرسوم اللي جنبها **✓** منشورة على صفحة رسمية. الباقي «غير مؤكد» ومحتاج تتأكد في المكتب أو على 16582 قبل ما تروح.

#### أحوال مدنية (12)

| الخدمة | الرسوم | الصفحة الرسمية |
| --- | --- | --- |
| بطاقة رقم قومي لأول مرة | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/63) |
| تجديد بطاقة الرقم القومي | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/61) |
| بدل فاقد بطاقة رقم قومي | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/62) |
| بدل تالف بطاقة رقم قومي | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/64) |
| تغيير بيانات بطاقة الرقم القومي | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/65) |
| قيد عائلي مطبوع مسبقًا | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/66) |
| شهادة ميلاد مميكنة لأول مرة | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/7) |
| شهادة ميلاد مميكنة (نسخة) | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/29) |
| شهادة وفاة مميكنة | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/8) |
| وثيقة زواج مميكنة | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/10) |
| وثيقة طلاق مميكنة | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/30) |
| فيش جنائي مستعجل (صحيفة حالة جنائية) | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/14) |

#### جوازات وهجرة (4)

| الخدمة | الرسوم | الصفحة الرسمية |
| --- | --- | --- |
| جواز سفر مميكن جديد | 705 جنيه ✓ | [افتح](https://moi.gov.eg/passports/home/getpassport) |
| جواز سفر عاجل (تسليم يوم العمل التالي) | 705 جنيه + 100 جنيه مقابل الخدمة العاجلة ✓ | [افتح](https://moi.gov.eg/passports/home/getpassport) |
| جواز سفر مميز (نفس اليوم) | 705 جنيه + 500 جنيه مقابل الخدمة المميزة ✓ | [افتح](https://moi.gov.eg/passports/home/getpassport) |
| جواز سفر بدل فاقد أو تالف | 1155 جنيه ✓ | [افتح](https://moi.gov.eg/passports/home/getpassport) |

#### مرور ورخص (8)

| الخدمة | الرسوم | الصفحة الرسمية |
| --- | --- | --- |
| إصدار أو تجديد رخصة قيادة خاصة | غير مؤكد | [افتح](https://traffic.moi.gov.eg/Arabic/OurServices/InfoServices/TrafficLaw/Pages/Fees-tax-table.aspx) |
| بدل فاقد رخصة قيادة | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/46) |
| بدل تالف رخصة قيادة | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/45) |
| تجديد رخصة مركبة بدون فحص | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/44) |
| بدل فاقد رخصة تسيير مركبة | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/50) |
| بدل تالف ملصق إلكتروني | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/47) |
| شهادة براءة ذمة من المخالفات المرورية | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/92) |
| دفع مخالفات المرور إلكترونيًا | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/91) |

#### شهر عقاري وتوثيق (11)

| الخدمة | الرسوم | الصفحة الرسمية |
| --- | --- | --- |
| توكيل رسمي عام | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/37) |
| توكيل رسمي عام شامل (عام + بنوك) | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/38) |
| توكيل عام مخصص | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/13) |
| توكيل عام قضايا | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/40) |
| توكيل خاص ببيع سيارة | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/39) |
| توكيل في الأمور الزوجية | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/33) |
| توكيل رسمي عام في الضرائب | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/36) |
| توكيل رسمي عام في صرف المعاش | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/34) |
| توكيل رسمي عام في الرهن العقاري | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/35) |
| عقد بيع سيارة موثق | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/151) |
| عقد إيجار موثق | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/138) |

#### قضاء وأحكام (5)

| الخدمة | الرسوم | الصفحة الرسمية |
| --- | --- | --- |
| إعلام وراثة | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/93) |
| صورة رسمية من حكم | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/95) |
| صيغة تنفيذية لحكم | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/94) |
| شهادة واقع الجدول | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/96) |
| قرار وصاية | غير مؤكد | [افتح](https://www.khadamatmisr.gov.eg/node/98) |

#### تصديقات الخارجية (1)

| الخدمة | الرسوم | الصفحة الرسمية |
| --- | --- | --- |
| تصديق وزارة الخارجية على المستندات | 115 جنيه للتصديق العادي و410 جنيه للتصديق التجاري ✓ | [افتح](https://www.mfa.gov.eg/ar/RatificationOffices/AuthenticationProcedure) |

#### عمل وتصاريح (2)

| الخدمة | الرسوم | الصفحة الرسمية |
| --- | --- | --- |
| تصريح عمل للأجانب | 1000 جنيه لجميع الأجانب بصفة عامة ✓ | [افتح](https://www.manpower.gov.eg/Foreignworkpermits.html) |
| تجديد تصريح عمل للأجانب | 100 جنيه لجميع الأجانب (50 جنيه لرعايا الدول العربية) + 4100 جنيه ضريبة نوعية ودمغات ✓ | [افتح](https://www.manpower.gov.eg/Foreignworkpermits.html) |

#### ضرائب (1)

| الخدمة | الرسوم | الصفحة الرسمية |
| --- | --- | --- |
| البطاقة الضريبية | غير مؤكد | [افتح](https://www.eta.gov.eg/) |

## ١٣) البناء والاختبارات

```bash
cd android
export ANDROID_HOME=/path/to/android-sdk
export AQ_KEYSTORE=/path/to/release.jks AQ_STORE_PASS=*** AQ_KEY_ALIAS=awraqi AQ_KEY_PASS=***
./gradlew assembleRelease      # Gradle Wrapper 8.9 · R8 مفعّل
./gradlew testDebugUnitTest    # BootTest · AlertsStateTest · DaysTextTest · BackupTest · RenderShotTest
```

**المتطلبات:** JDK 17 · Android SDK 35 · Build-Tools 35.0.0 · AGP 8.6.1 · Kotlin 2.0.21 · Compose BOM 2024.09.03. Gradle نفسه مش لازم يكون متثبت (الـwrapper موجود).

**٥ ملفات اختبار:** `BootTest` (بداية التشغيل وتحميل البيانات) · `AlertsStateTest` (حالة التنبيهات) · `DaysTextTest` (نص العدّاد وصيغ الجمع) · `BackupTest` (١٢ اختبار: فتح على جهاز تاني، مفتاح غلط، المِلح، الهيدر، الدمج) · `RenderShotTest` (بيرسم شاشات نهاري/ليلي/RTL كأداة معاينة).

## ١٤) بنية المستودع

```
android/                    تطبيق أندرويد (Kotlin + Jetpack Compose)
├── app/src/main/java/…    ٢٩ ملف Kotlin · ٣٠٧٤ سطر
├── app/src/main/assets/    services.json — ٤٤ خدمة · ٨ فئات
└── app/src/test/java/…     ٥ ملفات اختبار · ٦٢٣ سطر

src/                        تطبيق الويب (PWA): index.html · js/ · css/ · icons/ · sw.js · manifest
tools/                      build.mjs · sync-android.mjs · check-links.mjs · serve.mjs · shots.mjs
scripts/deploy.mjs          نشر الويب على Cloudflare Pages
tests/data.test.mjs         اختبار بيانات الخدمات
assets/                     ملفات المصدر (لوجو)
docs/                       التوثيق: CHANGELOG · PRIVACY · TERMS · INSTALL · ROADMAP · store · screenshots · diagrams
```

التفصيل الكامل لكل ملف وسطره: [docs/ANDROID-STRUCTURE.md](docs/ANDROID-STRUCTURE.md).

## ١٥) خرائط المعمار

الخرائط دي من صاحب المشروع، وبتوصف بنية **0.2.6**، وسايبينها زي ما هي.

[![نظرة عامة على المعمار](docs/diagrams/awraqi-architecture-overview-en.jpg)](docs/diagrams/awraqi-architecture-overview-en.jpg)

نظرة عامة على المعمار: من شاشة الدخول لحد الشاشات، وكل حاجة بتشتغل على الجهاز.

[![طبقات المعمار](docs/diagrams/awraqi-architecture-layers-ar.jpg)](docs/diagrams/awraqi-architecture-layers-ar.jpg)

طبقات التطبيق: العرض، والحالة، والمنطق، والبيانات، والتخزين، ونظام أندرويد، بنفس ترتيب الكود.

[![مسارات البناء والبيانات والإشعارات](docs/diagrams/awraqi-paths-ar.jpg)](docs/diagrams/awraqi-paths-ar.jpg)

المسارات الثلاثة: البناء، والبيانات، والإشعارات، من أول خطوة لآخرها.

> الخرائط التلاتة دي بتوصف تخطيط **0.2.6**. الخريطة المولّدة من كود 0.2.7 موجودة في [docs/ANDROID-STRUCTURE.md](docs/ANDROID-STRUCTURE.md).

### خرائط 0.2.7 (مرسومة من الكود)

[![خريطة المستودع 0.2.7](docs/diagrams/awraqi-0.2.7-tree.svg)](docs/diagrams/awraqi-0.2.7-tree.svg)

خريطة المستودع كما هو الآن: `android/` و`src/` و`tools/` و`scripts/` و`tests/` و`assets/` و`docs/` و`.github/`.

[![طبقات التطبيق 0.2.7](docs/diagrams/awraqi-0.2.7-layers.svg)](docs/diagrams/awraqi-0.2.7-layers.svg)

طبقات التطبيق كما هي في الكود: الشاشات في `ui/`، وفوقها `data/` و`storage/`، وجنبهم `alerts/` و`theme/` و`util/` ونظام أندرويد.

[![مسار النسخة الاحتياطية 0.2.7](docs/diagrams/awraqi-0.2.7-backup.svg)](docs/diagrams/awraqi-0.2.7-backup.svg)

مسار النسخة الاحتياطية `AWRAQI-BACKUP-2`: الأوراق مشفّرة بمفتاح الجهاز، والتصدير بيشتق مفتاح AES-256 من مفتاح الاسترجاع ومِلح لكل ملف بـPBKDF2، والملف بيفتح على تليفون تاني بنفس المفتاح.

---

## ١٦) بصراحة — حدود النسخة دي

1. **مفيش تجربة على جهاز لـ0.2.7.** التحقق بالبناء والتوقيع والاختبارات والرسم، مش بتجربة على تليفون.
2. **الصور مرسومة من الكود، مش متصوّرة من جهاز.** ٣٢ صورة لـ0.2.7 (٨ شاشات، عربي/إنجليزي، نهاري/ليلي) باختبارات الرسم، فمفيش صورة من تليفون حقيقي في الريبو.
3. **«آخر مراجعة» فاضي في الـ٤٤ خدمة**، والواجهة بتقول «غير مُراجَع» بصراحة.
4. **مفتاح الاسترجاع مسؤوليتك:** الملف بيفتح بأي تليفون، بس بمفتاح الاسترجاع بس. مفيش مفتاح احتياطي عندنا.
5. **بيانات الخدمات اتأكدت في 2026-12-25**، والصفحات الرسمية بتتغير — الرقم دليل مش ضمان.

## ١٧) الترخيص

GNU GPL v3.0 — الكود مفتوح، والنسخ المشتقة بتفضل تحت نفس الترخيص مع ذكر المصدر. © 2026 Eslam Hafez. بيانات الخدمات مجمّعة من صفحات حكومية منشورة، وكل خدمة معاها مصدرها وتاريخه.

---

# English

## What it does

Pick an Egyptian government service and get **the documents it needs, its fee, its duration, where to go, and the link to its official page**. Log your own papers with their expiry dates and the app counts the days left and reminds you a month ahead. Everything stays on the device: no account, no server, and there is no internet permission; the Updates link opens your browser.

## Screens

| Papers | Services | Service detail | Settings |
| --- | --- | --- | --- |
| [![Papers](docs/screenshots/papers-en-day.png)](docs/screenshots/papers-en-day.png) | [![Services](docs/screenshots/services-en-day.png)](docs/screenshots/services-en-day.png) | [![Service detail](docs/screenshots/detail-en-day.png)](docs/screenshots/detail-en-day.png) | [![Settings](docs/screenshots/settings-en-day.png)](docs/screenshots/settings-en-day.png) |

| Papers, night | Settings, night |
| --- | --- |
| [![Papers night](docs/screenshots/papers-en-night.png)](docs/screenshots/papers-en-night.png) | [![Settings night](docs/screenshots/settings-en-night.png)](docs/screenshots/settings-en-night.png) |

The full set is in [docs/screenshots/](docs/screenshots/): 32 images of 0.2.7, 8 screens in Arabic and English, light and night. **They are not photographs of a device**: they are rendered from the app's own Compose code by the render tests. The older 0.2.3 JPGs are kept in `docs/screenshots/archive-0.2.3/`.

| Screen | What it does |
| --- | --- |
| **Papers** | Your papers with days left; an expired paper shows a filled "expired" badge and how long ago |
| **Services** | 44 services, Arabic/English search, category filter |
| **Service detail** | Documents, fee, duration, authority, notes, official links, source and review date |
| **Calendar** | A full month with expiry days marked, plus upcoming 30/60/90 days |
| **Notifications** | Local reminders from your papers, mark all as read |
| **Settings** | Language · appearance · encrypted backup · alerts · privacy · about |
| **Add paper** | Type, label, issue and expiry dates **from the in-app calendar** (no typing dates by hand) |

## New in 0.2.7

- **Encrypted backup with a recovery key:** export and import a single file (`AWRAQI-BACKUP-2`). The key is derived with PBKDF2-HMAC-SHA256 (210,000 iterations) from a 52-character recovery key over a per-file 16-byte salt, and the payload is AES-256-GCM, so **the file opens on another device**, after clearing app data, or after a reinstall. Merged by id: nothing duplicates and nothing is lost. The recovery key itself is stored encrypted by the Keystore key, never in plain text.
- **Full privacy screen inside the app:** 12 sections in Arabic and English, readable offline, with the published page linked at the end.
- **A review date per service** (`lastReviewed`), showing "Not reviewed" until a real date exists and "Needs review" once six months pass. All 44 are currently unreviewed, and the app says so.
- **`ACCESS_NETWORK_STATE` removed** from the merged manifest: the app now ships **five permissions and no network permission at all**.
- **Text pass:** "علّم الكل كمقروء", a proper back button, Latin digits everywhere (dates, countdown, fees), and a line on the service screen saying the fee is indicative and to confirm at the office.

## Permissions — five, no network

`POST_NOTIFICATIONS`, `WAKE_LOCK`, `RECEIVE_BOOT_COMPLETED`, `FOREGROUND_SERVICE`, and the app-internal `DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`. There is no `INTERNET` and no `ACCESS_NETWORK_STATE`; the Updates link opens your browser. Official links open in your browser, and the browser makes the request.

## Fees — what is verified and what is not

**7 services** carry a figure published on an official page and are shown as published, marked official. **37 services** publish no figure, so the app says "Not verified" instead of inventing a number. Traffic services link to the official fee table rather than showing a figure (8 fee-table links). Durations: 6 published, 38 unverified. Every service has at least one official page link (122 links in total, `linksVerifiedAt` 2026-12-25).

## The 44 services

A **✓** next to a fee means it is published on an official page. Everything else is "Not verified" and should be confirmed at the office or on 16582 before you go.

#### Civil status (12)

| Service | Fee | Official page |
| --- | --- | --- |
| National ID card — first issue | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/63) |
| National ID card — renewal | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/61) |
| National ID card — replacement (lost) | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/62) |
| National ID card — replacement (damaged) | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/64) |
| National ID card — change of data | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/65) |
| Family record (pre-printed) | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/66) |
| Birth certificate — first issue | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/7) |
| Birth certificate — copy | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/29) |
| Death certificate | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/8) |
| Marriage certificate | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/10) |
| Divorce certificate | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/30) |
| Criminal record certificate (urgent) | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/14) |

#### Passports & immigration (4)

| Service | Fee | Official page |
| --- | --- | --- |
| New machine-readable passport | EGP 705 ✓ | [Open](https://moi.gov.eg/passports/home/getpassport) |
| Urgent passport (next working day) | EGP 705 + EGP 100 urgent service ✓ | [Open](https://moi.gov.eg/passports/home/getpassport) |
| Premium passport (same day) | EGP 705 + EGP 500 premium service ✓ | [Open](https://moi.gov.eg/passports/home/getpassport) |
| Passport replacement (lost or damaged) | EGP 1,155 ✓ | [Open](https://moi.gov.eg/passports/home/getpassport) |

#### Traffic & licences (8)

| Service | Fee | Official page |
| --- | --- | --- |
| Driving licence — issue or renewal | Not verified | [Open](https://traffic.moi.gov.eg/Arabic/OurServices/InfoServices/TrafficLaw/Pages/Fees-tax-table.aspx) |
| Driving licence — replacement (lost) | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/46) |
| Driving licence — replacement (damaged) | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/45) |
| Vehicle licence renewal without inspection | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/44) |
| Vehicle licence — replacement (lost) | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/50) |
| Electronic sticker — replacement (damaged) | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/47) |
| Traffic fines clearance certificate | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/92) |
| Pay traffic fines online | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/91) |

#### Notary & real estate (11)

| Service | Fee | Official page |
| --- | --- | --- |
| General power of attorney | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/37) |
| Comprehensive general power of attorney (general + banks) | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/38) |
| Custom general power of attorney | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/13) |
| Power of attorney for court cases | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/40) |
| Power of attorney to sell a car | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/39) |
| Power of attorney for marital matters | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/33) |
| Power of attorney for tax matters | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/36) |
| Power of attorney to collect a pension | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/34) |
| Power of attorney for mortgage matters | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/35) |
| Notarised car sale contract | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/151) |
| Notarised lease contract | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/138) |

#### Courts & judgments (5)

| Service | Fee | Official page |
| --- | --- | --- |
| Inheritance certificate | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/93) |
| Official copy of a court judgment | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/95) |
| Executable form of a judgment | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/94) |
| Court schedule certificate (case status) | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/96) |
| Guardianship order | Not verified | [Open](https://www.khadamatmisr.gov.eg/node/98) |

#### Foreign Ministry attestation (1)

| Service | Fee | Official page |
| --- | --- | --- |
| Foreign Ministry attestation of documents | EGP 115 for standard attestation, EGP 410 for commercial ✓ | [Open](https://www.mfa.gov.eg/ar/RatificationOffices/AuthenticationProcedure) |

#### Work permits (2)

| Service | Fee | Official page |
| --- | --- | --- |
| Work permit for foreigners | EGP 1,000 for all foreigners in general ✓ | [Open](https://www.manpower.gov.eg/Foreignworkpermits.html) |
| Work permit renewal for foreigners | EGP 100 for all foreigners (EGP 50 for Arab nationals) + EGP 4,100 specific tax and stamps ✓ | [Open](https://www.manpower.gov.eg/Foreignworkpermits.html) |

#### Taxes (1)

| Service | Fee | Official page |
| --- | --- | --- |
| Tax card | Not verified | [Open](https://www.eta.gov.eg/) |

## Build and tests

```bash
cd android
export ANDROID_HOME=/path/to/android-sdk
export AQ_KEYSTORE=/path/to/release.jks AQ_STORE_PASS=*** AQ_KEY_ALIAS=awraqi AQ_KEY_PASS=***
./gradlew assembleRelease      # Gradle Wrapper 8.9, R8 on
./gradlew testDebugUnitTest    # BootTest, AlertsStateTest, DaysTextTest, BackupTest, RenderShotTest
```

JDK 17, Android SDK 35, Build-Tools 35.0.0, AGP 8.6.1, Kotlin 2.0.21, Compose BOM 2024.09.03. Gradle itself does not need to be installed.

## Storage and encryption

Papers are stored as AES-GCM 256 ciphertext in `SharedPreferences` under a 256-bit key generated in the Android Keystore and marked non-extractable. The recovery key is stored in the same preferences, encrypted by that Keystore key. `allowBackup=false`: no cloud or server copy. Clearing the app's data clears the paper key with it; a backup file plus the recovery key is the only way back.

## Structure

```
android/    the Android app (Kotlin + Compose): 29 Kotlin files, 3074 lines, 5 test files, 623 lines
src/        the web app (PWA): index.html, js/, css/, icons/, sw.js, manifest
tools/      build, sync-android, check-links, serve, shots
docs/       CHANGELOG, PRIVACY, TERMS, INSTALL, ROADMAP, store assets, screenshots
```

Full per-file map: [docs/ANDROID-STRUCTURE.md](docs/ANDROID-STRUCTURE.md).

## Architecture maps

These three are the owner's own maps. They describe the **0.2.6** layout and are kept as they are.

[![Architecture overview](docs/diagrams/awraqi-architecture-overview-en.jpg)](docs/diagrams/awraqi-architecture-overview-en.jpg)

[![Architecture layers](docs/diagrams/awraqi-architecture-layers-ar.jpg)](docs/diagrams/awraqi-architecture-layers-ar.jpg)

[![Build, data and notification paths](docs/diagrams/awraqi-paths-ar.jpg)](docs/diagrams/awraqi-paths-ar.jpg)

For the 0.2.7 structure, the map generated from the source is [docs/ANDROID-STRUCTURE.md](docs/ANDROID-STRUCTURE.md).

### 0.2.7 maps (drawn from the code)

[![Repository map 0.2.7](docs/diagrams/awraqi-0.2.7-tree.svg)](docs/diagrams/awraqi-0.2.7-tree.svg)

The repository as it is now: `android/`, `src/`, `tools/`, `scripts/`, `tests/`, `assets/`, `docs/`, `.github/`.

[![Layer map 0.2.7](docs/diagrams/awraqi-0.2.7-layers.svg)](docs/diagrams/awraqi-0.2.7-layers.svg)

The app's layers as the code has them: screens in `ui/`, `data/` and `storage/` beneath them, with `alerts/`, `theme/`, `util/` and the Android platform alongside.

[![Backup flow 0.2.7](docs/diagrams/awraqi-0.2.7-backup.svg)](docs/diagrams/awraqi-0.2.7-backup.svg)

The `AWRAQI-BACKUP-2` flow: papers encrypted with the device key, export derives an AES-256 key from the recovery key and a per-file salt with PBKDF2, and the file opens on another device with that key.

## Honest limits

1. **0.2.7 has not been through a device pass.** It is verified by build, signature, tests and renders.
2. **The screenshots are rendered from the code, not captured on a device.** 32 images of 0.2.7 (8 screens, Arabic and English, light and night) come from the render tests, so the repo holds no photograph of a real phone.
3. **The recovery key is the only way into a backup.** The file opens on any device, but only with that key; there is no key held on our side.
4. **Service data was checked on 2026-12-25.** Official pages change; a figure here is a guide, not a guarantee.

## Licence

GNU GPL v3.0. The source is open, and distributed derivatives stay under the same licence with attribution. © 2026 Eslam Hafez. Service data is compiled from published government pages, and each service carries its own source and date.
