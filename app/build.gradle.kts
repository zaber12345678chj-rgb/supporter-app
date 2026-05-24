plugins {

    alias(libs.plugins.android.application)

    id("com.google.gms.google-services")

}

android {

    namespace = "com.example.proyecto_aplicacion"

    compileSdk = 36

    defaultConfig {

        applicationId = "com.example.proyecto_aplicacion"

        minSdk = 29

        targetSdk = 36

        versionCode = 1

        versionName = "1.0"

        testInstrumentationRunner =
            "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {

        release {

            isMinifyEnabled = false

            proguardFiles(

                getDefaultProguardFile(
                    "proguard-android-optimize.txt"
                ),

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

    implementation(libs.androidx.activity.ktx)

    implementation(libs.androidx.appcompat)

    implementation(libs.androidx.constraintlayout)

    implementation(libs.androidx.core.ktx)

    implementation(libs.material)

    implementation("com.google.android.material:material:1.11.0")

    implementation("androidx.drawerlayout:drawerlayout:1.2.0")

    implementation("androidx.fragment:fragment-ktx:1.6.2")

    implementation("com.google.android.gms:play-services-location:21.2.0")

    implementation("androidx.biometric:biometric:1.1.0")


    implementation(
        "androidx.recyclerview:recyclerview:1.3.2"
    )





    implementation(
        platform(
            "com.google.firebase:firebase-bom:33.1.2"
        )
    )

    implementation(
        "com.google.firebase:firebase-auth"
    )

    implementation(
        "com.google.firebase:firebase-firestore"
    )

    implementation(
        "com.google.firebase:firebase-storage"
    )





    implementation(
        "com.github.bumptech.glide:glide:4.16.0"
    )

    annotationProcessor(
        "com.github.bumptech.glide:compiler:4.16.0"
    )





    testImplementation(libs.junit)

    androidTestImplementation(libs.androidx.espresso.core)

    androidTestImplementation(libs.androidx.junit)
}