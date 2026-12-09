# سجل التغييرات · Changelog

## v13.4.7.0 — versionCode 742109

أول نسخة منشورة من Goldgram، مبنية على forkgram/TelegramAndroid.

**الجديد**
- شاشة إعدادات **Gold** جديدة (‏`GoldSettingsActivity`) فيها ١٢ قسم و٤٦ مفتاح: عام، الدردشات، القصص، الرسائل، المواضيع، القائمة الجانبية، الملف الشخصي، الإشعارات، الخصوصية والأمان، الوسائط المشتركة، التنزيلات، الإعلانات.
- صف «Gold Settings» في شاشة إعدادات تيليجرام بيفتح الشاشة الجديدة.
- مفتاح الإعلانات بيوقف طلب الرسائل الممولة من جهة التطبيق (فلتر على الجهاز، مش تغيير في الحساب).
- هوية مستقلة: الاسم **Goldgram**، الباكدج `com.abdelrahman.goldgram`، وأيقونة التاج في كل مقاسات الأيقونات مع الأيقونة الدائرية.
- شيل أيقونات تيليجرام الأصلية وأيقونات الفورك من منتقي الأيقونات جوه التطبيق، ومسح ١٨٧ ملف أيقونة مش مستخدم.
- بيلد على GitHub Actions (‏`.github/workflows/gold-build.yml`) بيطلع APK لكل push على `dev`، وبياخد `APP_ID` و`APP_HASH` من أسرار المستودع.

**What's new**
- A new **Gold** settings screen (`GoldSettingsActivity`) with 12 sections and 46 switches: General, Dialogs, Stories, Messages, Topics, Navigation drawer, Profile, Notifications, Privacy and Security, Shared Media, Downloads, Ads.
- A "Gold Settings" row in Telegram's settings opens the new screen.
- The Ads switch stops sponsored messages from being requested on the device (a device-side filter, not an account change).
- Its own identity: the name **Goldgram**, the package `com.abdelrahman.goldgram`, and the crown icon at every density including the round one.
- Telegram's original and the fork's own icons are gone from the in-app icon picker, and 187 unreachable icon files were deleted.
- GitHub Actions build (`.github/workflows/gold-build.yml`) producing an APK on every push to `dev`, taking `APP_ID` and `APP_HASH` from repository secrets.

**الملف / File**
- `Goldgram-13.4.7.0.apk` — 59,710,752 بايت / bytes
- SHA-256: `89c2c84297fafac425ec3b5a31fd8ff10b19702258262b093a9453afcac583ef`
- شهادة التوقيع SHA-256 / signing certificate SHA-256: `156ebcff11041c72ff91239139b52cc3eaabcdf1b441bad81f6a29c098902bba`

**ملاحظة / Note**
- متوقّع بالمفتاح التجريبي العام اللي جاي مع سورس الفورك، فالتوقيع مش بيثبت هوية. / Signed with the public test key shipped with the fork's source, so the signature proves no identity.
- مفيش تغيير في شكل تيليجرام نفسه؛ الزيادة كلها في الإعدادات. / Telegram's own interface is unchanged; the addition is in the settings.
