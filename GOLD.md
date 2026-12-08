# Gold build

This branch adds a Gold-style settings menu on top of the fork in this repo.

## What is added

- `TMessagesProj/src/main/java/org/telegram/ui/GoldSettingsActivity.java`
  A settings screen with the sections General, Dialogs, Stories, Messages,
  Topics, Navigation drawer, Profile, Notifications, Privacy and Security,
  Shared Media, Downloads and Ads.
- A "Telegram Gold" row in `SettingsActivity` that opens it (item id 96).
- `ChatActivity.addSponsoredMessages` returns early when the Ads switch is on,
  so sponsored posts are never requested. This is a device-side filter; it
  does not change the account on the server.
- `.github/workflows/gold-build.yml` builds the APK on GitHub's runners.

## How the switches work

Every switch maps to a preference key this fork already reads, and calls
`ForkSettings.applyEffect` for the same side effects, so the Gold screen and
Fork Settings stay consistent instead of duplicating option logic. Sections
whose features are not written yet show a note rather than a switch that does
nothing.

## Building

The workflow needs the fork's native submodules and the NDK:

```
git clone --recursive <this repo>
cd <this repo>
printf 'APP_ID = <id>\nAPP_HASH = <hash>\n' >> gradle.properties
./gradlew :TMessagesProj_App:assembleAfatRelease
```

`APP_ID` and `APP_HASH` come from https://my.telegram.org. Without them the app
builds and installs but cannot log in.

## Licensing

Upstream Telegram for Android and this fork are GPL-2.0. Any build distributed
from this source must ship the corresponding source too. Do not use Telegram's
name or logo for the app; use your own name, package name and icon.
