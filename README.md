<p align="center">
  <img src="icon.png" width="128" alt="InstaShare icon" />
</p>

<h1 align="center">InstaShare</h1>

<p align="center">
  <a href="https://github.com/timsoid/InstaShare/releases"><img alt="Version" src="https://img.shields.io/badge/version-1.4-blue" /></a>
  <img alt="Platform" src="https://img.shields.io/badge/Android-8.0%2B-green" />
  <img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-2.0-blueviolet" />
  <a href="LICENSE"><img alt="License" src="https://img.shields.io/github/license/timsoid/InstaShare" /></a>
</p>

<p align="center">
  <a href="README.ru.md">🇷🇺 Русская версия</a>
</p>

Share Instagram videos and watch them right in Telegram. A regular Instagram link has
to be opened separately, but the link InstaShare creates shows the video directly in
Telegram — and you can save it.

When you share a link from Instagram, the app rewrites the `instagram.com` domain to a
preview domain (default `kkclip.com`), copies the rewritten link to the clipboard, and
opens the app of your choice (Telegram by default), where you paste the link.

## ✨ Features

- 🔗 Rewrites the Instagram domain for a video preview
- 📋 Copies the rewritten link automatically
- 🚀 Opens the app of your choice (default: Telegram)
- ⚙️ Configurable replacement domain and target app
- 🔄 Update check via GitHub

## 📲 Installation

Download the latest APK from **[Releases](https://github.com/timsoid/InstaShare/releases)**
and install it. Requires **Android 8.0+**.

## 🚀 How to use

1. Open a video in Instagram and tap **Share**.
2. Choose **InstaShare**.
3. When Telegram opens, pick a chat and paste the link.
4. Wait for the video preview to load and send the message.

You can change the replacement domain and the target app in **Settings** (app icon in
the launcher). The settings screen also shows whether a new version is available.

If the current domain stops working, you can find the new one in the support chat:
[Telegram](https://t.me/+s-A1zocmj3lkMzdi).

## 📊 Analytics & Privacy

The app uses [Yandex AppMetrica](https://appmetrica.io) and sends anonymized statistics:
launches, app version, device model and Android version. The links and text you share are
**not collected**: the app never sends them anywhere, they are processed only on the device.

Analytics cannot be disabled inside the app. If that matters, build a fork without the
AppMetrica key (see below: without a key analytics does not start) or block the app's
network access in system settings.

To check for updates, the app calls the GitHub API (`api.github.com`) when settings are
opened.

## 🔧 Build

```bash
./gradlew assembleRelease
```

Optional parameters:

- `local.properties`: `appmetrica.apiKey=<key>`. Without the key AppMetrica does not start.
- `keystore.properties` (template: `keystore.properties.example`): data for signing the
  release build. Without the file the APK is built unsigned.

## 🔏 Signature verification

```bash
apksigner verify --print-certs InstaShare-<version>.apk
```

Release certificate SHA-256:

```
ff182d5558057a7849cb13c3c308d861bf228f4afafa37e569e50f47f71ee11c
```

## 📄 License

[MIT](LICENSE)
