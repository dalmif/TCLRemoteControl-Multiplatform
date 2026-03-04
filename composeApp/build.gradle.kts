import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.multiplatform")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.compose")
}

kotlin {
    androidTarget {

    }
    jvm("desktop") {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
    }

    sourceSets {
        val commonMain by getting {
            dependencies {
                implementation(compose.runtime)
                implementation(compose.foundation)
                implementation(compose.material3)
                implementation(compose.ui)
                implementation(compose.components.resources)

                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")

                implementation("io.insert-koin:koin-core:4.1.1")
                implementation("io.insert-koin:koin-compose:4.1.1")

                implementation("org.jetbrains.androidx.lifecycle:lifecycle-runtime-compose:2.8.4")

            }
        }
        val androidMain by getting {
            dependsOn(commonMain)
            dependencies {
                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")
                implementation("androidx.activity:activity-compose:1.12.4")
                implementation("androidx.appcompat:appcompat:1.7.1")
                implementation("androidx.core:core-ktx:1.17.0")
                implementation("io.insert-koin:koin-android:4.1.1")
            }
        }
        val desktopMain by getting {
            dependsOn(commonMain)
            dependencies {
                implementation(compose.desktop.common)
                implementation(compose.desktop.currentOs)
                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-swing:1.10.2")
            }
        }
    }
}

android {
    namespace = "com.tclremote"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.tclremote"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        compose = true
    }
}

compose.desktop {
    application {
        from(kotlin.targets["desktop"])
        mainClass = "MainKt"
        // Use a full JDK that includes jpackage (Android Studio's JBR does not).
        // Set PACKAGE_JDK to your JDK 17+ path, e.g. from Homebrew: /opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home
        javaHome = "/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home"
        nativeDistributions {
            packageName = "TCL Remote"
            targetFormats(TargetFormat.Dmg)
            macOS {
                packageVersion = "1.0.0"
                bundleID = "com.tclremote"
                iconFile.set(project.file("icon.icns"))
            }
        }
    }
}
