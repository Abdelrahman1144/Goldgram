<div align="center">

<img src="docs/icon.png" width="112" alt="Goldgram">

# جولدمارك · Goldgram

نسخة تيليجرام للأندرويد بإعدادات Gold: شاشة إعدادات واحدة بتجمع ٤٦ مفتاح في ١٢ قسم — الدردشات والقصص والرسائل والمواضيع والقائمة الجانبية والملف الشخصي والإشعارات والخصوصية (ومعاها الدردشات المخفية) والوسائط المشتركة والتنزيلات والإعلانات.

*An Android Telegram client with a Gold settings screen: 46 switches across 12 sections — dialogs, stories, messages, topics, the navigation drawer, profile, notifications, privacy with hidden chats, shared media, downloads and ads.*

![release](https://img.shields.io/github/v/release/Abdelrahman1144/Goldgram?style=for-the-badge&labelColor=4C1D95&color=7C3AED)
![downloads](https://img.shields.io/endpoint?url=https://raw.githubusercontent.com/Abdelrahman1144/Goldgram/dev/docs/downloads.json&style=for-the-badge&labelColor=4C1D95&color=7C3AED)
![platform Android](https://img.shields.io/badge/platform-Android-7C3AED?style=for-the-badge&labelColor=4C1D95&color=7C3AED&logo=android&logoColor=white)
![min Android 6.0+](https://img.shields.io/badge/min%20Android-6.0%2B-6D28D9?style=for-the-badge&labelColor=4C1D95&color=6D28D9)
![license GPL-2.0](https://img.shields.io/badge/license-GPL--2.0-8B5CF6?style=for-the-badge&labelColor=4C1D95&color=8B5CF6)
![unofficial](https://img.shields.io/badge/unofficial-Telegram%20client-DC2626?style=for-the-badge&labelColor=4C1D95)

[🎯 إيه هو البرنامج؟](#s1) · [✨ أهم المزايا](#s2) · [🔑 إزاي المفاتيح بتشتغل](#s3) · [📥 التركيب من ملف APK](#s4) · [🔄 التحديث](#s5) · [🕘 سجل الإصدارات](#s6) · [📥 التحميل](#s7) · [🔒 الخصوصية](#s8) · [🧩 البناء من المصدر](#s9) · [📜 الترخيص والاعتمادات](#s10)

</div>


> ## ⚠️ الترخيص والحقوق / License and credits

> **GPL-2.0.** الكود ده مبني على [Telegram for Android](https://github.com/DrKLO/Telegram) الرسمي، وعن طريق فورك [forkgram/TelegramAndroid](https://github.com/forkgram/TelegramAndroid). الاتنين تحت رخصة GNU GPL الإصدار 2. كل التعديلات اللي في المستودع ده (شاشة إعدادات Gold والاسم والأيقونة) تحت نفس الرخصة، والكود المصدري الكامل متاح هنا. أي حد يوزّع نسخة مبنية من الكود ده لازم يوزّع معاها الكود المصدري.
>
> **GPL-2.0.** This is built on the official [Telegram for Android](https://github.com/DrKLO/Telegram) source through the [forkgram/TelegramAndroid](https://github.com/forkgram/TelegramAndroid) fork. Both are licensed under the GNU General Public License v2. Every change in this repository (the Gold settings screen, the name, the icon) is under the same license, and the complete source is right here. Anyone distributing a build from this source must ship the corresponding source with it.
>
> **مش تابع لتيليجرام.** التطبيق ده مش تابع لشركة Telegram ولا معتمد منها، والاسم والشعار بتوع تيليجرام مش مستخدمين هنا. / **Not affiliated with Telegram.** This app is not made by, endorsed by or connected to Telegram, and Telegram's name and logo are not used here.
>
> **مفتاح التوقيع.** النسخ المنشورة هنا متوقّعة بالمفتاح التجريبي العام اللي جاي مع سورس الفورك (`TMessagesProj/config/test.keystore`)، فمفيش ضمان هوية من التوقيع، وأي حد عنده السورس يقدر يبني نسخة بنفس التوقيع. عشان كده النسخ دي للتجربة والاستخدام الشخصي. / **Signing key.** The builds published here are signed with the public test key that ships with the fork's source (`TMessagesProj/config/test.keystore`), so the signature proves no identity, and anyone with the source can build with the same key. Treat these builds as test and personal-use builds.


<a id="s1"></a>

## 🎯 إيه هو البرنامج؟

تيليجرام زي ما هو، بنفس المحادثات والقنوات والمكالمات وكل حاجة، بس بزيادة شاشة إعدادات اسمها **Gold** بتجمع الاختيارات اللي بتتوه في إعدادات الفورك في مكان واحد منظّم، بأيقونة تاج واسم وباكدج مستقلين.

*The same Telegram you know — chats, channels, calls, everything — plus a **Gold** settings screen that pulls the fork's scattered options into one organised place, with a crown icon, its own name and its own package.*

- الباكدج: `com.abdelrahman.goldgram` — يعني بيتثبت جنب تيليجرام الرسمي، مش فوقه. / Package `com.abdelrahman.goldgram`, so it installs next to official Telegram, not over it.
- اللغة: كل لغات تيليجرام زي ما هي، والعربي بيتفعّل من إعدادات اللغة جوه التطبيق. / Every Telegram language is inherited; Arabic is switched on from the in-app language settings.
- الواجهة الأصلية زي ما هي، مفيش تغيير في الشكل — الزيادة كلها في الإعدادات. / The original interface is untouched; the addition is in the settings.


<a id="s2"></a>

## ✨ أهم المزايا

| | القسم | أمثلة من اللي جواه |
|---|---|---|
| ⚙️ | عام · General | رابط مباشر لإعدادات الفورك الكاملة، ومفتاح إخفاء تلميحات التطبيق |
| 💬 | الدردشات · Dialogs | إخفاء صور الدردشات، إخفاء جهات الاتصال اللي ما كلمتهاش، تثبيت الدردشات بين الحسابات، إخفاء البحث العام |
| 📖 | القصص · Stories | إخفاء القصص من الأرشيف، من غير ستيكر ترحيب في الدردشات الفاضية |
| ✉️ | الرسائل · Messages | بدون معاينة روابط، بدون رد فعل بالضغط المزدوج، إخفاء الودجات تحت الرسائل، إخفاء محرر الذكاء الاصطناعي |
| 🧵 | المواضيع · Topics | مواضيع المجموعات |
| 📂 | القائمة الجانبية · Navigation drawer | إخفاء تبويب الأخبار، إخفاء تبويب جهات الاتصال، إخفاء الشريط السفلي بالكامل |
| 👤 | الملف الشخصي · Profile | تمويه رقم الهاتف والاسم والمعرّف في بروفايلك، إخفاء نقاط آخر ظهور |
| 🔔 | الإشعارات · Notifications | بدون سطر تعليق في إشعار لقطة الشاشة، ضوابط GIF والمكالمات بالبلوتوث |
| 🔒 | الخصوصية والأمان · Privacy and Security | حظر لقطات الشاشة، تمويه الحقول الخاصة في كل التطبيق، الحسابات المخفية ورا قفل |
| 🖼️ | الوسائط المشتركة · Shared Media | تبويبات الوسائط |
| ⬇️ | التنزيلات · Downloads | جودة أقل على اتصال الأقمار، إخفاء الملفات الأخيرة عند إرفاق مستند |
| 📢 | الإعلانات · Ads | إيقاف طلب الرسائل الممولة من جهة التطبيق |


<a id="s3"></a>

## 🔑 إزاي المفاتيح بتشتغل

كل مفتاح في Gold مربوط بمفتاح إعدادات موجود أصلاً في الفورك، وبيعمل نفس التأثير بالظبط (بينادي `ForkSettings.applyEffect`)، فشاشة Gold وإعدادات الفورك بيفضلوا متسقين ومفيش منطق مكرر. الأقسام اللي ميزتها لسه ما اتكتبتش بتظهر فيها ملاحظة بدل مفتاح مش شغال.

*Every Gold switch maps to a preference key the fork already reads and runs the same side effects (`ForkSettings.applyEffect`), so the Gold screen and Fork Settings stay consistent instead of duplicating option logic. A section whose feature is not written yet shows a note rather than a switch that does nothing.*

مفتاح **الإعلانات** بيوقف طلب الرسائل الممولة من جهة التطبيق، فهو فلتر على الجهاز ومش بيغيّر حاجة في حسابك على السيرفر. / The **Ads** switch stops sponsored messages from being requested on the device; it is a device-side filter and does not change anything on your account.


<a id="s4"></a>

## 📥 التركيب من ملف APK / Install from the APK

1. افتح [صفحة الإصدارات](https://github.com/Abdelrahman1144/Goldgram/releases/latest) ونزّل ملف الـ APK. / Open the [releases page](https://github.com/Abdelrahman1144/Goldgram/releases/latest) and download the APK.
2. افتح الملف على الهاتف. لو أندرويد طلب السماح بالتثبيت من مصدر غير معروف، فعّله. / Open the file on the phone. If Android asks, allow installing from this source.
3. التطبيق هيتثبت باسم **Goldgram** وباكدج `com.abdelrahman.goldgram`، جنب تيليجرام الرسمي. / It installs as **Goldgram** with package `com.abdelrahman.goldgram`, next to official Telegram.
4. سجّل دخولك برقمك كالعادة. / Sign in with your number as usual.

> ملاحظة: التطبيق بيطلب نفس صلاحيات تيليجرام لأنه نفس العميل. / Note: it asks for the same permissions as Telegram because it is the same client.


<a id="s5"></a>

## 🔄 التحديث / Updates

التحديث بييجي بملف APK جديد من [صفحة الإصدارات](https://github.com/Abdelrahman1144/Goldgram/releases)، وبيتثبت فوق القديم طول ما التوقيع هو نفسه. لو المفتاح اتغيّر في نسخة جاية، هتحتاج تشيل النسخة القديمة وتثبّت الجديدة، وهنكتبها في ملاحظات الإصدار. / Updates arrive as a new APK on the [Releases page](https://github.com/Abdelrahman1144/Goldgram/releases) and install over the old one as long as the signing key is the same. If the key ever changes, you will need to uninstall the old build first, and the release notes will say so.


<a id="s6"></a>

## 🕘 سجل الإصدارات / Version history

| الإصدار | versionCode | اللي اتغير |
|---|---|---|
| `v13.4.7.0` | 742109 | أول نسخة: شاشة إعدادات Gold بـ١٢ قسم و٤٦ مفتاح، اسم وأيقونة وباكدج مستقلين، ومفتاح إيقاف الرسائل الممولة. |

التفاصيل الكاملة في [CHANGELOG.md](CHANGELOG.md). / Full details in [CHANGELOG.md](CHANGELOG.md).


<a id="s7"></a>

## 📥 التحميل / Download

**[⬇️ أحدث إصدار · Latest release](https://github.com/Abdelrahman1144/Goldgram/releases/latest)**

بصمة الملف موجودة في [SHA256SUMS.txt](SHA256SUMS.txt)، والخصوصية بالتفصيل في [PRIVACY.md](PRIVACY.md). / The file's checksum is in [SHA256SUMS.txt](SHA256SUMS.txt), and privacy is written out in [PRIVACY.md](PRIVACY.md).


<a id="s8"></a>

## 🔒 الخصوصية / Privacy

التطبيق بيتصل بسيرفرات تيليجرام زي أي عميل رسمي، ومفيش أي إعلانات أو تحليلات أو سيرفر إضافي من عندنا. تفاصيل أكتر في [PRIVACY.md](PRIVACY.md). / The app talks to Telegram's servers like any official client. There are no ads, no analytics and no extra server of ours. More in [PRIVACY.md](PRIVACY.md).


<a id="s9"></a>

## 🧩 البناء من المصدر / Build from source

- الكود كله هنا، وشاشة Gold في `TMessagesProj/src/main/java/org/telegram/ui/GoldSettingsActivity.java`، وتفاصيل التعديلات في [GOLD.md](GOLD.md). / All the code is here; the Gold screen is `TMessagesProj/src/main/java/org/telegram/ui/GoldSettingsActivity.java`, and the change log of the fork work is in [GOLD.md](GOLD.md).
- البيلد محتاج الـ submodules والـ NDK، و`APP_ID` و`APP_HASH` من [my.telegram.org](https://my.telegram.org): / The build needs the submodules and the NDK, plus `APP_ID` and `APP_HASH` from [my.telegram.org](https://my.telegram.org):

```sh
git clone --recursive https://github.com/Abdelrahman1144/Goldgram.git
cd Goldgram
printf 'APP_ID = <id>\nAPP_HASH = <hash>\n' >> gradle.properties
./gradlew :TMessagesProj_App:assembleAfatRelease
```

- النسخ اللي هنا مبنية على GitHub Actions: [`.github/workflows/gold-build.yml`](.github/workflows/gold-build.yml) بيبني APK لكل push على `dev`، وبياخد `APP_ID` و`APP_HASH` من أسرار المستودع (`GOLD_APP_ID` / `GOLD_APP_HASH`) — مش مكتوبين في الكود. / The builds here come from GitHub Actions: [`.github/workflows/gold-build.yml`](.github/workflows/gold-build.yml) builds an APK on every push to `dev`, taking `APP_ID` and `APP_HASH` from the repository secrets (`GOLD_APP_ID` / `GOLD_APP_HASH`) — they are never in the code.


<a id="s10"></a>

## 📜 الترخيص والاعتمادات / License and credits

| | |
|---|---|
| 📜 | الرخصة: GNU GPL v2 — نصها في [LICENSE](LICENSE). / License: GNU GPL v2, full text in [LICENSE](LICENSE). |
| 🙏 | الأساس: [Telegram for Android](https://github.com/DrKLO/Telegram) و [forkgram/TelegramAndroid](https://github.com/forkgram/TelegramAndroid)، وكل الشكر لأصحابهم. / Built on Telegram for Android and the forkgram fork; credit to both. |
| 🛠️ | اللي اتضاف هنا: شاشة إعدادات Gold، الاسم والأيقونة والباكدج، وملف البيلد. / Added here: the Gold settings screen, the name, icon and package, and the build workflow. |
| ⚠️ | مش تابع لتيليجرام، والاسم والشعار بتوعها مش مستخدمين. / Not affiliated with Telegram; its name and logo are not used. |


<a id="s11"></a>

## 👨‍💻 المطور / Developer

**عبدالرحمن عبدالونيس** — [@Abdelrahman1144](https://github.com/Abdelrahman1144)

تطبيقات أندرويد عربية، مجانية وبدون إعلانات. / Arabic-first Android apps. Free, no ads.

**صدقة جارية على والداي، الله يعطيهم الصحة والعافية.**
