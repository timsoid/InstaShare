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
  <a href="https://github.com/timsoid/InstaShare/releases/latest/download/InstaShare-1.4.apk"><img src="https://img.shields.io/badge/Download_APK-4CAF50?style=for-the-badge&logo=android&logoColor=white" alt="Download APK" /></a>
</p>

<p align="center">
  <a href="#english">🇬🇧 English</a> &nbsp;·&nbsp; <a href="#russian">🇷🇺 Русский</a>
</p>

---

<a id="english"></a>

## 🇬🇧 English

Share Instagram videos and watch them right in Telegram. A regular Instagram link has
to be opened separately, but the link InstaShare creates shows the video directly in
Telegram — and you can save it.

When you share a link from Instagram, the app rewrites the `instagram.com` domain to a
preview domain (default `kkclip.com`), copies the rewritten link to the clipboard, and
opens the app of your choice (Telegram by default), where you paste the link.

### ✨ Features

- 🔗 Rewrites the Instagram domain for a video preview
- 📋 Copies the rewritten link automatically
- 🚀 Opens the app of your choice (default: Telegram)
- ⚙️ Configurable replacement domain and target app
- 🔄 Update check via GitHub

### 📱 Screenshots

<p align="center">
  <img src="app_en.png" width="220" alt="InstaShare settings (EN)" />
  <img src="screen_en.png" width="220" alt="Example post with video in Telegram" />
</p>

### 📲 Installation

Download the latest APK from **[Releases](https://github.com/timsoid/InstaShare/releases)**
and install it. Requires **Android 8.0+**.

### 🚀 How to use

1. Open a video in Instagram and tap **Share**.
2. Choose **InstaShare**.
3. When Telegram opens, pick a chat and paste the link.
4. Wait for the video preview to load and send the message.

You can change the replacement domain and the target app in **Settings** (app icon in
the launcher). The settings screen also shows whether a new version is available.

If the current domain stops working, you can find the new one in the support chat:
[Telegram](https://t.me/+s-A1zocmj3lkMzdi).

### 📊 Analytics & Privacy

The app uses [Yandex AppMetrica](https://appmetrica.io) and sends anonymized statistics:
launches, app version, device model and Android version. The links and text you share are
**not collected**: the app never sends them anywhere, they are processed only on the device.

Analytics cannot be disabled inside the app. If that matters, build a fork without the
AppMetrica key (see below: without a key analytics does not start) or block the app's
network access in system settings.

To check for updates, the app calls the GitHub API (`api.github.com`) when settings are
opened.

### 🔧 Build

```bash
./gradlew assembleRelease
```

Optional parameters:

- `local.properties`: `appmetrica.apiKey=<key>`. Without the key AppMetrica does not start.
- `keystore.properties` (template: `keystore.properties.example`): data for signing the
  release build. Without the file the APK is built unsigned.

### 🔏 Signature verification

```bash
apksigner verify --print-certs InstaShare-<version>.apk
```

Release certificate SHA-256:

```
ff182d5558057a7849cb13c3c308d861bf228f4afafa37e569e50f47f71ee11c
```

---

<a id="russian"></a>

## 🇷🇺 Русский

<p align="center">
  <img src="icon.png" width="128" alt="Иконка InstaShare" />
</p>

<h3 align="center">InstaShare</h3>

<p align="center">
  <a href="https://github.com/timsoid/InstaShare/releases"><img alt="Версия" src="https://img.shields.io/badge/version-1.4-blue" /></a>
  <img alt="Платформа" src="https://img.shields.io/badge/Android-8.0%2B-green" />
  <img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-2.0-blueviolet" />
  <a href="LICENSE"><img alt="Лицензия" src="https://img.shields.io/github/license/timsoid/InstaShare" /></a>
</p>

<p align="center">
  <a href="https://github.com/timsoid/InstaShare/releases/latest/download/InstaShare-1.4.apk"><img src="https://img.shields.io/badge/Скачать_APK-4CAF50?style=for-the-badge&logo=android&logoColor=white" alt="Скачать APK" /></a>
</p>

InstaShare позволяет делиться видео из Instagram и смотреть их прямо в Telegram.
Обычную ссылку на Instagram нужно открывать отдельно, а ссылка, которую делает
InstaShare, показывает видео прямо в Telegram — и его можно сохранить.

Когда вы делитесь ссылкой из Instagram, приложение заменяет домен `instagram.com`
на домен для предпросмотра (по умолчанию `kkclip.com`), копирует изменённую ссылку
в буфер обмена и открывает выбранное приложение (по умолчанию Telegram), куда вы
вставляете ссылку.

### ✨ Возможности

- 🔗 Замена домена Instagram для предпросмотра видео
- 📋 Автоматическое копирование изменённой ссылки
- 🚀 Открытие выбранного приложения (по умолчанию Telegram)
- ⚙️ Настраиваемые домен и приложение для открытия
- 🔄 Проверка обновлений через GitHub

### 📱 Скриншоты

<p align="center">
  <img src="app_ru.png" width="220" alt="Настройки InstaShare (RU)" />
  <img src="screen_en.png" width="220" alt="Пример поста с видео в Telegram" />
</p>

### 📲 Установка

Скачайте свежий APK из раздела **[Releases](https://github.com/timsoid/InstaShare/releases)**
и установите. Требуется **Android 8.0+**.

### 🚀 Как пользоваться

1. В Instagram откройте видео и нажмите **«Поделиться»**.
2. Выберите **InstaShare**.
3. Когда откроется Telegram, выберите чат и вставьте ссылку.
4. Дождитесь загрузки предпросмотра видео и отправьте сообщение.

Домен для замены и приложение для открытия меняются в **настройках** (иконка
приложения в лаунчере). Там же показывается, есть ли новая версия на GitHub.

Если текущий домен перестал работать, узнать новый можно в чате поддержки:
[Telegram](https://t.me/+s-A1zocmj3lkMzdi).

### 📊 Аналитика и приватность

Приложение использует [Яндекс AppMetrica](https://appmetrica.io) и отправляет
обезличенную статистику: запуски, версию приложения, модель устройства и версию
Android. Ссылки и текст, которыми вы делитесь, **не собираются**: приложение не
отправляет их никуда, они обрабатываются только на устройстве.

Отключить аналитику в приложении нельзя. Если это важно, соберите форк без ключа
AppMetrica (см. ниже: без ключа аналитика не запускается) или запретите
приложению доступ к сети в настройках системы.

Для проверки обновлений приложение обращается к GitHub API (`api.github.com`)
при открытии настроек.

### 🔧 Сборка

```bash
./gradlew assembleRelease
```

Необязательные параметры:

- `local.properties`: `appmetrica.apiKey=<ключ>`. Без ключа AppMetrica не запускается.
- `keystore.properties` (шаблон: `keystore.properties.example`): данные для подписи
  release-сборки. Без файла APK собирается неподписанным.

### 🔏 Проверка подписи

```bash
apksigner verify --print-certs InstaShare-<версия>.apk
```

SHA-256 сертификата релизов:

```
ff182d5558057a7849cb13c3c308d861bf228f4afafa37e569e50f47f71ee11c
```

### 📄 Лицензия

[MIT](LICENSE)
