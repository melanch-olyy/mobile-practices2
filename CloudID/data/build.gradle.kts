plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "ru.mirea.samsonova.cloudid.data"
    compileSdk {
        version = release(36)
    }
    defaultConfig {
        minSdk = 24
    }
    compileOptions {
        isCoreLibraryDesugaringEnabled = true
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    androidResources {
        noCompress += "tflite"
    }
}

dependencies {
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.1.4")
    implementation(project(":domain"))
    implementation(libs.appcompat)
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.auth)
    implementation(libs.room.runtime)
    implementation(libs.lifecycle.livedata)
    implementation(libs.tensorflow.lite)
    implementation(libs.retrofit)
    implementation(libs.retrofit.gson)
    annotationProcessor(libs.room.compiler)
}
