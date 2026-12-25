# ---- أوراقي · قواعد R8 ----

# 1) WorkManager بينشئ الـWorker بالانعكاس (اسم الكلاس متخزّن في قاعدة بياناته)،
#    فلازم الكلاس والكونستراكتور يفضلوا.
-keep class com.eslam.awraqi.alerts.CheckWorker { <init>(android.content.Context, androidx.work.WorkerParameters); }
-keepnames class com.eslam.awraqi.alerts.CheckWorker

# 2) موديلات البيانات اللي بتتبني من JSON وبتتخزّن مشفّرة.
#    البناء صريح (مش انعكاس)، والقواعد دي حماية ضد أي انعكاس مستقبلي وأسماء الحقول في التخزين.
-keep class com.eslam.awraqi.data.** { *; }
-keepclassmembers class com.eslam.awraqi.data.** { *; }

# 3) مسار التشفير: أي حاجة بتلمس Keystore/Cipher بتتنادى من النظام.
-keep class com.eslam.awraqi.storage.Store { *; }

# 4) الشاشة الرئيسية والنشاط بينادوا من النظام (المانيفست)، وAGP بيولّد القاعدة دي،
#    بس بنكتبها صريحة عشان تفضل واضحة لو اتغيّر البناء.
-keep class com.eslam.awraqi.MainActivity { *; }

# 5) منع تحذيرات مكتبات مش بتستخدم انعكاس فعليًا عندنا.
-dontwarn org.jetbrains.annotations.**
