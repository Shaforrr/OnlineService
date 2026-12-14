plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "id.ac.polbeng.akshaandestian.onlineservice"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "id.ac.polbeng.akshaandestian.onlineservice"
        minSdk = 24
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
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.cardview)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // Library lifecycle dan navigation untuk navigation drawer
    implementation(libs.androidx.lifecycle.livedata.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)

    // Library untuk menampilkan gambar bulat (circle)
    implementation(libs.circleimageview)

    // Library untuk menampilkan gambar melalui url
    implementation(libs.glide)
    annotationProcessor(libs.glide.compiler)

    // Library untuk menampilkan gambar bergerak splashscreen
    implementation(libs.lottie)

    // Library untuk request API
    implementation(libs.retrofit)
    implementation(libs.retrofit.converter.gson)

    // Library untuk logging hasil request API
    implementation(libs.okhttp.logging.interceptor)
}
