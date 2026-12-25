plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    id("io.github.mujtabaishaq5.elpl") version "1.0.19"
    id("com.google.gms.google-services") version "4.6.0"

}

android {
    namespace = "com.syedm.yaadekarbala"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.syedm.yaadekarbala"
        minSdk = 24
        targetSdk = 37
        versionCode = 56
        versionName = "5.0.2"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            ndk {
                // "SYMBOL_TABLE" is smaller and usually enough for Play Console;
                // use "FULL" if you want fuller native debug info.
                debugSymbolLevel = "SYMBOL_TABLE"
            }
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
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

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    // All dependencies
    implementation("com.google.android.gms:play-services-ads:23.6.0")
    implementation(platform("com.google.firebase:firebase-bom:35.3.0"))
    implementation("com.google.firebase:firebase-analytics")
    implementation("com.android.billingclient:billing:8.0.0")
    implementation("com.google.firebase:firebase-messaging")
    implementation("androidx.appcompat:appcompat:1.8.0")
    implementation("androidx.activity:activity:1.12.0")
    implementation("com.google.android.material:material:1.13.0")
    implementation("com.google.android.play:app-update:2.1.0")
    implementation("io.github.muddz:styleabletoast:2.4.0")
    implementation("io.github.oothp:android-pdf-viewer:3.2.0-beta06")
// PDF viewer library (keep your working fork/coordinate if already in your project)
// implementation 'com.github.DImuthuUpe:AndroidPdfViewer:master-SNAPSHOT'
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)

}