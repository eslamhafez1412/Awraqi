# Awraqi — Google Play Listing + Data Safety + Permissions Justification

Developer: Eslam Hafez  
Package: `com.eslam.awraqi`  
License: GNU GPL v3  
Privacy Policy: https://github.com/eslamhafez1412/Awraqi/blob/main/docs/PRIVACY.md  
Privacy contact: eeslamhafez@gmail.com  
Version: 0.2.6 (versionCode 10)

> **ملاحظة عن رابط الخصوصية:** الرابط اللي فوق هو نص سياسة **تطبيق الأندرويد** وهو عام ويفتح من غير تسجيل دخول. صفحة `https://awraqi-35n.pages.dev/privacy` بتاعة **نسخة الويب** (بتتكلم عن `localStorage`)، فمتحطهاش في الـConsole. الأفضل تنشر `docs/PRIVACY.html` على GitHub Pages وتحط رابطه.

## 1) Google Play Listing — English

### App name (23 characters)
Awraqi: Papers & Expiry

### Short description (78 characters)
Track your papers' expiry dates offline. 44 Egyptian services, official links.

### Full description
Awraqi answers one question about Egyptian paperwork: what do I need, what does it cost, how long does it take, and where do I go? Then it keeps an eye on your own documents so they never expire on you.

Two things in one app:
- 44 government services, each with its documents, fee, duration, place, notes and official links, so you know before you go.
- Your own papers with a live countdown: "expires today", "expires tomorrow", "5 days left" — plus a local notification before the date arrives.

Built to work with no internet at all:
- The app has no INTERNET permission. It cannot reach the network, even if it tried.
- No account, no sign-up, no server, no cloud copy, no analytics, no ads, no tracking.
- All 44 services and their links are bundled inside the app, so search, filters and details work in airplane mode.

Your data stays yours:
- Papers are stored encrypted on your device with AES-GCM under a 256-bit key held in the Android Keystore, marked non-extractable.
- Automatic backup is disabled. Nothing is uploaded anywhere.
- Uninstalling the app deletes the data and the key permanently. There is no copy on our side and no recovery.

Honest about the details:
- Fees and durations come from official sources and are marked with the date they were verified. Where a fee or duration could not be verified, the app says "unverified" instead of guessing a number.
- Official links open in your browser, which is where the connection happens — not in the app.
- Arabic first, with an English interface option. Full right-to-left layout and a light/dark theme.

Awraqi is open source under GNU GPL v3, and it is free.

## 2) Google Play Listing — Arabic

### اسم التطبيق (٢٤ حرفًا)
أوراقي: أوراقك ومواعيدها

### الوصف المختصر (٦٨ حرفًا)
تابع صلاحية أوراقك بدون إنترنت، مع ٤٤ خدمة حكومية ولينكاتها الرسمية.

### الوصف الكامل
أوراقي بيجاوب على سؤال واحد في الورق المصري: محتاج إيه، وأدفع كام، وبتاخد قد إيه، وأروح فين؟ وبعد كده بيمتابع أوراقك انت بنفسه عشان ما تنتهيش وانت مش واخد بالك.

حاجتين في تطبيق واحد:
- ٤٤ خدمة حكومية، كل واحدة بمستنداتها ورسومها ومدتها ومكانها وملاحظاتها ولينكاتها الرسمية، تعرف كل حاجة قبل ما تروح.
- أوراقك انت، بعدّاد واضح: «تنتهي النهارده» · «تنتهي بكرة» · «باقي ٥ أيام»، ومعاها إشعار محلي قبل الميعاد.

مبني يشتغل بدون إنترنت خالص:
- التطبيق **مش بيطلب صلاحية `INTERNET`**. مش قادر يتصل بالنت أصلًا.
- مفيش حساب، ولا تسجيل، ولا سيرفر، ولا نسخة سحابية، ولا تحليلات، ولا إعلانات، ولا تتبع.
- الـ٤٤ خدمة ولينكاتهم جوّه التطبيق نفسه، فالبحث والفلاتر والتفاصيل شغالة في وضع الطيران.

بياناتك تفضل بتاعتك:
- الأوراق بتتخزن مشفّرة على جهازك بـ**AES-GCM** بمفتاح ٢٥٦-بت جوه **Android Keystore** وغير قابل للاستخراج.
- النسخ الاحتياطي التلقائي مقفول، ومفيش أي حاجة بتترفع لأي مكان.
- مسح التطبيق بيمسح البيانات والمفتاح نهائيًا. مفيش نسخة عندنا ومفيش استرجاع.

صريح في التفاصيل:
- الرسوم والمدد جاية من مصادر رسمية ومكتوب معاها تاريخ التحقق. وأي حاجة مش متأكدين منها مكتوب عليها **«غير مؤكد»** بدل ما نخترع رقم.
- اللينكات الرسمية بتفتح في المتصفح بتاعك، والاتصال بيحصل هناك — مش جوه التطبيق.
- عربي أولًا، مع إمكانية واجهة إنجليزية. اتجاه RTL كامل، ووضع فاتح وليلي.

أوراقي مفتوح المصدر برخصة GNU GPL v3، ومجاني.

## 3) Data Safety — Google Play Console

| Question | Answer |
|---|---|
| Does the app collect any data? | No — does not collect any data |
| Does the app share any data? | No — does not share any data |
| Is data encrypted in transit? | N/A — no data is transmitted; the app has no INTERNET permission |
| Can users request deletion? | Local data is deleted by uninstalling the app or clearing its data |
| Target audience | Adults (18+); not directed at children |
| Does the app use ads? | No |
| Data types to select | NONE for all data types |

Consistency check: `aapt2 dump permissions` on the built 0.2.6 APK lists six permissions and **no `android.permission.INTERNET`**; there are no ads or analytics SDKs; `allowBackup=false`. Data Safety must match `docs/PRIVACY.md` exactly.

## 4) Permissions — justification for the Console

The app requests six permissions, all for local reminders. None of them is used to collect or transmit data.

| Permission | Why Awraqi needs it |
|---|---|
| `POST_NOTIFICATIONS` | Show the local expiry reminder on Android 13+. Requested the first time alerts are used; without it no reminder can appear. |
| `WAKE_LOCK` | Wake the device briefly so the daily check can run and the reminder is delivered on time. |
| `RECEIVE_BOOT_COMPLETED` | Re-schedule the reminder work after a reboot, so reminders survive a restart. |
| `FOREGROUND_SERVICE` | Let the daily check finish without being interrupted by the system. |
| `ACCESS_NETWORK_STATE` | Read the connection state only. It cannot open a connection, and the app has no INTERNET permission. |
| `com.eslam.awraqi.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | App-internal permission added by AndroidX; it keeps the app's own broadcasts private to the app. |

**Not requested, on purpose:** `INTERNET`, `QUERY_ALL_PACKAGES`, `MANAGE_EXTERNAL_STORAGE`, contacts, location, camera, microphone, SMS, phone state.

## 5) Privacy Policy link for Play Console
https://github.com/eslamhafez1412/Awraqi/blob/main/docs/PRIVACY.md
