# التثبيت — Installation

## عربي

### المتطلبات
- أندرويد **٨.٠ (API 26)** أو أحدث.
- مساحة ~١٢ ميجا.
- الجهاز مش لازم يكون متصل بالإنترنت — التطبيق شغال أوفلاين بالكامل.

### التثبيت من ملف APK
1. نزّل `Awraqi-0.2.6-release.apk` على التليفون.
2. افتح الملف من مدير الملفات أو من إشعار التنزيل.
3. لو النظام سأل: اسمح بـ**«تثبيت من مصدر غير معروف»** للتطبيق اللي بتفتح منه الملف (مدير الملفات أو المتصفح). ده إعداد أمان عادي لأي تطبيق مش من المتجر.
4. اضغط **تثبيت** ثم **فتح**.

### التحديث فوق نسخة قديمة
- نزّل الـAPK الجديد وثبّته فوق القديم — **بيحدّث ومش بيمسح بياناتك** (لأن التوقيع واحد).
- لو ظهرت رسالة «التطبيق مش مثبت» فده معناه إن النسخة القديمة بتوقيع مختلف؛ ساعتها لازم تشيل القديمة (وهتخسر بياناتها).
- بعد التحديث: بياناتك وأوراقك وتنبيهاتك بتفضل زي ما هي.

### الصلاحيات الستة وشرحها
| الصلاحية | الوظيفة |
| --- | --- |
| `WAKE_LOCK` | تصحي الجهاز لحظة التنبيه عشان الإشعار يظهر في معاده. |
| `ACCESS_NETWORK_STATE` | بتقرأ حالة الشبكة بس (متصل/غير متصل) — مابتفتحش اتصال. |
| `RECEIVE_BOOT_COMPLETED` | التنبيهات تكمل بعد إعادة تشغيل الموبايل. |
| `FOREGROUND_SERVICE` | فحص الصلاحية يخلص من غير ما يتقطع. |
| `POST_NOTIFICATIONS` | إذن الإشعارات (أندرويد ١٣+): من غيره التنبيهات مش هتظهر. بيتطلب أول مرة تشغّل التنبيهات. |
| `DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | صلاحية داخلية للتطبيق نفسه، مش بتوصل لتطبيق تاني. |

**مفيش صلاحية `INTERNET`.** أي لينك رسمي بيفتح في المتصفح.

### إزالة التطبيق
مسح التطبيق أو مسح بياناته بيمسح أوراقك ومفتاح التشفير نهائيًا. لو محتاج تحتفظ بالأرقام، سجّلها قبل المسح.

## English

### Requirements
- Android **8.0 (API 26)** or newer, ~12 MB of space. No internet needed.

### Install from APK
1. Download `Awraqi-0.2.6-release.apk` to the phone.
2. Open the file from your file manager or the download notification.
3. If prompted, allow **"Install unknown apps"** for the app you opened it from (file manager or browser).
4. Tap **Install**, then **Open**.

### Updating over an older version
- Install the new APK over the old one: it **updates in place and keeps your data** (same signing key).
- "App not installed" means the old build was signed with a different key; you would have to uninstall it (losing its data).
- After updating, your papers and reminders stay as they are.

### The six permissions
See the table above — wake lock, network state read, boot completed, foreground service, the notification permission (Android 13+), and an internal app-only receiver permission. **No `INTERNET` permission**; official links open in your browser.

### Uninstall
Uninstalling or clearing app data permanently deletes your papers and the encryption key. Note down anything you need first.
