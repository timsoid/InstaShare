# InstaShare

🌐 [Русская версия](README.ru.md)

InstaShare lets you share Instagram videos and watch them right in Telegram. A regular
Instagram link has to be opened separately, but the link InstaShare creates shows the
video directly in Telegram — and you can save it.

When you share a link from Instagram, the app replaces `instagram.com` with a preview
domain (default `kkclip.com`), copies the rewritten link to the clipboard, and opens
your chosen app (Telegram by default), where you paste the link.

## Installation

Download the APK from **Releases** and install it. Requires **Android 8.0+**.

## Usage

1. Open a video in Instagram and tap "Share".
2. Choose **InstaShare**.
3. When Telegram opens, pick a chat and paste the link.
4. Wait for the video preview to load and send the message.

You can change the replacement domain and the target app in settings (app icon in the
launcher). The settings screen also shows whether a new version is available on GitHub.

If the current domain stops working, you can find the new one in the support chat:
[Telegram](https://t.me/+s-A1zocmj3lkMzdi).

## Analytics & Privacy

The app uses [Yandex AppMetrica](https://appmetrica.io) and sends anonymized statistics:
launches, app version, device model and Android version. The links and text you share are
**not collected**: the app never sends them anywhere, they are processed only on the device.

Analytics cannot be disabled inside the app. If that matters, build a fork without the
AppMetrica key (see below: without a key analytics does not start) or block the app's
network access in system settings.

To check for updates, the app calls the GitHub API (`api.github.com`) when settings are
opened.

## Build

```
./gradlew assembleRelease
```

Optional parameters:

- `local.properties`: `appmetrica.apiKey=<key>`. Without the key AppMetrica does not start.
- `keystore.properties` (template: `keystore.properties.example`): data for signing the
  release build. Without the file the APK is built unsigned.

## Signature verification

```
apksigner verify --print-certs InstaShare-<version>.apk
```

Release certificate SHA-256:

```
ff182d5558057a7849cb13c3c308d861bf228f4afafa37e569e50f47f71ee11c
```

## License

[MIT](LICENSE)
