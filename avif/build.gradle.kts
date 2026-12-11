plugins {
    id("com.android.library")
}

android {
    namespace = "com.github.penfeizhou.animation.avif"
    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }
    defaultConfig {
        minSdk = 23
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

dependencies {
    implementation(fileTree(mapOf("dir" to "libs", "include" to listOf("*.jar"))))
    api(project(":frameanimation"))
    implementation("org.aomedia.avif.android:avif:1.3.0.841110fd")
}

apply(from = rootProject.file("scripts/upload.gradle.kts"))
