# التوقيع والنشر — Signing & release

## المفتاح
- الـkeystore **مش في المستودع ولا هيبقى فيه** (`.gitignore` بيمنعه). نسخة منه مع المستخدم بره GitHub.
- ٤ أسرار في المستودع (Settings → Secrets and variables → Actions):

| السر | إيه اللي فيه |
|---|---|
| `ANDROID_KEYSTORE_BASE64` | ملف `release.jks` كامل بصيغة base64 |
| `ANDROID_STORE_PASSWORD` | كلمة سر الـkeystore |
| `ANDROID_KEY_ALIAS` | اسم المفتاح (`awraqi`) |
| `ANDROID_KEY_PASSWORD` | كلمة سر المفتاح |

## الـworkflow
- `android-release.yml` بيشتغل على **tag** (`v*`) أو **تشغيل يدوي** بس. مفيش `pull_request`، فـfork ما يقدرش يوصل للأسرار.
- المفتاح بيتفك في ملف مؤقت، بيتشال في نفس الـjob (`if: always()`)، ومفيش أي حاجة بتتطبع في اللوج.
- الـAPK + بصمة sha256 بيتحفظوا كـartifact، وبيترفعوا على الـRelease لو التشغيل من tag.

## قاعدة أساسية
لو المفتاح ضاع، **مفيش تحديث مكاني**: كل نسخة جديدة لازم تتوقّع بمفتاح جديد، والمستخدم لازم يمسح القديمة وينزّل الجديدة. عشان كده نسخة احتياطية من المفتاح لازم تفضل مع المستخدم.

## إصدار نسخة
1. غيّر `versionCode` و`versionName` في `android/app/build.gradle.kts`.
2. زوّد سطر في `docs/CHANGELOG.md`.
3. اعمل tag: `git tag v0.2.7 && git push origin v0.2.7`.
4. الـworkflow بيبني ويرفع الـAPK على الـRelease.
