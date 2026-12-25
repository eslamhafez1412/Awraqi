# سياسة الخصوصية — Privacy Policy

الإصدار 0.2.5 · آخر تحديث: ٢٥ ديسمبر ٢٠٢٦
جهة الاتصال: **eeslamhafez@gmail.com**

---

## عربي

**الخلاصة: مفيش جمع بيانات، مفيش حسابات، مفيش تتبع، ومفيش صلاحية إنترنت.**

### ١) إيه اللي بيتخزن
- الأوراق اللي بتضيفها: النوع، الاسم، تاريخ الإصدار، تاريخ الانتهاء.
- الإعدادات: اللغة، والموافقة على شاشة البداية، واختيار المظهر (فاتح/ليلي/حسب النظام).
- الإشعارات المولّدة محليًا من بياناتك، وحالتها (مقروء / غير مقروء).

مفيش أي حاجة تانية. مفيش اسم، ولا إيميل، ولا رقم تليفون، ولا جهة اتصال، ولا موقع جغرافي، ولا صور.

### ٢) فين بتتخزن
في مساحة التطبيق الخاصة على جهازك بس. مفيش نسخة على أي سيرفر، ومفيش خدمة سحابية، ومفيش نسخ احتياطي تلقائي (التطبيق مانع النسخ الاحتياطي: `allowBackup=false`).

### ٣) التشفير
بيانات الأوراق بتتخزن مشفّرة **AES-GCM** بمفتاح ٢٥٦-بت متولّد جوه **Android Keystore** ومعلّم كغير قابل للاستخراج. المفتاح عمره ما بيسيب الجهاز، ولو ملف البيانات اتنسخ لوحده مش هيتقرا من غير المفتاح. لو الجهاز اتغيّر أو بيانات التطبيق اتمسحت، المفتاح بيروح معاها.

### ٤) الشبكة
- التطبيق **مش بيطلب صلاحية `INTERNET`**. مش قادر يتصل بالنت أصلًا، حتى لو حاول.
- مفيش أي طلب شبكة من التطبيق: لا تحديث صامت، لا صور من نت، لا خطوط من نت (خط Cairo مضمّن).
- اللينكات الرسمية بتفتح في المتصفح بتاعك، والمتصفح هو اللي بيتصل. لما تعمل كده، المتصفح بيخضع لسياسة الخصوصية بتاعته، مش لسياسة التطبيق.

### ٥) مفيش تتبع
لا تحليلات، لا إعلانات، لا معرّفات إعلانية، لا سكربتات طرف ثالث، لا مكتبات بتجمع بيانات استخدام. التطبيق مش بيعرف حتى إنك فتحته.

### ٦) الصلاحيات
ستة أذون، كلها لتنبيهات محلية: `WAKE_LOCK`، `ACCESS_NETWORK_STATE` (قراءة حالة الشبكة بس)، `RECEIVE_BOOT_COMPLETED`، `FOREGROUND_SERVICE`، `POST_NOTIFICATIONS` (إذن الإشعارات على أندرويد ١٣+، وبيتطلب أول مرة تشغّل التنبيهات)، و`DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` (داخلية للتطبيق). الشرح الكامل في [INSTALL.md](INSTALL.md).

### ٧) الإشعارات
محلية بالكامل، ومولّدة من بياناتك على الجهاز. مفيش خدمة إشعارات خارجية، ومفيش توكن بوش. الإشعارات محتاجة إذن النظام (`POST_NOTIFICATIONS`) على أندرويد ١٣+، ولو مقفول التطبيق بيوريك إنها مقفولة وإزاي تفتحها.

### ٨) الأطفال
**التطبيق مش موجّه للأطفال، ومابيجمعش أي بيانات عنهم.** التطبيق للبالغين (١٨+)، ومفيش فيه حسابات أطفال، ولا محتوى للأطفال، ولا إعلانات. راجع [CHILD_SAFETY.md](CHILD_SAFETY.md).

### ٩) مصير البيانات
- لو مسحت التطبيق أو مسحت بياناته من إعدادات أندرويد: البيانات والمفتاح بيتمسحوا **نهائيًا**.
- مفيش نسخة عندنا نرجّعها، ومفيش استرجاع ممكن.
- لو محتاج تحتفظ بالتواريخ، سجّلها في مكان تاني قبل المسح.

### ١٠) حقوقك
بما إن مفيش بيانات بتتجمّع عندنا، مفيش حاجة تتطلب طلب وصول أو حذف من عندنا. التحكم كله في إيدك على جهازك: تعديل أو حذف أي ورقة من داخل التطبيق، أو مسح كل حاجة بمسح بيانات التطبيق.

### ١١) مشاركة البيانات
مفيش مشاركة، لأن مفيش بيانات بتخرج من الجهاز. مفيش بيع بيانات، ولا مشاركة مع معلنين أو وسطاء.

### ١٢) التغييرات
أي تغيير في السياسة بيظهر في تحديث جديد للتطبيق مع تحديث التاريخ. لو التغيير جوهري، بيتم ذكره في [CHANGELOG.md](CHANGELOG.md).

---

## English

**In short: no data collection, no accounts, no tracking, and no internet permission.**

### 1) What is stored
- The papers you add: type, label, issue date, expiry date.
- Settings: language, the first-run agreement, and the appearance choice (light/dark/system).
- Notifications generated locally from your data, and whether they are read.

Nothing else. No name, no email, no phone number, no contacts, no location, no photos.

### 2) Where it is stored
Only in this app's private storage on your device. No copy on any server, no cloud service, and no automatic backup (backup is disabled: `allowBackup=false`).

### 3) Encryption
Paper data is stored with **AES-GCM** under a 256-bit key generated inside the **Android Keystore** and marked non-extractable. The key never leaves the device, and the data file alone is unreadable without it. If the device changes or the app's data is cleared, the key goes with it.

### 4) Network
- The app **does not request the `INTERNET` permission**. It cannot go online at all, even if it tried.
- No network requests of any kind: no silent updates, no remote images, no remote fonts (the Cairo font is bundled).
- Official links open in your browser, and the browser makes the request. When you do that, the browser is subject to its own privacy policy, not this one.

### 5) No tracking
No analytics, no ads, no advertising identifiers, no third-party scripts, no usage-collecting libraries. The app does not even know it was opened.

### 6) Permissions
Six permissions, all for local reminders: `WAKE_LOCK`, `ACCESS_NETWORK_STATE` (reads connection state only), `RECEIVE_BOOT_COMPLETED`, `FOREGROUND_SERVICE`, `POST_NOTIFICATIONS` (the notification permission on Android 13+, asked the first time you turn alerts on), and `DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` (internal to the app). Full explanation in [INSTALL.md](INSTALL.md).

### 7) Notifications
Entirely local, generated from data on the device. No external notification service and no push token. Notifications need the system permission (`POST_NOTIFICATIONS`) on Android 13+; when it is off the app shows alerts as off and how to enable them.

### 8) Children
**The app is not directed at children and collects no data about them.** It is for adults (18+), with no child accounts, no child-directed content and no advertising. See [CHILD_SAFETY.md](CHILD_SAFETY.md).

### 9) Data lifetime
- Uninstalling the app or clearing its data in Android settings permanently deletes the data and the key.
- There is no copy on our side to restore, and no recovery is possible.
- If you need the dates, note them down elsewhere before clearing.

### 10) Your rights
Since no data is collected on our side, there is nothing to request access to or ask us to delete. Control is entirely in your hands on your device: edit or delete any paper in the app, or clear everything by clearing the app's data.

### 11) Data sharing
None, because no data leaves the device. No data sales, and no sharing with advertisers or brokers.

### 12) Changes
Any policy change appears in a new app release with an updated date. Material changes are noted in [CHANGELOG.md](CHANGELOG.md).

---

**Designed by Eslam Hafez** · © 2026 Eslam Hafez · GPL-3.0
