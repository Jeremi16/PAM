plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.sqldelight)
}

kotlin {
    androidTarget()
    listOf(iosX64(), iosArm64(), iosSimulatorArm64()).forEach { target ->
        target.binaries.framework { baseName = "ComposeApp"; isStatic = true }
    }
    jvm("desktop")
    sourceSets {
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(libs.kotlinx.coroutines.core)
            implementation(libs.sqldelight.runtime)
            implementation(libs.sqldelight.coroutines)
        }
        androidMain.dependencies {
            implementation(compose.preview)
            implementation(libs.androidx.activity.compose)
            implementation(libs.sqldelight.android.driver)
        }
        iosMain.dependencies { implementation(libs.sqldelight.native.driver) }
        val desktopMain by getting { dependencies { implementation(compose.desktop.currentOs); implementation(libs.sqldelight.sqlite.driver) } }
    }
}

sqldelight {
    databases {
        create("AppDatabase") {
            packageName.set("com.itera.pam.p7.db")
            schemaOutputDirectory.set(file("src/commonMain/sqldelight/databases"))
        }
    }
}

android {
    namespace = "com.itera.pam.p7"
    compileSdk = libs.versions.android.compileSdk.get().toInt()
    defaultConfig { applicationId = "com.itera.pam.p7"; minSdk = 24; targetSdk = 35; versionCode = 1; versionName = "1.0" }
    sourceSets["main"].manifest.srcFile("src/androidMain/AndroidManifest.xml")
    compileOptions { sourceCompatibility = JavaVersion.VERSION_11; targetCompatibility = JavaVersion.VERSION_11 }
}

compose.desktop { application { mainClass = "com.itera.pam.p7.MainKt" } }

