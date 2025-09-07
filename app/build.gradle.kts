plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id ("com.google.gms.google-services")
    id("org.jetbrains.kotlin.plugin.serialization") version "2.0.0-RC1"



}

android {
    namespace = "com.example.musicapp"
    compileSdk = 34


    defaultConfig {
        applicationId = "com.example.musicapp"
        minSdk = 27
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    buildFeatures{
        viewBinding = true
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
    // Core và AppCompat
    implementation("androidx.core:core:1.10.1") // Hạ từ 1.12.0 xuống 1.10.1
    implementation("androidx.core:core-ktx:1.10.1") // Hạ từ 1.12.0 xuống 1.10.1
    implementation("androidx.appcompat:appcompat:1.6.1") // Hạ từ 1.7.1 xuống 1.6.1
    implementation("com.google.android.material:material:1.5.0") // Hạ từ 1.12.0 xuống 1.5.0
    implementation("androidx.constraintlayout:constraintlayout:2.1.4") // Hạ từ 2.2.1 xuống 2.1.4
    implementation(platform("com.google.firebase:firebase-bom:30.3.1")) // Hạ từ 32.7.2 xuống 30.3.1


    implementation("com.google.firebase:firebase-auth-ktx")

    // Compose UI Test (Hạ từ 1.9.0 xuống 1.8.0)
    implementation("androidx.compose.ui:ui-test-android:1.6.0")
    implementation("androidx.compose.ui:ui-tooling-preview:1.5.4")
    implementation("com.google.firebase:firebase-messaging-ktx")
    implementation("androidx.preference:preference:1.2.1")

    implementation("com.google.firebase:firebase-database-ktx")





    // Unit Test và UI Test
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.3") // Hạ từ 1.3.0 xuống 1.1.3
    androidTestImplementation("androidx.test.espresso:espresso-core:3.4.0") // Hạ từ 3.7.0 xuống 3.4.0

    // Thư viện bên ngoài
    implementation("de.hdodenhof:circleimageview:3.1.0")
    implementation("pl.droidsonroids.gif:android-gif-drawable:1.2.17")
    implementation("org.jetbrains.kotlin:kotlin-stdlib:2.0.0-RC1") // Hạ từ 1.9.24 xuống 1.8.10
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.4.3") // Hạ từ 1.5.0 xuống 1.4.3

    // RecyclerView, Glide và Picasso
    implementation("androidx.recyclerview:recyclerview:1.3.0") // Hạ từ 1.4.0 xuống 1.3.0
    implementation("com.github.bumptech.glide:glide:4.11.0") // Hạ từ 4.12.0 xuống 4.11.0
    annotationProcessor("com.github.bumptech.glide:compiler:4.11.0")
    implementation("com.squareup.picasso:picasso:2.71828")

    // Play Services Auth và Activity KTX
    implementation("com.google.android.gms:play-services-auth:19.2.0") // Hạ từ 20.0.1 xuống 19.2.0
    implementation("androidx.activity:activity-ktx:1.3.1") // Hạ từ 1.3.1 xuống 1.2.5

    // Retrofit
    implementation("com.squareup.retrofit2:retrofit:2.8.0") // Hạ từ 2.9.0 xuống 2.8.0
    implementation("com.squareup.retrofit2:converter-gson:2.8.0") // Hạ từ 2.9.0 xuống 2.8.0


    implementation(platform("io.github.jan-tennert.supabase:bom:3.0.1"))
    implementation("io.github.jan-tennert.supabase:postgrest-kt")

    implementation("io.github.jan-tennert.supabase:auth-kt")
    implementation("io.github.jan-tennert.supabase:realtime-kt")
    implementation("io.ktor:ktor-client-android:3.0.0")

    implementation ("org.jetbrains.kotlinx:kotlinx-serialization-json:1.5.0")


    implementation ("org.jetbrains.kotlinx:kotlinx-coroutines-play-services:1.2.0")
    implementation("androidx.media:media:1.6.0")

    implementation("com.squareup.okhttp3:okhttp:4.12.0") // hoặc bản mới nhất
    implementation("com.squareup.okhttp3:okhttp-urlconnection:4.12.0")

    implementation("io.agora.rtc:full-sdk:4.2.6")
    implementation("io.agora.rtm:rtm-sdk:1.5.3")

    implementation("io.ktor:ktor-client-okhttp:2.3.4")
    implementation("io.ktor:ktor-client-websockets:2.3.4")
    implementation("io.ktor:ktor-client-core:2.3.5")
    implementation("io.ktor:ktor-client-logging:2.3.5")
    implementation("io.ktor:ktor-client-content-negotiation:2.3.5")
    implementation("io.ktor:ktor-serialization-kotlinx-json:2.3.5")







}
