plugins {

    id("com.android.application")
    id("com.google.gms.google-services")
}

android {
    namespace = "com.yourcompany.luxevistaresort"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.yourcompany.luxevistaresort"
        minSdk = 23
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
}

dependencies {
    // Android UI Libraries
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)


    // ✅ Firebase BoM (manages Firebase versions automatically)
    implementation(platform("com.google.firebase:firebase-bom:34.3.0"))

    // ✅ Firebase Authentication
    implementation("com.google.firebase:firebase-auth")

    // ✅ Firebase Realtime Database
    implementation("com.google.firebase:firebase-database")

    // ✅ Optional: Google Sign-In support (for future use)
    implementation("com.google.android.gms:play-services-auth:21.2.0")
    implementation("com.google.android.material:material:1.11.0")
    implementation(libs.gridlayout)
    // Testing
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    // ... other dependencies

    // Glide for image loading
    implementation ("com.github.bumptech.glide:glide:4.16.0")
    annotationProcessor ("com.github.bumptech.glide:compiler:4.16.0")

    implementation("com.google.firebase:firebase-database:20.0.3")
    implementation("com.google.firebase:firebase-auth:21.0.1")

}
