plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}
android {
    compileSdk = 36

    namespace = "com.balanzhang.myapp"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.balanzhang.myapp"
        minSdk = 30
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }

        create("profile") {
            initWith(getByName("debug"))
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildFeatures {
        compose = true
        viewBinding = true
    }

    packaging {
        jniLibs {
            useLegacyPackaging = true
        }
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)

    implementation(libs.androidx.appcompat)
// For loading and tinting drawables on older versions of the platform
    implementation(libs.androidx.appcompat.resources)
    // Fragment/XML 方式
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)
// Compose 方式
    implementation(libs.androidx.navigation.compose)

    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)

    // 集成flutter
    debugImplementation(libs.flutter.debug) {
        isChanging = true
    }
    releaseImplementation(libs.flutter.release) {
        isChanging = true
    }
    add("profileImplementation", libs.flutter.profile)

    // 集成kuikly
    implementation(libs.glide)
    implementation(libs.kuikly.open.core)
    implementation(libs.kuikly.open.core.render.android)
    debugImplementation(files("../../Kuikly/shared/build/outputs/aar/shared-debug.aar"))

//    debugImplementation(files("../../../RN/AwesomeProject/android/app/build/outputs/aar/app-debug.aar"))


    // 集成所有外部aar包
    debugImplementation(fileTree("libs") { include("*.aar") })
    releaseImplementation(fileTree("libs") { include("*.aar") })

}

configurations {
    getByName("profileImplementation") {
    }
}