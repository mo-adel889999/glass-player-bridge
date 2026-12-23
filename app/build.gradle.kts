plugins { id("com.android.application") }
android {
    namespace = "org.videolan.vlc"
    compileSdk = 36
    defaultConfig {
        applicationId = "org.videolan.vlc"
        minSdk = 28
        targetSdk = 34
        versionCode = 1
        versionName = "1.0-glass-shim"
    }
    sourceSets["main"].apply { manifest.srcFile("AndroidManifest.xml"); java.srcDirs("java") }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_11; targetCompatibility = JavaVersion.VERSION_11 }
    buildTypes { getByName("debug") { signingConfig = signingConfigs.getByName("debug") } }
}
