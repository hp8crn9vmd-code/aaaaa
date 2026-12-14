// CarLife phone-side library from https://github.com/hp8crn9vmd-code/carlifepro (CarLife-Phone-Lib, library sources only).
plugins { id("com.android.library") }

android {
    namespace = "carlife.phone"
    compileSdk = 37
    defaultConfig { minSdk = 33 }
    sourceSets.getByName("main").java.srcDir("src/main/kotlin")
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
