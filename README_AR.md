# ELECTRO MASTER — Android Starter V1.0

مشروع بداية فعلي لتطبيق Android باستخدام Kotlin وJetpack Compose.

## الموجود حالياً
- شاشة رئيسية تعرض الوحدات الهندسية المخطط لها.
- تبديل لغة الواجهة بين العربية والإنجليزية.
- حاسبة تيار ثلاثي الأوجه.
- حاسبة تقديرية أولية لعدد وحدات الإنارة بطريقة اللومن.
- وحدات هيكلية لباقي أقسام البرنامج.

## فتح المشروع
1. فك ضغط الملف.
2. افتح Android Studio.
3. اختر Open ثم اختر مجلد `ElectroMaster_Android`.
4. انتظر Gradle Sync.
5. شغّل التطبيق على جهاز Android أو محاكي.

## متطلبات البناء
- Android Studio حديث يدعم Android Gradle Plugin 8.7.3.
- JDK 17.
- Android SDK Platform 35.

## حدود النسخة
هذه نسخة تأسيسية وليست برنامجاً هندسياً معتمداً أو APK جاهزاً.
لا تتضمن بعد قواعد بيانات Room أو تصدير PDF أو حسابات اختيار الكابلات والقواطع أو تصميم إضاءة فوتومتري كامل.
يجب مراجعة المعادلات والنتائج بواسطة مهندس كهرباء مختص، والتحقق من النسخ الرسمية السارية من IEC والكود المصري ومتطلبات المشروع قبل الاستخدام التنفيذي.

## خطة التطوير التالية
1. Room database للمشروعات والأحمال والدوائر.
2. Panel Schedule مع توزيع الفازات وتوازن الأحمال.
3. Cable sizing وvoltage drop وderating وفق بيانات التركيب.
4. Conduit fill وcable tray وduct bank وtrench quantity takeoff.
5. Instrument index وI/O list و4–20 mA وSCADA tag list.
6. تقارير PDF/CSV وتوثيق مصادر المعايير.

## بناء APK من الموبايل فقط عبر GitHub Actions
1. أنشئ حساباً على GitHub من المتصفح.
2. أنشئ مستودعاً جديداً باسم ElectroMaster واجعله Public أو Private.
3. ارفع محتويات هذا المجلد إلى جذر المستودع (لا ترفع مجلد ElectroMaster_Android كطبقة إضافية).
4. افتح تبويب Actions في المستودع، ثم وافق على تفعيل Actions إن طُلب ذلك.
5. اختر Build ELECTRO MASTER APK ثم Run workflow.
6. بعد نجاح التشغيل، افتح نتيجة التشغيل وانزل إلى Artifacts.
7. نزّل electro-master-debug-apk.zip، وافتحه واستخرج app-debug.apk ثم ثبّته على هاتف Android.

ملاحظة: هذا ينتج Debug APK للتجربة. قبل النشر العام على Google Play نحتاج إعداد توقيع Release آمن وإكمال الاختبارات.
