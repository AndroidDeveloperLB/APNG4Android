plugins {
    id("com.android.library")
}

android {
    namespace = "com.github.penfeizhou.animation.frameanimation"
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
    api("androidx.annotation:annotation:1.11.0")
    api("androidx.vectordrawable:vectordrawable-animated:1.2.0")

}

apply(from = rootProject.file("scripts/upload.gradle.kts"))
