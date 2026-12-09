plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "id.santap.app"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "id.santap.app"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }

    buildFeatures {
        viewBinding = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)

    // RecyclerView + pull-to-refresh
    implementation("androidx.recyclerview:recyclerview:1.4.0")
    implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.1.0")

    // Room (lokal/offline). Anotasi diproses lewat annotationProcessor (Java).
    implementation("androidx.room:room-runtime:2.8.5")
    annotationProcessor("androidx.room:room-compiler:2.8.5")

    // ViewModel + LiveData
    implementation("androidx.lifecycle:lifecycle-viewmodel:2.9.4")
    implementation("androidx.lifecycle:lifecycle-livedata:2.9.4")

    // Glide untuk memuat gambar lokal (placeholder + error)
    implementation("com.github.bumptech.glide:glide:4.16.0")

    // Foto detail: pinch-to-zoom & double-tap
    implementation("com.github.chrisbanes:PhotoView:2.3.0")

    // Splash screen kompatibel mundur (Android 12+ API resmi)
    implementation("androidx.core:core-splashscreen:1.2.0")

    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}
