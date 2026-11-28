import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
}

fun loadProps(file: File): Properties = Properties().apply {
    if (file.exists()) file.inputStream().use { load(it) }
}

val keystoreProps = loadProps(rootProject.file("keystore.properties"))
val localProps = loadProps(rootProject.file("local.properties"))

android {
    namespace = "ru.timsoid.instashare"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "ru.timsoid.instashare"
        minSdk = 26
        targetSdk = 36
        versionCode = 3
        versionName = "1.4"

        // Ключ AppMetrica берётся из local.properties (не коммитится).
        // Если ключа нет, аналитика не запускается.
        val appMetricaKey = localProps.getProperty("appmetrica.apiKey", "")
        buildConfigField("String", "APPMETRICA_API_KEY", "\"$appMetricaKey\"")
        // owner/repo на GitHub для проверки обновлений. Пусто = проверка отключена.
        buildConfigField("String", "GITHUB_REPO", "\"\"")

        androidResources {
            localeFilters += listOf("ru", "en")
        }
    }

    signingConfigs {
        if (keystoreProps.getProperty("storeFile") != null) {
            create("release") {
                storeFile = file(keystoreProps.getProperty("storeFile"))
                storePassword = keystoreProps.getProperty("storePassword")
                keyAlias = keystoreProps.getProperty("keyAlias")
                keyPassword = keystoreProps.getProperty("keyPassword")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true // Вырезает неиспользуемый код
            isShrinkResources = true // Вырезает неиспользуемые картинки и XML
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfigs.findByName("release")?.let { signingConfig = it }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        buildConfig = true
    }
}

tasks.register<Copy>("renameReleaseApk") {
    dependsOn("assembleRelease")
    from(layout.buildDirectory.dir("outputs/apk/release"))
    include("app-release.apk")
    rename { "InstaShare-${android.defaultConfig.versionName}.apk" }
    into(layout.buildDirectory.dir("dist"))
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation("io.appmetrica.analytics:analytics:8.0.1")
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}
