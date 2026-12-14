// ICCOA CarLink phone-side library from https://github.com/hp8crn9vmd-code/carlinkpro
// (engine, Android routes, AionLink-derived protocol/transport sources and the carlinkpro.sdk adapter; library sources only).
plugins { id("com.android.library") }

android {
    namespace = "carlinkpro"
    compileSdk = 37
    defaultConfig { minSdk = 33 }
    sourceSets.getByName("main").java.srcDir("src/main/kotlin")
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    api("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.11.0")
}
