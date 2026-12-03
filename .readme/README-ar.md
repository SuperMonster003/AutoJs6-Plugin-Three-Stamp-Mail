<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <h1>3-Stamp Mail</h1>
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-three-stamp-mail-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>يرسل البريد ويستقبله ويبحث فيه ويراقبه من نصوص AutoJs6 البرمجية عبر IMAP و POP3 و SMTP</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail?color=534BAE&label=License"/></a>
  </p>
</div>

******

### اللغات

******

يدعم README.md الحالي اللغات التالية:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/blob/master/.readme/README-ru.md)
- العربية [ar] # الحالي

******

### مقدمة

******

يوفر ⁨3-Stamp Mail⁩ لنصوص AutoJs6 البرمجية كائنا عاما باسم `mail` لإرسال الرسائل, وسرد صناديق البريد والبحث فيها, وقراءة نصوص الرسائل, وتنزيل المرفقات, وإدارة العلامات والمجلدات, ومراقبة وصول بريد جديد إلى مجلد. يعتمد على [Eclipse Angus Mail](https://eclipse-ee4j.github.io/angus-mail/) 2.0.5, التنفيذ المرجعي لـ Jakarta Mail, ويتعامل مع IMAP و POP3 و SMTP عبر TLS.

تبقى كل حركة البريد داخل عملية المكون الإضافي. يكتشف AutoJs6 المكون الإضافي عبر خدمة Binder الخاصة به, ويسلمه الحساب الذي يقدمه النص البرمجي (أو اسما مستعارا محفوظا في صفحة إعدادات المكون الإضافي), ويتلقى نتائج JSON وتدفقات المرفقات; ولا يحتوي المضيف نفسه على أي شيفرة بريد. تبقى بيانات الاعتماد في الذاكرة طوال مدة الجلسة فقط ما لم تختر حفظ حساب في المكون الإضافي.

******

### الحالة

******

عمليات البريد والحسابات المحفوظة والمراقبة في الخلفية وتسجيل الدخول إلى Google/Microsoft عبر المتصفح. يتطلب AutoJs6 6.8.0 build 5316 أو أحدث. [وثائق mail API](https://supermonster003.github.io/AutoJs6-Documentation/#/mail).

******

### الميزات

******

توفر الإضافة القدرات التالية:

- الإرسال: نص عادي أو HTML, وعدة مستلمين, ومرفقات وصور مضمنة, وترويسات مخصصة وأولوية, مع حفظ نسخة المرسل على الخادم عندما لا يقوم المزود بذلك بنفسه.
- الاستقبال: سرد مجلد صفحة بصفحة, والبحث على الخادم (مع الرجوع إلى ترشيح على جانب العميل لدى المزودين الذين يرفضون البحث بغير ASCII), وقراءة النصوص بصيغتي النص و HTML, وتنزيل المرفقات مباشرة إلى دليل عمل النص البرمجي.
- التنظيم: وضع علامة مقروء أو مميز, والنقل, والنسخ, والحذف, والحذف النهائي, وإنشاء المجلدات وإعادة تسميتها وحذفها; تحصل حسابات POP3 على المجموعة الفرعية للقراءة فقط.
- المراقبة: تلقي أحداث البريد الجديد طوال مدة تشغيل النص البرمجي, عبر IMAP IDLE حيث يدفع الخادم فعلا وعبر الاستطلاع الدوري (60 ثانية افتراضيا, قابل للضبط) حيث لا يفعل: QQ و Sina يقبلان IDLE لكنهما لا يرسلان شيئا, و 163 و 126 بلا IDLE, وحسابات POP3 تستطلع دائما; تنجو المراقبة من انقطاع الشبكة ومن إعادة تشغيل عملية الإضافة.
- المراقبة في الخلفية: تبقي صفحة المراقبات في الإعدادات اتصالات IMAP IDLE أو الاستطلاع بالحسابات المحفوظة في خدمة مقدمة بينما لا يعمل أي سكربت, وتسجل كل رسالة جديدة, وتوقظ مهمة AutoJs6 "عند وصول بريد" للمراقبة المختارة مع تصفية اختيارية بالمرسل والموضوع; تصل الرسالة إلى السكربت في `engines.myEngine().execArgv.mail`.
- المزودون: إعدادات مسبقة لـ Gmail و Outlook.com و Microsoft 365 و QQ و 163 و 126 و iCloud و Yahoo و Sina و Aliyun تملأ المضيفين والمنافذ والتشفير; ويمكن تجاوز أي حقل لخوادم أخرى.
- المصادقة: كلمات المرور ورموز التفويض من المزودين, أو رموز وصول XOAUTH2 يقدمها النص البرمجي مع دالة تجديد.
- تسجيل الدخول عبر المتصفح: يمكن إضافة حساب Gmail أو Outlook.com أو Microsoft 365 بتسجيل الدخول بحساب Google أو Microsoft في متصفح النظام من إعدادات الإضافة (رمز تفويض OAuth 2.0 مع PKCE); تحتفظ الإضافة برمز التحديث مشفرا على الجهاز, وتجدد رمز الوصول قبل كل جلسة, وتعرض حالة تسجيل الدخول مع "تسجيل الدخول مجددا" و "إلغاء تسجيل الدخول" في صفحة الحسابات. تستمر السكربتات بالاتصال بالاسم المستعار ولا ترى أي رمز. لا يتاح تسجيل الدخول بحساب Google إلا لمستخدمي الاختبار المسجلين لهذا المشروع لدى Google; ولحسابات Gmail الأخرى استخدم كلمة مرور تطبيق أو رمز وصول يقدمه السكربت.
- اختر أيقونة تشغيل تكيفية فاتحة أو داكنة أو تلقائية (افتراضية) أو شفافة من الإعدادات. تعتمد الألوان التلقائية والشفافية على دعم المشغل.
- إعدادات موحدة للغة والوضع الداكن واللون والأيقونة مع خلفيات محايدة وعناصر تتبع السمة وحوارات تأكيد. عاين الألوان الجاهزة أو HEX/RGB قبل التطبيق. يحافظ الإلغاء على الإعدادات المحفوظة.

******

### الاستخدام

******

1. ثبت ملف APK للمكون الإضافي من [Releases](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/releases) على جهاز مثبت عليه AutoJs6 بالبنية 5316 (6.8.0) أو أحدث.
2. افتح مركز المكونات الإضافية في AutoJs6, وتأكد من التعرف على ⁨`3-Stamp Mail`⁩ ثم فعله.
3. جهز الحساب: فعل IMAP أو POP3 و SMTP في إعدادات الويب لدى المزود واحصل على رمز تفويض (QQ, 163, 126, Sina) أو كلمة مرور تطبيق (Gmail, iCloud, Yahoo); كلمة مرور تسجيل الدخول نفسها لا تقبل عادة. يمكن بدلا من ذلك تسجيل الدخول إلى حسابات Gmail و Outlook.com و Microsoft 365 بحساب Google أو Microsoft في المتصفح من إعدادات الإضافة (اختر المصادقة "تسجيل الدخول بحساب Google / Microsoft (المتصفح)"), أو إعطاؤها رمز وصول OAuth 2.0 تم الحصول عليه في مكان آخر. لا يتاح تسجيل الدخول بحساب Google إلا لمستخدمي الاختبار المسجلين لهذا المشروع لدى Google.
4. استدع `mail.connect(...)` في نص برمجي, أو احفظ الحساب في صفحة إعدادات المكون الإضافي (أيقونته في المشغل, أو AutoJs6 > خيارات المطور > إعدادات حسابات البريد) واتصل بالاسم المستعار.
5. لتشغيل سكربت عند وصول بريد دون إبقاء سكربت يعمل: أضف مراقبة في صفحة المراقبات في الإضافة (الإعدادات > المراقبات: الاسم المستعار للحساب, المجلد, الوضع, المرشحات), واسمح بالإشعار عند الطلب, ثم أنشئ مهمة في AutoJs6 (اضغط مطولا على السكربت > مهمة مجدولة > التشغيل عند بث > عند وصول بريد) واختر المراقبة; تحتاج المهمة إلى بنية AutoJs6 بإصدار عقد البريد 2.
6. يستخدم Node.js و Worker واجهة mail/autojs6:mail, ويستخدم Bun واجهة host.mail مع إذن mail.control المستقل. تعيد الاستدعاءات Promise. تستخدم التطبيقات المجمعة بتوقيع مستقل org.autojs.plugin.mail.permission.RUNTIME وتقدم بيانات اعتماد حساباتها بنفسها. تبقى أسماء الحسابات المحفوظة وقوائم الحسابات والمراقبة الخلفية محصورة في مضيف AutoJs6 ذي التوقيع المطابق.

******

### تجهيز مزودي الخدمة

******

يحتاج كل مزود أولا إلى تفعيل IMAP (أو POP3) و SMTP في إعدادات الويب, وإلى رمز تفويض أو كلمة مرور تطبيق أو رمز وصول بدلا من كلمة مرور تسجيل الدخول; أهم ما يخص كل إعداد مسبق (قيمة `provider`):

- بريد QQ (`qq`): فعل خدمة IMAP/SMTP في إعدادات الحساب على الويب وأنشئ رمز تفويض يستخدم بوصفه `password`.
- 163 / 126 / yeah.net (`163` و `126`; يستخدم yeah.net الإعداد المسبق `163` مع استبدال المضيفين): فعل الخدمات في صفحة POP3/SMTP/IMAP من إعدادات الويب وأنشئ رمز تفويض; يفعل POP3 على حدة, وإلا رفض POP3 الرمز الذي يقبله IMAP و SMTP. تشترط الخوادم أن يرسل كل اتصال IMAP الأمر `ID` أولا (وإلا أجابت `Unsafe Login`); ويتولى المكون الإضافي ذلك بنفسه.
- بريد Sina (`sina`): فعل خدمة IMAP/SMTP في إعدادات العميل على الويب واستخدم رمز التفويض. لا يحتفظ الخادم بنسخة من البريد المرسل (يضيف المكون الإضافي نسخة إلى مجلد المرسل), ويرفض إنشاء المجلدات عبر IMAP, وتجري عمليات البحث النصي على جهة العميل.
- لا يتاح تسجيل الدخول عبر المتصفح في صفحة إعدادات الإضافة ("تسجيل الدخول بحساب Google (المتصفح)") إلا لمستخدمي الاختبار المسجلين لهذا المشروع لدى Google: لم يجتز المشروع مراجعة Google لصلاحية الوصول إلى البريد, لذا ترفض صفحة تسجيل الدخول في Google الحسابات الأخرى. استخدم بدلا من ذلك إحدى الطرق التالية: Gmail (`gmail`): بعد تفعيل التحقق بخطوتين أنشئ كلمة مرور تطبيق في حساب Google واستخدمها بوصفها `password`, أو قدم رمز وصول OAuth 2.0 بالنطاق `https://mail.google.com/` (`accessToken` مع `tokenProvider`); توجد المجلدات ضمن مساحة الأسماء `[Gmail]` ويصل البريد الجديد عبر IDLE. تحقق المشروع من الحساب الحقيقي برمز وصول.
- أبسط طريق هو تسجيل الدخول عبر المتصفح في صفحة إعدادات الإضافة ("تسجيل الدخول بحساب Microsoft (المتصفح)"), الذي يحصل على الرمز ويجدده بنفسه. وإلا: Outlook.com / Hotmail (`outlook`) و Microsoft 365 (`office365`): عطلت Microsoft المصادقة الأساسية للحسابات الشخصية, لذا ترفض كلمات مرور التطبيقات على IMAP و POP3 و SMTP, ولا يقبل الإعداد المسبق `outlook` سوى رمز وصول OAuth 2.0 (`accessToken` مع `tokenProvider`); تقبل حسابات العمل أو المدرسة (`office365`) كلمة مرور أو رمز وصول, لكن سياسة المستأجر قد تعطل IMAP أو POP3 أو SMTP AUTH. يحتاج الرمز إلى النطاقات المفوضة `IMAP.AccessAsUser.All` و `POP.AccessAsUser.All` و `SMTP.Send` من `https://outlook.office.com/` (تحقق المشروع من حساب شخصي بمثل هذا الرمز: IMAP و POP3 و SMTP ودفع IDLE); في بعض صناديق البريد الشخصية الأحدث عطلت Microsoft مصادقة SMTP AUTH (`535 5.7.139`) ولا يوجد إعداد للمستخدم يفعلها.
- iCloud (`icloud`): أنشئ كلمة مرور خاصة بالتطبيق في حساب Apple; لا توجد خدمة POP3.
- Yahoo (`yahoo`) وبريد Aliyun الشخصي (`aliyun`): أنشئ كلمة مرور تطبيق أو رمز تفويض; يتبع هذان الإعدادان المسبقان التوثيق العام ولم يتم التحقق منهما لأن المشروع لا يملك حساب اختبار.

للخوادم الأخرى يترك `provider` فارغا وتحدد `host` و `port` و `tls` (`ssl` أو `starttls` أو `none`) لكل من `imap` (أو `pop3`) و `smtp`; ويمكن أيضا استبدال أي حقل من حقول الإعداد المسبق. جميع الخيارات موصوفة في [MailAccountOptions](https://supermonster003.github.io/AutoJs6-Documentation/#/mailAccountOptionsType), ويعرض `mail.providers.list()` الإعدادات المسبقة المدمجة.

******

### بداية سريعة

******

نص برمجي يتصل بالاسم المستعار, ويرسل تقريرا, ويقرأ البريد غير المقروء مع مرفقاته, ويراقب رمز تحقق, ويبحث بشكل غير متزامن:

```js
// A saved alias keeps the credential inside the plugin; an inline account works as well:
// mail.connect({ provider: 'qq', address: 'me@qq.com', password: 'authorization-code' })
let client = mail.connect('work');

client.send({ to: 'you@example.com', subject: 'Report', text: 'See the attachment', attachments: ['/sdcard/report.xlsx'] });

client.fetch({ unseenOnly: true, limit: 10 }).forEach(m => {
    let full = m.load();
    full.attachments.forEach(a => a.download(files.join(files.cwd(), 'mail-attachments')));
    client.markRead(m);
});

let watch = client.watch('INBOX', { fetchBody: true });
watch.on('message', m => { if (/code/i.test(m.subject)) console.log(m.text); });
watch.on('error', e => console.warn(e.code, e.message));

// Every network method also has an Async form; every failure is a MailError with a code.
mail.setDefault(client);
mail.searchAsync({ subject: 'invoice', since: '2026-09-01' }).then(list => console.log(list.length, list.fallback));
```

******

### الحسابات المحفوظة والأسماء المستعارة

******

الاسم المستعار هو حساب محفوظ داخل المكون الإضافي. بعد إدخال الحساب واختباره وحفظه في صفحة إعدادات المكون الإضافي (أيقونته في المشغل, أو AutoJs6 > خيارات المطور > إعدادات حسابات البريد), تخزن كلمة المرور أو رمز الوصول مشفرة بمفتاح Android Keystore في الدليل الخاص بالمكون الإضافي وتستثنى من النسخ الاحتياطي; ثم تتصل النصوص البرمجية عبر `mail.connect('alias')`, ولا تمر بيانات الاعتماد عبر النص البرمجي ولا عبر Binder.

يمكن لصفحة الإعدادات تعليم حساب واحد بوصفه الافتراضي; تحمل العناصر التي يعيدها `mail.accounts.list()` القيمة `default: true` لهذا الحساب, ويتحقق `mail.accounts.has(alias)` من وجود الاسم المستعار. أنشئ عميلا لكل اسم مستعار عند استخدام عدة حسابات معا; وبعد `mail.setDefault(client)` تعمل الأساليب المحولة مثل `mail.fetch(...)` على العميل الافتراضي.

******

### التوافق

******

الاستنتاجات التالية مستمدة من مصفوفة الحسابات الحقيقية للمرحلة P6 (2026-09-19 و 09-20: أرسل كل مزود رسالة إلى نفسه بموضوع ونص وأسماء عرض واسم ملف بالصينية, ثم جرى التحقق من كل عملية), ومن مصفوفات TLS ومجموعات الأحرف ودورة الحياة والأداء:

- بريد QQ: الإرسال والإدراج والنصوص والمرفقات والعلامات والنقل (`MOVE`) و POP3 كلها ناجحة; يجيب الخادم عن البحث بالصينية بصفر نتائج بدلا من خطأ, لذا يلزم `fallback: 'always'`; يعيد الخادم كتابة Message-ID للبريد الصادر; يرفض إنشاء المجلدات; تعمل المراقبة بالاستطلاع الدوري (IDLE لا يدفع أبدا), ويصبح البريد الجديد مرئيا على الخادم بعد 15-40 ثانية من التسليم.
- 163 / 126 / yeah.net: كلها ناجحة; يحتفظ الخادم بنسخة المرسل; لا يوجد IDLE فتعمل المراقبة بالاستطلاع; يجيب 163 عن البحث النصي في البريد الحديث بصفر نتائج (126 و yeah.net يعملان); تعود المسافات في اسم عرض المرسل شرطات سفلية; يجب تفعيل POP3 على yeah.net على حدة في إعدادات الويب.
- بريد Sina: ناجح; لا يقبل الخادم سوى شروط ALL و SINCE والعلامات, فتتحول عمليات البحث النصي تلقائيا إلى التصفية على جهة العميل; لا يوجد IDLE; يرفض إنشاء المجلدات; يضيف المكون الإضافي نسخة المرسل.
- Gmail: كل الصفوف ناجحة برمز وصول OAuth 2.0, ويصل البريد الجديد عبر IDLE (نحو 30 ثانية, وهو إيقاع إشعارات Gmail نفسه); تنجح كل عمليات البحث على الخادم بما فيها الصينية (لا يفعل المكون الإضافي `UTF8=ACCEPT`); تخزن كلمات IMAP المفتاحية المخصصة (الوحيد بين الستة); لا يتضمن عرض POP3 البريد الذي أرسله الحساب إلى نفسه.
- Outlook.com / Hotmail: برمز وصول OAuth 2.0 تمر كل الصفوف على حساب شخصي واحد (2026-09-21): أدوار المجلدات من الأسماء المتعارف عليها, يحتفظ الخادم بنسخة المرسل ويعيد كتابة Message-ID, يعمل `MOVE` وإنشاء المجلدات, يسجل POP3 الدخول بصيغة السطرين من `AUTH XOAUTH2`, ويدفع IDLE خلال نحو 10 ثوان (الأسرع بين المزودين السبعة); البحث في الخادم عن عنوان صيني يصيب لكنه قد يستغرق دقائق; ما زالت كلمات مرور التطبيقات مرفوضة على IMAP و POP3 و SMTP (`AUTH_MECHANISM_UNSUPPORTED`), وفي بعض صناديق البريد الشخصية الأحدث عطلت Microsoft مصادقة SMTP AUTH (`535 5.7.139`); لا توجد حسابات اختبار لكل من iCloud و Yahoo و Aliyun وإعداداتها المسبقة غير متحقق منها.
- TLS ومجموعات الأحرف: اختبر SSL الضمني و STARTTLS والنص الصريح والشهادات الموقعة ذاتيا (مع `tls.trustAll` وبدونه) وعدم تطابق اسم المضيف وعدم تطابق وضع المنفذ واحدا واحدا على IMAP و POP3 و SMTP, وتقابل الإخفاقات رموزا مميزة مثل `TLS_FAILED` و `TIMEOUT`; وجرى التحقق من الموضوعات وأسماء العرض والنصوص وأسماء الملفات بترميزات GB18030 و GBK و GB2312 و Big5 و ISO-2022-JP و EUC-KR و UTF-8 في الحالات المعلنة وغير المعلنة والمعلنة خطأ.
- الأجهزة ودورة الحياة: محاكي Android 7.0 (API 24) وهاتفا Sony (Android 9) و Redmi (Android 13); تحرر الاتصالات والارتباطات والخيوط في ثماني طرق لإنهاء النص البرمجي (الخروج العادي, و `exit()`, و `engines.stopAll()`, والإيقاف القسري للمضيف أو المكون الإضافي, والترقية في المكان, وتعطيل المكون الإضافي وإلغاء تثبيته); مع إطفاء الشاشة (Doze) تفقد المراقبة اتصالها وتستعيده عند استيقاظ الجهاز, ويمكن لصفحة الإعدادات طلب الإعفاء من تحسين البطارية لمراقبة دون انقطاع.
- خط الأساس للأداء: الإدراج والبحث والتنزيل والإرسال وساعة من الانتظار في IDLE على صندوق وارد محلي من 10000 رسالة مع مرفق بحجم 50 MiB على JVM و Redmi و Sony مسجلة في `docs/dev/p6-performance-baseline.md`; مستندات الرسائل محدودة (للعناوين والترويسات وشجرة MIME والنصوص المضمنة حدود), فلا تستطيع المدخلات العدائية تفجير الجلسة.

******

### الأسئلة الشائعة

******

- **كيف أتحرى `AUTH_FAILED`?** تأكد من استخدام رمز التفويض أو كلمة مرور التطبيق لا كلمة مرور تسجيل الدخول, ومن تفعيل البروتوكول في إعدادات الويب (يفعل IMAP و POP3 كل على حدة); واستدع `client.test()` لترى نتيجة نقطة الاستقبال و SMTP ورمز الخطأ لكل منهما على حدة. في حسابات رموز الوصول يعني `AUTH_FAILED` عادة انتهاء صلاحية الرمز; ومع وجود `tokenProvider` يجدده المكون الإضافي ويعيد المحاولة مرة واحدة. تبين حقول الخطأ `code` و `details` و `retryable` ما إذا كانت إعادة المحاولة مجدية.
- **يجيب 163 / 126 بـ `Unsafe Login`?** ترفض خوادم IMAP لدى NetEase الاتصالات التي لم ترسل الأمر `ID`; يرسل المكون الإضافي `ID` مباشرة بعد تسجيل الدخول على كل اتصال IMAP, فلا ينبغي أن يحدث ذلك. وإن حدث مع ذلك, فأعد تفعيل خدمة IMAP في إعدادات الويب وأنشئ رمز تفويض جديدا.
- **البحث بالصينية لا يجد شيئا?** تتعامل الخوادم مع البحث بغير ASCII بطرق مختلفة: يرفضه Sina (فيتحول المكون الإضافي بنفسه إلى التصفية على جهة العميل), بينما يجيب QQ و 163 بصفر نتائج دون خطأ (لا ينطلق `fallback: 'client'` الافتراضي). استخدم `fallback: 'always'` على هذه الحسابات وضيق النطاق بـ `since` أو `limit`; تجلب تصفية النصوص على جهة العميل كل مرشح على حدة وقد تكون بطيئة في صندوق بريد كبير.
- **نجح `mail.connect` لكن أول `fetch` يفشل?** يفتح `connect` جلسة المكون الإضافي فقط ولا يتصل بخادم البريد; وأول أسلوب شبكي هو الذي يسجل الدخول (SMTP عند أول إرسال). استدع `client.test()` للتحقق من الحساب مسبقا.
- **تتوقف المراقبة بعد إطفاء الشاشة?** يجمد Doze في Android شبكة التطبيقات في الخلفية, فتفقد المراقبة اتصالها ويبلغ عن البريد الجديد بعد دقائق من استيقاظ الجهاز (يعيد المكون الإضافي الاتصال فور انتهاء Doze). لمراقبة دون انقطاع, استخدم زر الإرشاد في صفحة الإعدادات لطلب الإعفاء من تحسين البطارية; ولا تعيش المراقبة إلا أثناء تشغيل النص البرمجي وتغلق عند انتهائه.
- **كيف أوصل Outlook.com / Hotmail?** عطلت Microsoft المصادقة الأساسية للحسابات الشخصية, لذا لا يقبل الإعداد المسبق أي كلمة مرور. احفظ الحساب في صفحة إعدادات الإضافة واختر المصادقة "تسجيل الدخول بحساب Microsoft (المتصفح)": تفتح صفحة تسجيل دخول Microsoft في المتصفح, ولا يعود إلى الإضافة سوى رمز التفويض, وتجدد الإضافة رمز الوصول بنفسها; ثم تتصل السكربتات بالاسم المستعار. لا يزال بإمكان السكربت تمرير رمز وصول تم الحصول عليه في مكان آخر بوصفه `accessToken` وتحديثه عبر `tokenProvider`. إذا قالت صفحة الحسابات "يلزم تسجيل الدخول مجددا" فقد رفض التجديد (ألغي تسجيل الدخول أو انتهت صلاحيته): افتح قائمة الحساب واختر "تسجيل الدخول مجددا".
- **ماذا يستطيع حساب POP3?** لا يوجد سوى `INBOX` و `uid` هو سلسلة UIDL; يعمل الإدراج والقراءة والتنزيل والحذف والمراقبة بالاستطلاع, بينما تجيب العلامات والنقل والنسخ والإلحاق والمسح وإدارة المجلدات بـ `UNSUPPORTED_OPERATION`; ويجري البحث على جهة العميل بشروط الغلاف فقط.

******

### الصلاحيات والأمان

******

يلتزم المكون الإضافي بحدود صريحة:

- تحتفظ واجهات Binder الأصلية للمضيف بإذن التوقيع org.autojs.permission.PLUGIN. تقبل واجهة منفصلة محمية بالإذن العادي org.autojs.plugin.mail.permission.RUNTIME بيانات الاعتماد التي تقدمها التطبيقات ذات التوقيع المستقل وتتحقق من UID منشئ الجلسات والمراقبات. تبقى الحسابات المحفوظة والمراقبة الخلفية متاحة عبر واجهة المضيف الأصلية فقط.
- يخدم إذن INTERNET اتصالات IMAP و POP3 و SMTP بالخوادم التي يسميها السكربت, وللحسابات التي سجلت الدخول عبر المتصفح طلبات HTTPS إلى نقاط الرموز لدى Google (`oauth2.googleapis.com`) و Microsoft (`login.microsoftonline.com`) فقط: استبدال رمز التفويض, وتجديد رمز وصول على وشك الانتهاء, وإلغاء رمز Google عند الطلب. لا تقوم الإضافة بأي طلب آخر ولا تجمع أي بيانات.
- تنتقل كلمات المرور والرموز من النص البرمجي إلى المكون الإضافي في حقول Binder مخصصة, ولا تظهر أبدا في السجلات أو مستندات JSON أو رسائل الخطأ أو تقارير الأعطال, ولا تبقى في الذاكرة إلا طوال مدة الجلسة. الحسابات المحفوظة في صفحة الإعدادات مشفرة بمفتاح Android Keystore ومستبعدة من النسخ الاحتياطي. تخزن رموز تسجيل الدخول عبر المتصفح بالطريقة نفسها: لا يغادر رمز التحديث الجهاز أبدا, ولا يسلم إلى جلسة البريد سوى رمز الوصول, ولا يستطيع AutoJs6 ولا السكربت قراءتها; "إلغاء تسجيل الدخول" يتخلص منها فورا.
- تستخدم الاتصالات TLS افتراضيا (SSL أو STARTTLS حسب متطلبات المزود); ويجب طلب الاتصالات غير المشفرة والشهادات الموقعة ذاتيا صراحة لكل حساب.
- إذن REQUEST_IGNORE_BATTERY_OPTIMIZATIONS يخدم زر الإرشاد في صفحة الإعدادات فقط: يعرض الزر ما إذا كان النظام قد يوقف الإضافة مؤقتا في الخلفية, ويفتح مربع حوار النظام عند الطلب; لا تطلب الإضافة ذلك من تلقاء نفسها, ولا تعتمد أي ميزة على هذا الاستثناء. قاست مصفوفة المراقبة في P5 فائدة هذا الاستثناء: بعد انطفاء الشاشة لفترة (Doze) يجمد Android شبكة تطبيقات الخلفية, فتفقد المراقبة اتصالها, وتنتهي مهلة إعادة اتصالها, ولا يبلغ عن البريد الجديد إلا بعد دقائق من استيقاظ الجهاز (نحو أربع دقائق على Android 9; وتعيد الإضافة الاتصال فورا عند انتهاء Doze); ومع الاستثناء تبقى المراقبة متصلة.
- تخدم أربعة أذونات المراقبة في الخلفية في الإصدار 1.1.0 ولا شيء غيرها. يشغل FOREGROUND_SERVICE و FOREGROUND_SERVICE_SPECIAL_USE خدمة المراقبة (النوع `specialUse`, النوع الفرعي `mail_background_watch`, لأن مراقبة البريد اتصال مفتوح ينتظر دفع الخادم وليست مزامنة بيانات محدودة) مع إشعار واحد منخفض الأولوية; يطلب POST_NOTIFICATIONS في صفحة المراقبات فقط عند تفعيل مراقبة ليمكن عرض الإشعار على Android 13 وما بعده; يدعم RECEIVE_BOOT_COMPLETED مفتاح التشغيل عند الإقلاع في تلك الصفحة, وهو معطل افتراضيا ولا يفعل المستقبل إلا عند تشغيله. لا تبدأ الخدمة إلا من صفحة المراقبات أو من اشتراك المضيف, ولا تتصل إلا بالحسابات المحفوظة, وتبقي الأسرار داخل عملية الإضافة, ويحمل بث الإيقاظ إلى AutoJs6 ظرف الرسالة (دون متن أبدا) ولا يصل إلا إلى مستقبل خلف إذن التوقيع PLUGIN.

احصل على المكون الإضافي فقط من صفحة [Releases](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/releases) الرسمية أو من مركز المكونات الإضافية في AutoJs6. قد تفشل الحزم من مصادر غير معروفة في التحقق من المضيف أو تحمل مخاطر حتى لو بدا رقم الإصدار متطابقا.

******

### واجهة المكون الإضافي

******

المعلومات التالية موجهة لمطوري مضيف AutoJs6 والمكونات الإضافية; يستخدم المضيف هذه المعرفات لاكتشاف المكون الإضافي والتفاوض على التوافق:

```text
application id: io.github.supermonster003.autojs6.plugin.three.stamp.mail
plugin id: three-stamp-mail
engine: mail
variant: default
service action: org.autojs.plugin.MAIL
service category: mail
info action: org.autojs.plugin.INFO
aidl interface: org.autojs.plugin.mail.api.IMailPlugin
minimum host build: 5316 (6.8.0)
```

تنفذ `ThreeStampMailPluginService` عقد المضيف mail-api `org.autojs.plugin.mail.api.IMailPlugin` وتستجيب لـ `org.autojs.plugin.MAIL` (الفئة `mail`). تستجيب `ThreeStampMailPluginInfoService` لـ `org.autojs.plugin.INFO` بكائن PluginInfo. تتيح `WakeActivity` للمضيف تنشيط المكون الإضافي.

******

### خارطة الطريق

******

خطط المكون الإضافي وتقدمه مدونة كقائمة قابلة للتحقق في ROADMAP.md, منظمة حسب المرحلة مع معايير القبول ومستويات الأدلة. البنود غير المحددة لم تُنفذ.

- [عرض ROADMAP.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/blob/master/ROADMAP.md)

******

### سجل الإصدارات

******

#### v2.1.2

_2026/12/03_

- `إصلاح` عندما يختلف مظهر الإضافة عن مظهر النظام (مثل نظام فاتح والإضافة تتبع AutoJs6 الداكن) كان التشغيل البارد يعرض أولا وضع النظام ولغته ثم ينتقل إلى مظهر الإضافة. الآن تتذكر الإضافة آخر لغة ووضع ولون سمة في AutoJs6, فتستخدمها الشاشة الأولى للتشغيل البارد مباشرة; وفي Android 12 والإصدارات الأحدث تخبر النظام أيضا بمظهرها, لذا تستخدمه شاشة البدء مباشرة بدءا من التشغيل الثاني بعد التثبيت (في Android 11 والإصدارات الأقدم تبقى شاشة البدء تتبع النظام)
- `إصلاح` إضافة علامات النبر الناقصة إلى بقية نصوص الواجهة بالفرنسية والإسبانية
- `تحسين` توضيح في تعليمات الاستخدام و README أن تسجيل الدخول بحساب Google لا يتاح إلا لمستخدمي الاختبار المسجلين لهذا المشروع لدى Google, مع التوصية بكلمة مرور تطبيق أو رمز وصول يقدمه السكربت لحسابات Gmail الأخرى
- `تحسين` استبدال الروابط التي تشير إلى autojs6.com بعناوينها على GitHub (ينتهي النطاق في مارس 2027)

#### v2.1.1

_2026/11/20_

- `إصلاح` لم تعد الأسماء داخل عناصر سجل الإصدارات تظهر محاطة بعلامات اقتباس مائلة زائدة
- `إصلاح` إضافة علامات النبر الناقصة إلى بعض نصوص الواجهة بالفرنسية والإسبانية
- `تحسين` تُطوى صفحة سجل الإصدارات وتُوسَّع حسب الإصدار: يعرض الإصدار المطوي تاريخه وعدد العناصر في كل فئة, ويذكر الإصدار الموسَّع كل فئة مرة واحدة; يمكن توسيع جميع الإصدارات أو طيها دفعة واحدة, ويُفتح أحدث إصدار موسَّعا, ويعرض العنوان الفرعي اسم الإضافة
- `تحسين` إعادة كتابة تعليمات الاستخدام في مركز الإضافات في خمسة أقسام: البدء, والميزات الرئيسية, والاستخدام في السكربتات, والمتطلبات, والأسئلة الشائعة
- `تبعية` إضافة Jetpack Compose BOM 2026.09.00 (صفحة سجل الإصدارات)
- `تبعية` ترقية إضافات البناء المشتركة الإصدار 1.9.0 -> 1.9.7

#### v2.1.0

_2026/10/21_

- `ميزة` يمكن للتطبيقات ذات التوقيع المستقل الاتصال ببيانات اعتمادها الصريحة مع بقاء الحسابات المحفوظة والمراقبة الخلفية محمية بتوقيع المضيف

##### لمزيد من سجل الإصدارات

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/blob/master/app/src/main/assets/doc/CHANGELOG-ar.md)

******

### البناء والتحقق

******

يستهدف هذا القسم المطورين الراغبين في بناء المكون الإضافي من المصدر; ويمكن للمستخدمين العاديين ببساطة تثبيت ملف APK الجاهز من صفحة Releases.

بناء APK للتصحيح:

```powershell
.\gradlew.bat :app:assembleDebug
```

تشغيل اختبارات وحدة JVM وبناء APK اختبارات الأجهزة:

```powershell
.\gradlew.bat :mail-core:test :app:testDebugUnitTest :app:assembleDebugAndroidTest
```

بناء APK الإصدار:

```powershell
.\gradlew.bat :app:assembleRelease
```

جمع ناتج الإصدار وإلحاق الإصدار وملخص CRC32 باسم الملف:

```powershell
.\gradlew.bat :app:appendDigestToReleasedFiles
```

التحقق من تزامن مصادر التوثيق متعدد اللغات مع النواتج المولدة (يفرض ذلك CI أيضا):

```powershell
py .python\generate_markdown.py --check
```

يتطلب البناء JDK 21 أو أحدث و Android SDK 37; وتدار إصدارات Gradle والمكونات الإضافية مركزيا عبر `version.properties` و `io.github.supermonster003.autojs6-platform-versions`.

******

### التعريب وتوليد التوثيق

******

```text
.readme/common.json
.readme/lang_*.json
.readme/template_readme.md
.readme/template_plugin_instruction.md
.changelog/lang_*.json
.changelog/template_changelog.md
.python/generate_markdown.py
app/src/main/assets/doc/CHANGELOG-*.md
app/src/main/res/raw-*/plugin_instruction.md
```

ملفات JSON اللغوية في `.readme/` و `.changelog/` هي المصدر الوحيد لملف README وتعليمات مركز المكونات الإضافية وسجل التغييرات. عدل دائما مصادر JSON هذه وأعد تشغيل `py .python/generate_markdown.py`; ولا تحرر يدويا نواتج README و `plugin_instruction.md` وسجل التغييرات المولدة أبدا. شغل `py .python/generate_markdown.py --check` للتحقق من جميع النواتج المولدة.

******

### الترخيص

******

كود المشروع مرخص بموجب [Mozilla Public License 2.0](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/blob/master/LICENSE). المكونات الخارجية وتراخيصها مدرجة في [إشعارات الجهات الخارجية](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/blob/master/THIRD_PARTY_NOTICES.md).

نشكر مطوري [Eclipse Angus Mail](https://eclipse-ee4j.github.io/angus-mail/) و Jakarta Mail/Activation و GreenMail, وكذلك AutoJs6 و OpenCC و ⁨3-Stone AI⁩ و MCP Server و Pinyin4j على مراجع التنفيذ والتطوير. [المصادر والتراخيص](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/blob/master/THIRD_PARTY_NOTICES.md#project-origins-and-acknowledgements). هذا مشروع مستقل ولا يعني اعتمادهم له; تبقى الأسماء والحقوق لأصحابها. [اعتراضات الحقوق والتعاون](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/blob/master/RIGHTS_AND_TAKEDOWN.md).

******

### روابط

******

- مشروع AutoJs6: https://github.com/SuperMonster003/AutoJs6
- توثيق AutoJs6: https://supermonster003.github.io/AutoJs6-Documentation
- توثيق وحدة البريد: https://supermonster003.github.io/AutoJs6-Documentation/#/mail
- Eclipse Angus Mail: https://eclipse-ee4j.github.io/angus-mail/
- إشعارات الجهات الخارجية: https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Stamp-Mail/blob/master/THIRD_PARTY_NOTICES.md
